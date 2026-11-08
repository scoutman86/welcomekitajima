package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.init.*;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.*;

public class BowWeapon extends BowItem {
    public static final Map<String, BowItem> BOW_REGISTRY = new HashMap<>();

    public BowWeapon(Settings properties) {
        super(properties);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public record BowList(String registryName, Rarity rarity) {
        public Settings getProperties() {
            return new Settings().rarity(this.rarity).maxCount(1).maxDamage(0);
        }
    }

    public static final List<BowList> BOW_LISTS = List.of(
        new BowList("shimmering_bow", Rarity.UNCOMMON),
        new BowList("frigid_will", Rarity.RARE),
        new BowList("dusk_piercer", Rarity.RARE),
        new BowList("nocturne_reverie", Rarity.RARE)
    );

    public static void register() {
        for (BowList entry : BOW_LISTS) {
            BowItem item = new BowWeapon(entry.getProperties());
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            BOW_REGISTRY.put(entry.registryName, item);
        }
    }

    public static void registerBowPredicates() {
        for (BowItem bow : BowWeapon.BOW_REGISTRY.values()) {
            ModelPredicateProviderRegistry.register(bow, new Identifier("pulling"), (stack, world, entity, seed) ->
                    entity != null && entity.isUsingItem() && entity.getActiveItem() == stack ? 1.0F : 0.0F
            );

            ModelPredicateProviderRegistry.register(bow, new Identifier("pull"), (stack, world, entity, seed) -> {
                if (entity == null) {
                    return 0.0F;
                } else {
                    return entity.getActiveItem() != stack ? 0.0F :
                            (float)(stack.getMaxUseTime() - entity.getItemUseTimeLeft()) / 20.0F;
                }
            });
        }
    }
}
