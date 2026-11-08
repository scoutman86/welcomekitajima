package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.init.*;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.List;

public class Vision extends Item {
    public static Item.Settings PROPERTIES = new FabricItemSettings().maxCount(1).rarity(Rarity.EPIC);

    public Vision(Settings properties) {
        super(properties);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public static Item PYRO_VISION = new Vision(PROPERTIES);
    public static Item HYDRO_VISION = new Vision(PROPERTIES);
    public static Item ANEMO_VISION = new Vision(PROPERTIES);
    public static Item ELECTRO_VISION = new Vision(PROPERTIES);
    public static Item DENDRO_VISION = new Vision(PROPERTIES);
    public static Item CRYO_VISION = new Vision(PROPERTIES);
    public static Item GEO_VISION = new Vision(PROPERTIES);

    public static void register() {
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "pyro_vision"), PYRO_VISION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "hydro_vision"), HYDRO_VISION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "anemo_vision"), ANEMO_VISION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "electro_vision"), ELECTRO_VISION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "dendro_vision"), DENDRO_VISION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "cryo_vision"), CRYO_VISION);
        Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "geo_vision"), GEO_VISION);
    }
}