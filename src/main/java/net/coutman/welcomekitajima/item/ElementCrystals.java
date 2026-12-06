package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.ElementalVariance;
import net.coutman.welcomekitajima.init.CreativeTabRegistry;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class ElementCrystals extends Item {
    public static List<Item> CRYSTALS_LIST = new ArrayList<>();

    public ElementCrystals() {
        super(new FabricItemSettings());
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(content -> content.add(this));
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public static final List<String> CRYSTAL_TYPE_LISTS = List.of(
            "sliver", "fragment", "chunk", "gemstone"
    );

    public static void registerCrystals() {
        for (ElementalVariance elements : ElementalVariance.values()) {
            for (String types : CRYSTAL_TYPE_LISTS) {
                String name = elements.name().toLowerCase() + "_crystal_" + types;
                Item item = new ElementCrystals();
                Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, name), item);

                CRYSTALS_LIST.add(item);
            }
        }
    }
}
