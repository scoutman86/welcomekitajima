
package net.coutman.welcomekitajima.block.miyashita_sakura;

import net.coutman.welcomekitajima.init.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.MapColor;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.ItemGroups;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class MiyashitaSakuraLeavesBlock extends LeavesBlock {
	public static Settings PROPERTIES = Settings.create()
			.burnable()
			.sounds(BlockSoundGroup.CHERRY_LEAVES)
			.mapColor(MapColor.PINK)
			.strength(0.2f)
			.nonOpaque();

	public MiyashitaSakuraLeavesBlock() {
		super(PROPERTIES);
		FlammableBlockRegistry.getDefaultInstance().add(this, 30, 0);
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
	}

	@Override
	public int getOpacity(BlockState state, BlockView worldIn, BlockPos pos) {
		return 1;
	}

	@Environment(EnvType.CLIENT)
	public static void clientInit() {
		BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.MIYASHITA_SAKURA_LEAVES, RenderLayer.getCutoutMipped());
	}
}
