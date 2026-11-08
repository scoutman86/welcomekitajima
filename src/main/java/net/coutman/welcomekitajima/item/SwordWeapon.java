package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.init.*;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.*;

public class SwordWeapon extends SwordItem {
    public static final Map<String, SwordItem> SWORD_REGISTRY = new HashMap<>();

    public SwordWeapon(ToolMaterial tier, int damage, float attackSpeed, Settings properties) {
        super(tier, damage, attackSpeed, properties);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public record SwordList(String registryName, ToolMaterial tier, int damage, float attackSpeed, Rarity rarity) {
        public Settings getProperties() {
            return new Settings().rarity(this.rarity).maxCount(1).maxDamage(0);
        }
    }

    public static final List<SwordList> SWORD_LISTS = List.of(
        new SwordList("silver_blade", ToolMaterials.IRON, 3, -2.2f, Rarity.UNCOMMON),
        new SwordList("frostbearer_might", ToolMaterials.DIAMOND, 2, -1.6f, Rarity.RARE),
        new SwordList("starseeker_blade", ToolMaterials.DIAMOND, 3, -1.8f, Rarity.RARE),
        new SwordList("valiant_journey", ToolMaterials.DIAMOND, 3, -1.7f, Rarity.RARE)
    );

    public static void register() {
        for (SwordList entry : SWORD_LISTS) {
            SwordItem item = new SwordWeapon(entry.tier, entry.damage, entry.attackSpeed, entry.getProperties());
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            SWORD_REGISTRY.put(entry.registryName, item);
        }
    }
}
