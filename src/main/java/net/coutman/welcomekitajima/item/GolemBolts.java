package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.*;

public class GolemBolts extends Item {
    public static final Map<String, Item> GOLEM_BOLT_REGISTRY = new HashMap<>();

    public GolemBolts(Settings properties) {
        super(properties);
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.SMITHING_CRAFTING_ITEMS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public record GolemBoltList(String registryName, Rarity rarity) {
        public Item.Settings getProperties() {
            return new Item.Settings().rarity(this.rarity);
        }
    }

    public static final List<GolemBoltList> GOLEM_BOLT_LIST = List.of(
            new GolemBoltList("golem_bolt_bronze", Rarity.COMMON),
            new GolemBoltList("golem_bolt_silver", Rarity.UNCOMMON),
            new GolemBoltList("golem_bolt_gold", Rarity.RARE)
    );

    public static void register() {
        for (GolemBoltList entry : GOLEM_BOLT_LIST) {
            Item item = new GolemBolts(entry.getProperties());
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            GOLEM_BOLT_REGISTRY.put(entry.registryName, item);
        }
    }
}
