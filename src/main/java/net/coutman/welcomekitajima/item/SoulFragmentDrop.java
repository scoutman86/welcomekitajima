package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SoulFragmentDrop extends Item {
    public SoulFragmentDrop() {
        super(
                new FabricItemSettings()
                        .rarity(Rarity.EPIC)
                        .maxCount(1)
        );
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.TAB_BOSS_DROPS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public static Item SOUL_FRAGMENT_DROP;

    @Override
    public void appendTooltip(ItemStack itemStack, @Nullable World level, List<Text> list, TooltipContext tooltipFlag) {
        list.add(Text.translatable("itemTooltip.welcomekitajima.soul_fragment_drop").formatted(Formatting.GRAY));
    }

    public static void register() {
        SOUL_FRAGMENT_DROP = Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, "soul_fragment_drop"), new SoulFragmentDrop());
    }
}
