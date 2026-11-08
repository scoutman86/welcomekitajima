package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.init.*;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.item.BannerPatternItem;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class MiyashitaSakuraPatternItem extends BannerPatternItem {
    private static final TagKey<BannerPattern> MIYASHITA_SAKURA_PATTERN_TAG = TagKey.of(
            RegistryKeys.BANNER_PATTERN,
            new Identifier("welcomekitajima", "miyashita_sakura")
    );

    public MiyashitaSakuraPatternItem() {
        super(MIYASHITA_SAKURA_PATTERN_TAG,
                new FabricItemSettings().maxCount(1));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }
}