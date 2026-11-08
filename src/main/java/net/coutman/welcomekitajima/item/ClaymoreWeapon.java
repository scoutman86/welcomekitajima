package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.init.*;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.*;

public class ClaymoreWeapon extends AxeItem {
    public static final Map<String, AxeItem> CLAYMORE_REGISTRY = new HashMap<>();

    public ClaymoreWeapon(ToolMaterial tier, int damage, float attackSpeed, Settings properties) {
        super(tier, damage, attackSpeed, properties);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public record ClaymoreList(String registryName, ToolMaterial tier, int damage, float attackSpeed, Rarity rarity) {
        public Settings getProperties() {
            return new Settings().rarity(this.rarity).maxCount(1).maxDamage(0);
        }
    }

    public static final List<ClaymoreList> CLAYMORE_LISTS = List.of(
        new ClaymoreList("shining_greatsword", ToolMaterials.IRON, 5, -3.1f, Rarity.UNCOMMON),
        new ClaymoreList("frostbearer_strength", ToolMaterials.DIAMOND, 7, -3.6f, Rarity.RARE),
        new ClaymoreList("stelliform_greatsword", ToolMaterials.DIAMOND, 6, -3.2f, Rarity.RARE),
        new ClaymoreList("page_slasher", ToolMaterials.DIAMOND, 7, -3.4f, Rarity.RARE)
    );

    public static void register() {
        for (ClaymoreList entry : CLAYMORE_LISTS) {
            AxeItem item = new ClaymoreWeapon(entry.tier, entry.damage, entry.attackSpeed, entry.getProperties());
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            CLAYMORE_REGISTRY.put(entry.registryName, item);
        }
    }
}
