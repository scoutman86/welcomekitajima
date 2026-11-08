package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.init.*;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.*;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CatalystWeapon extends Item {
    public static final Map<String, Item> CATALYST_REGISTRY = new HashMap<>();

    private final float speed;
    private final float cooldown;
    private final SoundEvent catalystFireSound;

    public CatalystWeapon(Settings properties, float speed, float cooldown, SoundEvent catalystFireSound) {
        super(properties);
        this.speed = speed;
        this.cooldown = cooldown;
        this.catalystFireSound = catalystFireSound;
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public record CatalystList(String registryName, Rarity rarity, float speed, float cooldown, SoundEvent sound) {
        public Item.Settings getProperties() {
            return new Item.Settings().rarity(this.rarity).maxCount(1);
        }
    }

    public static final List<CatalystList> CATALYST_LISTS = List.of(
        new CatalystList("classic_poetry", Rarity.UNCOMMON, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT),
        new CatalystList("frigid_core", Rarity.RARE, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT),
        new CatalystList("glimmering_twilight", Rarity.RARE, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT),
        new CatalystList("adventurer_tome", Rarity.RARE, 1.5f, 10f, SoundRegistry.CATALYST_SHOOT),
        new CatalystList("unyielding_blaze", Rarity.RARE, 5f, 5f, SoundRegistry.RIFLE_SHOOT)
    );

    @Override
    public TypedActionResult<ItemStack> use(World level, PlayerEntity player, Hand hand) {
        if (!level.isClient) {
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

    public static void register() {
        for (CatalystList entry : CATALYST_LISTS) {
            Item item = new CatalystWeapon(entry.getProperties(), entry.speed, entry.cooldown, entry.sound);
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            CATALYST_REGISTRY.put(entry.registryName, item);
        }
    }
}
