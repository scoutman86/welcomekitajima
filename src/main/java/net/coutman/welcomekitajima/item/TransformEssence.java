package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class TransformEssence extends Item {
    public TransformEssence() {
        super(new FabricItemSettings().rarity(Rarity.EPIC));
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.SMITHING_CRAFTING_ITEMS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public static Item TRANSFORM_ESSENCE;

    public static void register() {
        TRANSFORM_ESSENCE = Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "transform_essence"), new TransformEssence());
    }
}
