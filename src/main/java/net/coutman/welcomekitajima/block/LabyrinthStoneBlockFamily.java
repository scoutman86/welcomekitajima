package net.coutman.welcomekitajima.block;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.BlockRegistry;

import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.MapColor;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.enums.Instrument;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import java.util.*;
import java.util.function.Supplier;

public class LabyrinthStoneBlockFamily {
    public static AbstractBlock.Settings PROPERTIES = AbstractBlock.Settings.create()
            .instrument(Instrument.BASEDRUM)
            .sounds(BlockSoundGroup.STONE)
            .mapColor(MapColor.TERRACOTTA_YELLOW)
            .strength(1.8f, 10f)
            .requiresTool();

    static final TagKey<Block> LABYRINTH_BLOCK_FAMILY = TagKey.of(
            RegistryKeys.BLOCK,
            new Identifier(WelcomeKitajima.MODID, "labyrinth_block")
    );

    public static class LabyrinthBaseBlock extends Block {
        private final Supplier<Item> drop;

        public LabyrinthBaseBlock(Settings properties, Supplier<Item> drop){
            super(properties);
            this.drop = drop;
            ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

            ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

        }

        @Override
        @SuppressWarnings("deprecation")
        public List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
            List<ItemStack> dropsOriginal = super.getDroppedStacks(state, builder);
            if (!dropsOriginal.isEmpty()) return dropsOriginal;
            return Collections.singletonList(new ItemStack(drop != null ? drop.get() : this));
        }
    }

    public static class LabyrinthBaseStairBlock extends StairsBlock {
        private final Supplier<Item> drop;

        public LabyrinthBaseStairBlock(BlockState blockState, Settings properties, Supplier<Item> drop){
            super(blockState, properties);
            this.drop = drop;
            ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

            ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

        }

        @Override
        @SuppressWarnings("deprecation")
        public List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
            List<ItemStack> dropsOriginal = super.getDroppedStacks(state, builder);
            if (!dropsOriginal.isEmpty()) return dropsOriginal;
            return Collections.singletonList(new ItemStack(drop != null ? drop.get() : this));
        }
    }

    public static class LabyrinthBaseSlabBlock extends SlabBlock {
        private final Supplier<Item> drop;

        public LabyrinthBaseSlabBlock(Settings properties, Supplier<Item> drop){
            super(properties);
            this.drop = drop;
            ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

            ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));

        }

        @Override
        @SuppressWarnings("deprecation")
        public int getOpacity(BlockState state, BlockView worldIn, BlockPos pos) {
            return 0;
        }

        @Override
        @SuppressWarnings("deprecation")
        public List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
            List<ItemStack> dropsOriginal = super.getDroppedStacks(state, builder);
            if (!dropsOriginal.isEmpty()) return dropsOriginal;
            return Collections.singletonList(new ItemStack(drop != null ? drop.get() : this));
        }
    }

    public static void clientInit() {
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.LABYRINTH_STONE, RenderLayer.getSolid());

        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.COBBLED_LABYRINTH_STONE, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.COBBLED_LABYRINTH_STONE_SLAB, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.COBBLED_LABYRINTH_STONE_STAIRS, RenderLayer.getSolid());

        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_SLAB, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_STAIRS, RenderLayer.getSolid());

        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_BRICKS, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_BRICK_SLAB, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_BRICK_STAIRS, RenderLayer.getSolid());

        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_TILES, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_TILE_SLAB, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.POLISHED_LABYRINTH_STONE_TILE_STAIRS, RenderLayer.getSolid());

        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.CHISELED_LABYRINTH_STONE, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.CHISELED_LABYRINTH_STONE_SLAB, RenderLayer.getSolid());
        BlockRenderLayerMap.INSTANCE.putBlock(BlockRegistry.CHISELED_LABYRINTH_STONE_STAIRS, RenderLayer.getSolid());
    }
}
