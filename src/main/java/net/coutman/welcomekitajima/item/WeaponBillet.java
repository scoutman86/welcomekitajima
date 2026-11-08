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
import java.util.List;

public class WeaponBillet extends Item {
    public record BilletFamily(String billetCollectionName) {
        public Item.Settings getProperties() {
            return new FabricItemSettings().rarity(Rarity.EPIC);
        }
    }

    public WeaponBillet(Settings properties) {
        super(properties);
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.SMITHING_CRAFTING_ITEMS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public static final List<BilletFamily> BILLET_FAMILIES = List.of(
        new BilletFamily("island"),
        new BilletFamily("highlander"),
        new BilletFamily("basin")
    );

    public static void registerBilletFamilies() {
        for (BilletFamily entry : BILLET_FAMILIES) {
            Item sword_billet = new WeaponBillet(entry.getProperties());
            Item bow_billet = new WeaponBillet(entry.getProperties());
            Item claymore_billet = new WeaponBillet(entry.getProperties());
            Item catalyst_billet = new WeaponBillet(entry.getProperties());
            Item polearm_billet = new WeaponBillet(entry.getProperties());
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, (entry.billetCollectionName + "_sword_billet")), sword_billet);
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, (entry.billetCollectionName + "_bow_billet")), bow_billet);
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, (entry.billetCollectionName + "_claymore_billet")), claymore_billet);
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, (entry.billetCollectionName + "_catalyst_billet")), catalyst_billet);
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, (entry.billetCollectionName + "_polearm_billet")), polearm_billet);
        }
    }
}
