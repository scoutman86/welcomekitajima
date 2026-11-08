package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RadiantDroplets extends Item {
    public static final Map<String, Item> RADIANT_DROPLET_REGISTRY = new HashMap<>();

    public RadiantDroplets(Settings properties) {
        super(properties);
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.SMITHING_CRAFTING_ITEMS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public record RadiantDropletList(String registryName, Rarity rarity) {
        public Settings getProperties() {
            return new Settings().rarity(this.rarity);
        }
    }

    public static final List<RadiantDropletList> RADIANT_DROPLET_LIST = List.of(
            new RadiantDropletList("radiant_shards", Rarity.COMMON),
            new RadiantDropletList("radiant_fragment", Rarity.UNCOMMON),
            new RadiantDropletList("radiant_droplet", Rarity.RARE)
    );

    public static void register() {
        for (RadiantDropletList entry : RADIANT_DROPLET_LIST) {
            Item item = new RadiantDroplets(entry.getProperties());
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            RADIANT_DROPLET_REGISTRY.put(entry.registryName, item);
        }
    }
}
