package net.coutman.welcomekitajima.block;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.Instrument;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import java.util.Collections;
import java.util.List;

public class BlackVolcanicSand extends FallingBlock {
	public static Settings PROPERTIES = Settings.create()
			.instrument(Instrument.SNARE)
			.sounds(BlockSoundGroup.SAND)
			.strength(1.8f, 10f)
			.mapColor(MapColor.BLACK);

	static String blockRegistryName = "black_volcanic_sand";

	public static final Block BLACK_VOLCANIC_SAND = new BlackVolcanicSand();

	public BlackVolcanicSand() {
		super(PROPERTIES);
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

	}

	@Override
	@SuppressWarnings("all")
	public List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
		List<ItemStack> dropsOriginal = super.getDroppedStacks(state, builder);
		if (!dropsOriginal.isEmpty())
			return dropsOriginal;
		return Collections.singletonList(new ItemStack(this, 1));
	}

	public static void register() {
		Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, blockRegistryName), BLACK_VOLCANIC_SAND);
		Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, blockRegistryName), new BlockItem(BLACK_VOLCANIC_SAND, new Item.Settings()));
	}

	@Environment(EnvType.CLIENT)
	public static void clientInit() {
		BlockRenderLayerMap.INSTANCE.putBlock(BLACK_VOLCANIC_SAND, RenderLayer.getSolid());
	}
}
