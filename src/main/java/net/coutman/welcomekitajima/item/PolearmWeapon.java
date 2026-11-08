package net.coutman.welcomekitajima.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;

import net.coutman.welcomekitajima.init.*;
import net.coutman.welcomekitajima.WelcomeKitajima;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import java.util.*;

import static net.coutman.welcomekitajima.enchantment.FanfareEnchantment.FANFARE;

public class PolearmWeapon extends ShovelItem {
    public static final Map<String, ShovelItem> POLEARM_REGISTRY = new HashMap<>();

    public PolearmWeapon(ToolMaterial tier, int damage, float attackSpeed, Settings properties) {
        super(tier, damage, attackSpeed, properties);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public record PolearmList(String registryName, ToolMaterial tier, int damage, float attackSpeed, Rarity rarity) {
        public Settings getProperties() {
            return new Settings().rarity(this.rarity).maxCount(1).maxDamage(0);
        }
    }

    public static final List<PolearmList> POLEARM_LISTS = List.of(
        new PolearmList("pearlescent_staff", ToolMaterials.IRON, 1, -1.6f, Rarity.UNCOMMON),
        new PolearmList("frostbearer_staff", ToolMaterials.DIAMOND, 2, -1.9f, Rarity.RARE),
        new PolearmList("celestial_spear", ToolMaterials.DIAMOND, 1, -1.3f, Rarity.RARE),
        new PolearmList("writer_instrument", ToolMaterials.DIAMOND, 2, -1.6f, Rarity.RARE)
    );

    @Override
    public Multimap<EntityAttribute, EntityAttributeModifier> getAttributeModifiers(ItemStack stack, EquipmentSlot slot) {
        Multimap<EntityAttribute, EntityAttributeModifier> modifierMultimap = super.getAttributeModifiers(stack, slot);

        if (slot == EquipmentSlot.MAINHAND) {
            int fanfareLevel = EnchantmentHelper.getLevel(FANFARE, stack);
            if (fanfareLevel > 0) {
                float bonusDMG = (fanfareLevel * 1.0F);

                ImmutableMultimap.Builder<EntityAttribute, EntityAttributeModifier> builder = ImmutableMultimap.builder();
                builder.putAll(modifierMultimap);
                builder.put(
                    EntityAttributes.GENERIC_ATTACK_DAMAGE,
                    new EntityAttributeModifier(
                        UUID.fromString("0d3d7966-2e5d-46bb-a45b-b50cdf3a4436"),
                        "what",
                        bonusDMG,
                        EntityAttributeModifier.Operation.ADDITION
                    )
                );
                return builder.build();
            }
        }

        return modifierMultimap;
    }

    public static void register() {
        for (PolearmList entry : POLEARM_LISTS) {
            ShovelItem item = new PolearmWeapon(entry.tier, entry.damage, entry.attackSpeed, entry.getProperties());
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.registryName), item);

            POLEARM_REGISTRY.put(entry.registryName, item);
        }
    }
}
