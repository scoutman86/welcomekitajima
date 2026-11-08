package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.init.*;

import io.github.xrickastley.sevenelements.effect.SevenElementsStatusEffects;
import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.CatalystProjectile;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class Projection extends Item {
    public static Settings PROPERTIES = new FabricItemSettings().maxCount(1).rarity(Rarity.EPIC);

    public Projection(Settings properties) {
        super(properties);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public static Item PYRO_PROJECTION = new Projection(PROPERTIES);
    public static Item HYDRO_PROJECTION = new Projection(PROPERTIES);
    public static Item ANEMO_PROJECTION = new Projection(PROPERTIES);
    public static Item ELECTRO_PROJECTION = new Projection(PROPERTIES);
    public static Item DENDRO_PROJECTION = new Projection(PROPERTIES);
    public static Item CRYO_PROJECTION = new Projection(PROPERTIES);
    public static Item GEO_PROJECTION = new Projection(PROPERTIES);

    @Override
    public TypedActionResult<ItemStack> use(World level, PlayerEntity player, Hand hand) {
        if (!level.isClient) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 1200, 2, false, false, true));
            player.addStatusEffect(new StatusEffectInstance(SevenElementsStatusEffects.SUPERCONDUCT, 1200, 3, false, false, true));
            level.playSound(
                    null,
                    player.getX(), player.getY(), player.getZ(),
                    SoundEvents.BLOCK_CONDUIT_ACTIVATE,
                    net.minecraft.sound.SoundCategory.PLAYERS,
                    0.8F,
                    1.0F
            );

            player.getItemCooldownManager().set(this, 1200);
        }

        return TypedActionResult.success(player.getStackInHand(hand), level.isClient());
    }

    public static void register() {
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "pyro_projection"), PYRO_PROJECTION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "hydro_projection"), HYDRO_PROJECTION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "anemo_projection"), ANEMO_PROJECTION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "electro_projection"), ELECTRO_PROJECTION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "dendro_projection"), DENDRO_PROJECTION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "cryo_projection"), CRYO_PROJECTION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "geo_projection"), GEO_PROJECTION);
    }
}