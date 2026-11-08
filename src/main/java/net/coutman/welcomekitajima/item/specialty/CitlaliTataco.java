package net.coutman.welcomekitajima.item.specialty;

import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Rarity;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CitlaliTataco extends Item {
    public CitlaliTataco() {
        super(
            new FabricItemSettings()
                    .food(
                            new FoodComponent.Builder()
                                    .hunger(3)
                                    .saturationModifier(0.5f)
                                    .build())
                    .rarity(Rarity.UNCOMMON)
        );
        ItemGroupEvents.modifyEntriesEvent(
                CreativeTabRegistry.TAB_SPECIALTIES
        ).register(content -> content.add(this));
    }

    @Override
    public void appendTooltip(ItemStack itemStack, @Nullable World level, List<Text> list, TooltipContext tooltipFlag) {
        list.add(Text.translatable("itemTooltip.welcomekitajima.secret_art").formatted(Formatting.GRAY));
    }
}
