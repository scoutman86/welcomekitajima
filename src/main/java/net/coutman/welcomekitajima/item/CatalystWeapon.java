package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.entity.renderers.CatalystGeoItemRenderer;
import net.coutman.welcomekitajima.init.*;
import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.*;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

import net.minecraft.client.render.item.BuiltinModelItemRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.RenderProvider;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class CatalystWeapon extends Item implements GeoItem {
    public static final Map<String, Item> CATALYST_REGISTRY = new HashMap<>();

    protected static final RawAnimation ACTIVATE_ANIM = RawAnimation.begin().thenPlay("activate");
    protected static final RawAnimation USE_ANIM = RawAnimation.begin().thenPlay("use");
    protected static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("idle");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private boolean active = false;

    private final float speed;
    private final float cooldown;
    private final SoundEvent catalystFireSound;

    private final Supplier<Object> rendererProvider = GeoItem.makeRenderer(this);

    public Identifier geometry;
    public Identifier animations;
    public Identifier geoItemTex;

    public CatalystWeapon(
            Settings properties,
            float speed, float cooldown, SoundEvent catalystFireSound,
            Identifier geo, Identifier anim, Identifier texture
    ) {
        super(properties);
        this.speed = speed;
        this.cooldown = cooldown;
        this.catalystFireSound = catalystFireSound;
        this.geometry = geo;
        this.animations = anim;
        this.geoItemTex = texture;

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    public record CatalystList(
            String registryName,
            Rarity rarity, float speed, float cooldown, SoundEvent sound,
            Identifier geo, Identifier anims, Identifier tex
    ) {
        public Item.Settings getProperties() {
            return new Item.Settings().rarity(this.rarity).maxCount(1);
        }
    }

    public static final List<CatalystList> CATALYST_LISTS = List.of(
        new CatalystList(
                "classic_poetry",
                Rarity.UNCOMMON, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT,
                Identifier.of(WelcomeKitajima.MODID, "geo/item/generic_catalyst.geo.json"),
                Identifier.of(WelcomeKitajima.MODID, "animations/item/generic_catalyst.animation.json"),
                Identifier.of(WelcomeKitajima.MODID, "textures/catalyst/generic_catalyst.png")
        ),
        new CatalystList(
                "frigid_core",
                Rarity.RARE, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT,
                Identifier.of(WelcomeKitajima.MODID, "geo/item/frostbearer.geo.json"),
                Identifier.of(WelcomeKitajima.MODID, "animations/item/frostbearer.animation.json"),
                Identifier.of(WelcomeKitajima.MODID, "textures/catalyst/frigid_core.png")
        ),
        new CatalystList(
                "glimmering_twilight",
                Rarity.RARE, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT,
                Identifier.of(WelcomeKitajima.MODID, "geo/item/generic_catalyst.geo.json"),
                Identifier.of(WelcomeKitajima.MODID, "animations/item/generic_catalyst.animation.json"),
                Identifier.of(WelcomeKitajima.MODID, "textures/catalyst/generic_catalyst.png")
        ),
        new CatalystList("adventurer_tome",
                Rarity.RARE, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT,
                Identifier.of(WelcomeKitajima.MODID, "geo/item/generic_catalyst.geo.json"),
                Identifier.of(WelcomeKitajima.MODID, "animations/item/generic_catalyst.animation.json"),
                Identifier.of(WelcomeKitajima.MODID, "textures/catalyst/adventurer_tome.png")
        ),
        new CatalystList(
                "unyielding_blaze",
                Rarity.RARE, 5f, 5f, SoundRegistry.RIFLE_SHOOT,
                Identifier.of(WelcomeKitajima.MODID, "geo/item/rifle.geo.json"),
                Identifier.of(WelcomeKitajima.MODID, "animations/item/rifle.animation.json"),
                Identifier.of(WelcomeKitajima.MODID, "textures/catalyst/druzhina.png")
        )
    );

    @Override
    public TypedActionResult<ItemStack> use(World level, PlayerEntity player, Hand hand) {
        if (level instanceof ServerWorld serverWorld) {
            triggerAnim(player, GeoItem.getOrAssignId(player.getStackInHand(hand), serverWorld), "controller", "use");
                CatalystProjectile projectile = new CatalystProjectile(level, player);
                projectile.sevenelements$setOriginStack(player.getStackInHand(hand));
                projectile.setVelocity(player, player.getPitch(), player.getYaw(), 0.0f, this.speed, 1.0f);
                level.spawnEntity(projectile);

                level.playSound(
                        null,
                        player.getX(), player.getY(), player.getZ(),
                        this.catalystFireSound,
                        net.minecraft.sound.SoundCategory.PLAYERS,
                        0.8F,
                        1.0F
                );

                player.getItemCooldownManager().set(this, Math.round(this.cooldown));
            }

        return TypedActionResult.success(player.getStackInHand(hand), level.isClient());
    }

    @Override
    public void createRenderer(Consumer<Object> consumer) {
        consumer.accept(new RenderProvider() {
            private CatalystGeoItemRenderer renderer;

            @Override
            public BuiltinModelItemRenderer getCustomRenderer() {
                if (this.renderer == null)
                    this.renderer = new CatalystGeoItemRenderer();

                return this.renderer;
            }
        });
    }

    @Override
    public Supplier<Object> getRenderProvider() {
        return this.rendererProvider;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "controller", state -> {
            if (state.getController().isPlayingTriggeredAnimation()) {
                return PlayState.CONTINUE;
            }
            return state.setAndContinue(IDLE_ANIM);
        }).triggerableAnim("use", USE_ANIM)
          .triggerableAnim("activate", ACTIVATE_ANIM));
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);

        if (world instanceof ServerWorld serverWorld) {
            if (selected && !active) {
                triggerAnim(entity, GeoItem.getOrAssignId(entity.getHandItems().iterator().next(), serverWorld), "controller", "activate");
                active = true;
            } else if (!selected) {
                active = false;
            }
        }
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public static void register() {
        for (CatalystList entry : CATALYST_LISTS) {
            Item item = new CatalystWeapon(entry.getProperties(), entry.speed, entry.cooldown, entry.sound, entry.geo, entry.anims, entry.tex);

            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            CATALYST_REGISTRY.put(entry.registryName, item);
        }
    }
}
