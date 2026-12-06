package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
// import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.block.*;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

import net.coutman.welcomekitajima.block.*;
import net.coutman.welcomekitajima.block.oculi.*;

public class BlockRegistry {
	public static Block EMPTY_SEKAI_STONE;
	public static Block EMPTY_SEKAI_TILES;
	public static Block EMPTY_SEKAI_TRUSS;

	// studiopolis
	public static Block POLISHED_STUDIOPOLIS_CONCRETE;
	public static Block SMOOTH_STUDIOPOLIS_CONCRETE;
	public static Block SMOOTH_STUDIOPOLIS_CONCRETE_STAIRS;
	public static Block SMOOTH_STUDIOPOLIS_CONCRETE_SLAB;
	public static Block STUDIOPOLIS_TILES;
	public static Block STUDIOPOLIS_TILE_STAIRS;
	public static Block STUDIOPOLIS_TILE_SLAB;
	public static Block STUDIOPOLIS_TILE_PILLAR;
	public static Block STUDIOPOLIS_TRUSS;
	public static Block STUDIOPOLIS_LAMP;

	// fuyuki
	public static Block FUYUKI_WOOD;
	public static Block FUYUKI_LOG;
	public static Block FUYUKI_PLANKS;
	public static Block FUYUKI_LEAVES;
	public static Block FUYUKI_SAPLING;
	public static Block FUYUKI_STAIRS;
	public static Block FUYUKI_SLAB;
	public static Block FUYUKI_FENCE;
	public static Block FUYUKI_FENCE_GATE;
	public static Block FUYUKI_PRESSURE_PLATE;
	public static Block FUYUKI_BUTTON;
	public static Block FUYUKI_DOOR;
	public static Block FUYUKI_TRAPDOOR;
	public static Block STRIPPED_FUYUKI_LOG;
	public static Block STRIPPED_FUYUKI_WOOD;
	public static Block FUYUKI_SIGN;
	public static Block FUYUKI_WALL_SIGN;
	public static Block FUYUKI_HANGING_SIGN;
	public static Block FUYUKI_WALL_HANGING_SIGN;

	// miyashita sakura
	public static Block MIYASHITA_SAKURA_WOOD;
	public static Block MIYASHITA_SAKURA_LOG;
	public static Block MIYASHITA_SAKURA_PLANKS;
	public static Block MIYASHITA_SAKURA_LEAVES;
	public static Block MIYASHITA_SAKURA_SAPLING;
	public static Block MIYASHITA_SAKURA_STAIRS;
	public static Block MIYASHITA_SAKURA_SLAB;
	public static Block MIYASHITA_SAKURA_FENCE;
	public static Block MIYASHITA_SAKURA_FENCE_GATE;
	public static Block MIYASHITA_SAKURA_PRESSURE_PLATE;
	public static Block MIYASHITA_SAKURA_BUTTON;
	public static Block MIYASHITA_SAKURA_DOOR;
	public static Block MIYASHITA_SAKURA_TRAPDOOR;
	public static Block STRIPPED_MIYASHITA_SAKURA_LOG;
	public static Block STRIPPED_MIYASHITA_SAKURA_WOOD;
	public static Block MIYASHITA_SAKURA_SIGN;
	public static Block MIYASHITA_SAKURA_WALL_SIGN;
	public static Block MIYASHITA_SAKURA_HANGING_SIGN;
	public static Block MIYASHITA_SAKURA_WALL_HANGING_SIGN;

	// ashwood
	public static Block ASHWOOD_WOOD;
	public static Block ASHWOOD_LOG;
	public static Block ASHWOOD_PLANKS;
	public static Block ASHWOOD_LEAVES;
	public static Block ASHWOOD_SAPLING;
	public static Block ASHWOOD_STAIRS;
	public static Block ASHWOOD_SLAB;
	public static Block ASHWOOD_FENCE;
	public static Block ASHWOOD_FENCE_GATE;
	public static Block ASHWOOD_PRESSURE_PLATE;
	public static Block ASHWOOD_BUTTON;
	public static Block ASHWOOD_DOOR;
	public static Block ASHWOOD_TRAPDOOR;
	public static Block STRIPPED_ASHWOOD_LOG;
	public static Block STRIPPED_ASHWOOD_WOOD;
	public static Block ASHWOOD_SIGN;
	public static Block ASHWOOD_WALL_SIGN;
	public static Block ASHWOOD_HANGING_SIGN;
	public static Block ASHWOOD_WALL_HANGING_SIGN;

	// hinoki
	public static Block HINOKI_WOOD;
	public static Block HINOKI_LOG;
	public static Block HINOKI_PLANKS;
	public static Block HINOKI_LEAVES;
	public static Block HINOKI_SAPLING;
	public static Block HINOKI_STAIRS;
	public static Block HINOKI_SLAB;
	public static Block HINOKI_FENCE;
	public static Block HINOKI_FENCE_GATE;
	public static Block HINOKI_PRESSURE_PLATE;
	public static Block HINOKI_BUTTON;
	public static Block HINOKI_DOOR;
	public static Block HINOKI_TRAPDOOR;
	public static Block STRIPPED_HINOKI_LOG;
	public static Block STRIPPED_HINOKI_WOOD;
	public static Block HINOKI_SIGN;
	public static Block HINOKI_WALL_SIGN;
	public static Block HINOKI_HANGING_SIGN;
	public static Block HINOKI_WALL_HANGING_SIGN;

	// labyrinth
	public static Block LABYRINTH_STONE;
	public static Block COBBLED_LABYRINTH_STONE;
	public static Block COBBLED_LABYRINTH_STONE_STAIRS;
	public static Block COBBLED_LABYRINTH_STONE_SLAB;
	public static Block POLISHED_LABYRINTH_STONE;
	public static Block POLISHED_LABYRINTH_STONE_STAIRS;
	public static Block POLISHED_LABYRINTH_STONE_SLAB;
	public static Block POLISHED_LABYRINTH_STONE_BRICKS;
	public static Block POLISHED_LABYRINTH_STONE_BRICK_STAIRS;
	public static Block POLISHED_LABYRINTH_STONE_BRICK_SLAB;
	public static Block POLISHED_LABYRINTH_STONE_TILES;
	public static Block POLISHED_LABYRINTH_STONE_TILE_STAIRS;
	public static Block POLISHED_LABYRINTH_STONE_TILE_SLAB;
	public static Block CHISELED_LABYRINTH_STONE;
	public static Block CHISELED_LABYRINTH_STONE_STAIRS;
	public static Block CHISELED_LABYRINTH_STONE_SLAB;

	// oculi
	public static Block CRYOCULUS;
	public static Block PYROCULUS;
	public static Block DENDROCULUS;

	public static void load() {
		EMPTY_SEKAI_STONE = register("empty_sekai_stone", new EmptySEKAIStoneBlock());
		EMPTY_SEKAI_TILES = register("empty_sekai_tiles", new EmptySEKAITilesBlock());
		EMPTY_SEKAI_TRUSS = register("empty_sekai_truss", new EmptySEKAITrussBlock());
		// Studiopolis Blocks
		POLISHED_STUDIOPOLIS_CONCRETE = register("polished_studiopolis_concrete", new PolishedStudiopolisConcreteBlock());
		SMOOTH_STUDIOPOLIS_CONCRETE = register("smooth_studiopolis_concrete", new SmoothStudiopolisConcreteBlock());
		STUDIOPOLIS_TILES = register("studiopolis_tiles", new StudiopolisTilesBlock());
		STUDIOPOLIS_TILE_STAIRS = register("studiopolis_tile_stairs", new StudiopolisTileStairsBlock());
		STUDIOPOLIS_TILE_SLAB = register("studiopolis_tile_slab", new StudiopolisTileSlabBlock());
		SMOOTH_STUDIOPOLIS_CONCRETE_STAIRS = register("smooth_studiopolis_concrete_stairs", new SmoothStudiopolisConcreteStairsBlock());
		SMOOTH_STUDIOPOLIS_CONCRETE_SLAB = register("smooth_studiopolis_concrete_slab", new SmoothStudiopolisConcreteSlabBlock());
		STUDIOPOLIS_TILE_PILLAR = register("studiopolis_tile_pillar", new StudiopolisTilePillarBlock());
		STUDIOPOLIS_TRUSS = register("studiopolis_truss", new StudiopolisTrussBlock());
		STUDIOPOLIS_LAMP = register("studiopolis_lamp", new StudiopolisLampBlock());

		// Fuyuki Blocks
		FUYUKI_WOOD = register("fuyuki_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_WOOD).mapColor(MapColor.TERRACOTTA_GRAY)));
		FUYUKI_LOG = register("fuyuki_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_LOG).mapColor(MapColor.TERRACOTTA_GRAY)));
		FUYUKI_PLANKS = register("fuyuki_planks",
				new Block(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS).mapColor(MapColor.OFF_WHITE)));
		FUYUKI_LEAVES = register("fuyuki_leaves",
				new Block(FabricBlockSettings.copyOf(Blocks.BIRCH_LEAVES)));
		FUYUKI_SAPLING = register("fuyuki_sapling", Saplings.FUYUKI_SAPLING);
		FUYUKI_STAIRS = register("fuyuki_stairs",
				new StairsBlock(Blocks.AIR.getDefaultState(), FabricBlockSettings.copyOf(Blocks.BIRCH_STAIRS).mapColor(MapColor.OFF_WHITE)));
		FUYUKI_SLAB = register("fuyuki_slab",
				new SlabBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_SLAB).mapColor(MapColor.OFF_WHITE)));
		FUYUKI_FENCE = register("fuyuki_fence",
				new FenceBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_FENCE).mapColor(MapColor.OFF_WHITE)));
		FUYUKI_FENCE_GATE = register("fuyuki_fence_gate",
				new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_FENCE_GATE).mapColor(MapColor.OFF_WHITE), WoodRegistry.FUYUKI_WOOD_TYPE));
		FUYUKI_PRESSURE_PLATE = register("fuyuki_pressure_plate",
				new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING, FabricBlockSettings.copyOf(Blocks.BIRCH_PRESSURE_PLATE).mapColor(MapColor.OFF_WHITE), WoodRegistry.FUYUKI_SET_TYPE));
		FUYUKI_BUTTON = register("fuyuki_button",
				new ButtonBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_BUTTON).mapColor(MapColor.OFF_WHITE), WoodRegistry.FUYUKI_SET_TYPE, 30, true));
		FUYUKI_DOOR = register("fuyuki_door",
				new DoorBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_DOOR), WoodRegistry.FUYUKI_SET_TYPE));
		FUYUKI_TRAPDOOR = register("fuyuki_trapdoor",
				new TrapdoorBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_TRAPDOOR).mapColor(MapColor.OFF_WHITE), WoodRegistry.FUYUKI_SET_TYPE));
		STRIPPED_FUYUKI_LOG = register("stripped_fuyuki_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_BIRCH_LOG).mapColor(MapColor.OFF_WHITE)));
		STRIPPED_FUYUKI_WOOD = register("stripped_fuyuki_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_BIRCH_WOOD).mapColor(MapColor.OFF_WHITE)));

		FUYUKI_SIGN = new SignBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_SIGN), WoodRegistry.FUYUKI_WOOD_TYPE);
		FUYUKI_WALL_SIGN = new WallSignBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_WALL_SIGN), WoodRegistry.FUYUKI_WOOD_TYPE);
		registerSign("fuyuki", FUYUKI_SIGN, FUYUKI_WALL_SIGN);

		FUYUKI_HANGING_SIGN = new HangingSignBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_HANGING_SIGN), WoodRegistry.FUYUKI_WOOD_TYPE);
		FUYUKI_WALL_HANGING_SIGN = new WallHangingSignBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_WALL_HANGING_SIGN), WoodRegistry.FUYUKI_WOOD_TYPE);
		registerHangingSign("fuyuki", FUYUKI_HANGING_SIGN, FUYUKI_WALL_HANGING_SIGN);

		// Miyashita Sakura Blocks
		MIYASHITA_SAKURA_WOOD = register("miyashita_sakura_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_WOOD).mapColor(MapColor.DARK_DULL_PINK)));
		MIYASHITA_SAKURA_LOG = register("miyashita_sakura_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_LOG).mapColor(MapColor.DARK_DULL_PINK)));
		MIYASHITA_SAKURA_PLANKS = register("miyashita_sakura_planks",
				new Block(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS).mapColor(MapColor.PINK)));
		MIYASHITA_SAKURA_LEAVES = register("miyashita_sakura_leaves",
				new Block(FabricBlockSettings.copyOf(Blocks.CHERRY_LEAVES)));
		MIYASHITA_SAKURA_SAPLING = register("miyashita_sakura_sapling", Saplings.MIYASHITA_SAKURA_SAPLING);
		MIYASHITA_SAKURA_STAIRS = register("miyashita_sakura_stairs",
				new StairsBlock(Blocks.AIR.getDefaultState(), FabricBlockSettings.copyOf(Blocks.CHERRY_STAIRS).mapColor(MapColor.PINK)));
		MIYASHITA_SAKURA_SLAB = register("miyashita_sakura_slab",
				new SlabBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_SLAB).mapColor(MapColor.PINK)));
		MIYASHITA_SAKURA_FENCE = register("miyashita_sakura_fence",
				new FenceBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_FENCE).mapColor(MapColor.PINK)));
		MIYASHITA_SAKURA_FENCE_GATE = register("miyashita_sakura_fence_gate",
				new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_FENCE_GATE).mapColor(MapColor.PINK), WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE));
		MIYASHITA_SAKURA_PRESSURE_PLATE = register("miyashita_sakura_pressure_plate",
				new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING, FabricBlockSettings.copyOf(Blocks.CHERRY_PRESSURE_PLATE).mapColor(MapColor.PINK), WoodRegistry.MIYASHITA_SAKURA_SET_TYPE));
		MIYASHITA_SAKURA_BUTTON = register("miyashita_sakura_button",
				new ButtonBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_BUTTON).mapColor(MapColor.PINK), WoodRegistry.MIYASHITA_SAKURA_SET_TYPE, 30, true));
		MIYASHITA_SAKURA_DOOR = register("miyashita_sakura_door",
				new DoorBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_DOOR), WoodRegistry.MIYASHITA_SAKURA_SET_TYPE));
		MIYASHITA_SAKURA_TRAPDOOR = register("miyashita_sakura_trapdoor",
				new TrapdoorBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_TRAPDOOR).mapColor(MapColor.PINK), WoodRegistry.MIYASHITA_SAKURA_SET_TYPE));
		STRIPPED_MIYASHITA_SAKURA_LOG = register("stripped_miyashita_sakura_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_CHERRY_LOG).mapColor(MapColor.PINK)));
		STRIPPED_MIYASHITA_SAKURA_WOOD = register("stripped_miyashita_sakura_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_CHERRY_WOOD).mapColor(MapColor.PINK)));

		MIYASHITA_SAKURA_SIGN = new SignBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_SIGN), WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE);
		MIYASHITA_SAKURA_WALL_SIGN = new WallSignBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_WALL_SIGN), WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE);
		registerSign("miyashita_sakura", MIYASHITA_SAKURA_SIGN, MIYASHITA_SAKURA_WALL_SIGN);

		MIYASHITA_SAKURA_HANGING_SIGN = new HangingSignBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_HANGING_SIGN), WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE);
		MIYASHITA_SAKURA_WALL_HANGING_SIGN = new WallHangingSignBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_WALL_HANGING_SIGN), WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE);
		registerHangingSign("miyashita_sakura", MIYASHITA_SAKURA_HANGING_SIGN, MIYASHITA_SAKURA_WALL_HANGING_SIGN);

		// Ashwood Blocks
		ASHWOOD_WOOD = register("ashwood_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_WOOD).mapColor(MapColor.TERRACOTTA_BLACK)));
		ASHWOOD_LOG = register("ashwood_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_LOG).mapColor(MapColor.TERRACOTTA_BLACK)));
		ASHWOOD_PLANKS = register("ashwood_planks",
				new Block(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS).mapColor(MapColor.IRON_GRAY)));
		ASHWOOD_LEAVES = register("ashwood_leaves",
				new Block(FabricBlockSettings.copyOf(Blocks.DARK_OAK_LEAVES)));
		ASHWOOD_SAPLING = register("ashwood_sapling", Saplings.ASHWOOD_SAPLING);
		ASHWOOD_STAIRS = register("ashwood_stairs",
				new StairsBlock(Blocks.AIR.getDefaultState(), FabricBlockSettings.copyOf(Blocks.DARK_OAK_STAIRS).mapColor(MapColor.IRON_GRAY)));
		ASHWOOD_SLAB = register("ashwood_slab",
				new SlabBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_SLAB).mapColor(MapColor.IRON_GRAY)));
		ASHWOOD_FENCE = register("ashwood_fence",
				new FenceBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_FENCE).mapColor(MapColor.IRON_GRAY)));
		ASHWOOD_FENCE_GATE = register("ashwood_fence_gate",
				new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_FENCE_GATE).mapColor(MapColor.IRON_GRAY), WoodRegistry.ASHWOOD_WOOD_TYPE));
		ASHWOOD_PRESSURE_PLATE = register("ashwood_pressure_plate",
				new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING, FabricBlockSettings.copyOf(Blocks.DARK_OAK_PRESSURE_PLATE).mapColor(MapColor.IRON_GRAY), WoodRegistry.ASHWOOD_SET_TYPE));
		ASHWOOD_BUTTON = register("ashwood_button",
				new ButtonBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_BUTTON).mapColor(MapColor.IRON_GRAY), WoodRegistry.ASHWOOD_SET_TYPE, 30, true));
		ASHWOOD_DOOR = register("ashwood_door",
				new DoorBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_DOOR), WoodRegistry.ASHWOOD_SET_TYPE));
		ASHWOOD_TRAPDOOR = register("ashwood_trapdoor",
				new TrapdoorBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_TRAPDOOR).mapColor(MapColor.IRON_GRAY), WoodRegistry.ASHWOOD_SET_TYPE));
		STRIPPED_ASHWOOD_LOG = register("stripped_ashwood_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_DARK_OAK_LOG).mapColor(MapColor.IRON_GRAY)));
		STRIPPED_ASHWOOD_WOOD = register("stripped_ashwood_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_DARK_OAK_WOOD).mapColor(MapColor.IRON_GRAY)));

		ASHWOOD_SIGN = new SignBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_SIGN), WoodRegistry.ASHWOOD_WOOD_TYPE);
		ASHWOOD_WALL_SIGN = new WallSignBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_WALL_SIGN), WoodRegistry.ASHWOOD_WOOD_TYPE);
		registerSign("ashwood", ASHWOOD_SIGN, ASHWOOD_WALL_SIGN);

		ASHWOOD_HANGING_SIGN = new HangingSignBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_HANGING_SIGN), WoodRegistry.ASHWOOD_WOOD_TYPE);
		ASHWOOD_WALL_HANGING_SIGN = new WallHangingSignBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_WALL_HANGING_SIGN), WoodRegistry.ASHWOOD_WOOD_TYPE);
		registerHangingSign("ashwood", ASHWOOD_HANGING_SIGN, ASHWOOD_WALL_HANGING_SIGN);

		// hinoki
		HINOKI_WOOD = register("hinoki_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_WOOD)));
		HINOKI_LOG = register("hinoki_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_LOG)));
		HINOKI_PLANKS = register("hinoki_planks",
				new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS)));
		HINOKI_LEAVES = register("hinoki_leaves",
				new Block(FabricBlockSettings.copyOf(Blocks.OAK_LEAVES)));
		HINOKI_SAPLING = register("hinoki_sapling", Saplings.HINOKI_SAPLING);
		HINOKI_STAIRS = register("hinoki_stairs",
				new StairsBlock(Blocks.AIR.getDefaultState(), FabricBlockSettings.copyOf(Blocks.OAK_STAIRS)));
		HINOKI_SLAB = register("hinoki_slab",
				new SlabBlock(FabricBlockSettings.copyOf(Blocks.OAK_SLAB)));
		HINOKI_FENCE = register("hinoki_fence",
				new FenceBlock(FabricBlockSettings.copyOf(Blocks.OAK_FENCE)));
		HINOKI_FENCE_GATE = register("hinoki_fence_gate",
				new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.OAK_FENCE_GATE), WoodRegistry.HINOKI_WOOD_TYPE));
		HINOKI_PRESSURE_PLATE = register("hinoki_pressure_plate",
				new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING, FabricBlockSettings.copyOf(Blocks.OAK_PRESSURE_PLATE), WoodRegistry.HINOKI_SET_TYPE));
		HINOKI_BUTTON = register("hinoki_button",
				new ButtonBlock(FabricBlockSettings.copyOf(Blocks.OAK_BUTTON), WoodRegistry.HINOKI_SET_TYPE, 30, true));
		HINOKI_DOOR = register("hinoki_door",
				new DoorBlock(FabricBlockSettings.copyOf(Blocks.OAK_DOOR), WoodRegistry.HINOKI_SET_TYPE));
		HINOKI_TRAPDOOR = register("hinoki_trapdoor",
				new TrapdoorBlock(FabricBlockSettings.copyOf(Blocks.OAK_TRAPDOOR), WoodRegistry.HINOKI_SET_TYPE));
		STRIPPED_HINOKI_LOG = register("stripped_hinoki_log",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_LOG)));
		STRIPPED_HINOKI_WOOD = register("stripped_hinoki_wood",
				new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_WOOD)));

		HINOKI_SIGN = new SignBlock(FabricBlockSettings.copyOf(Blocks.OAK_SIGN), WoodRegistry.HINOKI_WOOD_TYPE);
		HINOKI_WALL_SIGN = new WallSignBlock(FabricBlockSettings.copyOf(Blocks.OAK_WALL_SIGN), WoodRegistry.HINOKI_WOOD_TYPE);
		registerSign("hinoki", HINOKI_SIGN, HINOKI_WALL_SIGN);

		HINOKI_HANGING_SIGN = new HangingSignBlock(FabricBlockSettings.copyOf(Blocks.OAK_HANGING_SIGN), WoodRegistry.HINOKI_WOOD_TYPE);
		HINOKI_WALL_HANGING_SIGN = new WallHangingSignBlock(FabricBlockSettings.copyOf(Blocks.OAK_WALL_HANGING_SIGN), WoodRegistry.HINOKI_WOOD_TYPE);
		registerHangingSign("hinoki", HINOKI_HANGING_SIGN, HINOKI_WALL_HANGING_SIGN);

		// fuck you
		LABYRINTH_STONE = register("labyrinth_stone",
				new LabyrinthStoneBlockFamily.LabyrinthBaseBlock(LabyrinthStoneBlockFamily.PROPERTIES, () -> COBBLED_LABYRINTH_STONE.asItem()));
		// cobbled
		COBBLED_LABYRINTH_STONE = register("cobbled_labyrinth_stone",
				new LabyrinthStoneBlockFamily.LabyrinthBaseBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));
		COBBLED_LABYRINTH_STONE_STAIRS = register("cobbled_labyrinth_stone_stairs",
				new LabyrinthStoneBlockFamily.LabyrinthBaseStairBlock(Blocks.AIR.getDefaultState(), LabyrinthStoneBlockFamily.PROPERTIES, null));
		COBBLED_LABYRINTH_STONE_SLAB = register("cobbled_labyrinth_stone_slab",
				new LabyrinthStoneBlockFamily.LabyrinthBaseSlabBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));
		// polished
		POLISHED_LABYRINTH_STONE = register("polished_labyrinth_stone",
				new LabyrinthStoneBlockFamily.LabyrinthBaseBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));
		POLISHED_LABYRINTH_STONE_STAIRS = register("polished_labyrinth_stone_stairs",
				new LabyrinthStoneBlockFamily.LabyrinthBaseStairBlock(Blocks.AIR.getDefaultState(), LabyrinthStoneBlockFamily.PROPERTIES, null));
		POLISHED_LABYRINTH_STONE_SLAB = register("polished_labyrinth_stone_slab",
				new LabyrinthStoneBlockFamily.LabyrinthBaseSlabBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));

		POLISHED_LABYRINTH_STONE_BRICKS = register("polished_labyrinth_stone_bricks",
				new LabyrinthStoneBlockFamily.LabyrinthBaseBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));
		POLISHED_LABYRINTH_STONE_BRICK_STAIRS = register("polished_labyrinth_stone_brick_stairs",
				new LabyrinthStoneBlockFamily.LabyrinthBaseStairBlock(Blocks.AIR.getDefaultState(), LabyrinthStoneBlockFamily.PROPERTIES, null));
		POLISHED_LABYRINTH_STONE_BRICK_SLAB = register("polished_labyrinth_stone_brick_slab",
				new LabyrinthStoneBlockFamily.LabyrinthBaseSlabBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));

		POLISHED_LABYRINTH_STONE_TILES = register("polished_labyrinth_stone_tiles",
				new LabyrinthStoneBlockFamily.LabyrinthBaseBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));
		POLISHED_LABYRINTH_STONE_TILE_STAIRS = register("polished_labyrinth_stone_tile_stairs",
				new LabyrinthStoneBlockFamily.LabyrinthBaseStairBlock(Blocks.AIR.getDefaultState(), LabyrinthStoneBlockFamily.PROPERTIES, null));
		POLISHED_LABYRINTH_STONE_TILE_SLAB = register("polished_labyrinth_stone_tile_slab",
				new LabyrinthStoneBlockFamily.LabyrinthBaseSlabBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));

		CHISELED_LABYRINTH_STONE = register("chiseled_labyrinth_stone",
				new LabyrinthStoneBlockFamily.LabyrinthBaseBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));
		CHISELED_LABYRINTH_STONE_STAIRS = register("chiseled_labyrinth_stone_stairs",
				new LabyrinthStoneBlockFamily.LabyrinthBaseStairBlock(Blocks.AIR.getDefaultState(), LabyrinthStoneBlockFamily.PROPERTIES, null));
		CHISELED_LABYRINTH_STONE_SLAB = register("chiseled_labyrinth_stone_slab",
				new LabyrinthStoneBlockFamily.LabyrinthBaseSlabBlock(LabyrinthStoneBlockFamily.PROPERTIES, null));

		TrafficLamps.registerBlocks();
		BlackVolcanicSand.register();

		CRYOCULUS = register("cryoculus", new CryoculusBlock(AbstractBlock.Settings.create()));

		// stripping??!?!!??!! in MY family friendly video game???!?!?!?
		StrippableBlockRegistry.register(FUYUKI_LOG, STRIPPED_FUYUKI_LOG);
		StrippableBlockRegistry.register(FUYUKI_WOOD, STRIPPED_FUYUKI_WOOD);
		StrippableBlockRegistry.register(MIYASHITA_SAKURA_LOG, STRIPPED_MIYASHITA_SAKURA_LOG);
		StrippableBlockRegistry.register(MIYASHITA_SAKURA_WOOD, STRIPPED_MIYASHITA_SAKURA_WOOD);
		StrippableBlockRegistry.register(ASHWOOD_LOG, STRIPPED_ASHWOOD_LOG);
		StrippableBlockRegistry.register(ASHWOOD_WOOD, STRIPPED_ASHWOOD_WOOD);

		addToTabs(FUYUKI_WOOD, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_PLANKS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_LEAVES, ItemGroups.NATURAL);
		addToTabs(FUYUKI_SAPLING, ItemGroups.NATURAL);
		addToTabs(FUYUKI_STAIRS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_SLAB, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_FENCE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_FENCE_GATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_PRESSURE_PLATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_BUTTON, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_DOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(FUYUKI_TRAPDOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_FUYUKI_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_FUYUKI_WOOD, ItemGroups.BUILDING_BLOCKS);

		addToTabs(MIYASHITA_SAKURA_WOOD, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_PLANKS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_LEAVES, ItemGroups.NATURAL);
		addToTabs(MIYASHITA_SAKURA_SAPLING, ItemGroups.NATURAL);
		addToTabs(MIYASHITA_SAKURA_STAIRS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_SLAB, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_FENCE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_FENCE_GATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_PRESSURE_PLATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_BUTTON, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_DOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(MIYASHITA_SAKURA_TRAPDOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_MIYASHITA_SAKURA_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_MIYASHITA_SAKURA_WOOD, ItemGroups.BUILDING_BLOCKS);

		addToTabs(ASHWOOD_WOOD, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_PLANKS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_LEAVES, ItemGroups.NATURAL);
		addToTabs(ASHWOOD_SAPLING, ItemGroups.NATURAL);
		addToTabs(ASHWOOD_STAIRS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_SLAB, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_FENCE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_FENCE_GATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_PRESSURE_PLATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_BUTTON, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_DOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(ASHWOOD_TRAPDOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_ASHWOOD_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_ASHWOOD_WOOD, ItemGroups.BUILDING_BLOCKS);

		addToTabs(HINOKI_WOOD, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_PLANKS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_LEAVES, ItemGroups.NATURAL);
		addToTabs(HINOKI_SAPLING, ItemGroups.NATURAL);
		addToTabs(HINOKI_STAIRS, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_SLAB, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_FENCE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_FENCE_GATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_PRESSURE_PLATE, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_BUTTON, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_DOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(HINOKI_TRAPDOOR, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_HINOKI_LOG, ItemGroups.BUILDING_BLOCKS);
		addToTabs(STRIPPED_HINOKI_WOOD, ItemGroups.BUILDING_BLOCKS);

	}

	public static void clientLoad() {
		// hateful
		EmptySEKAIStoneBlock.clientInit();
		EmptySEKAITilesBlock.clientInit();
		EmptySEKAITrussBlock.clientInit();
		PolishedStudiopolisConcreteBlock.clientInit();
		SmoothStudiopolisConcreteBlock.clientInit();
		SmoothStudiopolisConcreteStairsBlock.clientInit();
		SmoothStudiopolisConcreteSlabBlock.clientInit();
		StudiopolisTilesBlock.clientInit();
		StudiopolisTileStairsBlock.clientInit();
		StudiopolisTileSlabBlock.clientInit();
		StudiopolisTilePillarBlock.clientInit();
		StudiopolisTrussBlock.clientInit();
		StudiopolisLampBlock.clientInit();

		BlockRenderLayerMap.INSTANCE.putBlock(FUYUKI_LEAVES, RenderLayer.getCutoutMipped());
		BlockRenderLayerMap.INSTANCE.putBlock(MIYASHITA_SAKURA_LEAVES, RenderLayer.getCutoutMipped());
		BlockRenderLayerMap.INSTANCE.putBlock(ASHWOOD_LEAVES, RenderLayer.getCutoutMipped());
		BlockRenderLayerMap.INSTANCE.putBlock(HINOKI_LEAVES, RenderLayer.getCutoutMipped());

		Saplings.clientInit();

		LabyrinthStoneBlockFamily.clientInit();

		TrafficLamps.clientInit();
		BlackVolcanicSand.clientInit();
	}

	private static Block register(String registryName, Block block) {
		return Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, registryName), block);
	}

	private static void addToTabs(Block block, RegistryKey<ItemGroup> itemGroupRegistryKey) {
		ItemGroupEvents.modifyEntriesEvent(itemGroupRegistryKey).register(content -> content.add(block));
	}

	private static void registerSign(String woodName, Block standingSign, Block wallSign) {
		Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, woodName + "_sign"), standingSign);
		Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, woodName + "_wall_sign"), wallSign);

		Item item = Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, woodName + "_sign"),
				new SignItem(new Item.Settings().maxCount(16), standingSign, wallSign));

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> content.add(item));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(item));
	}

	private static void registerHangingSign(String woodName, Block hangingSign, Block wallHangingSign) {
		Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, woodName + "_hanging_sign"), hangingSign);
		Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, woodName + "_wall_hanging_sign"), wallHangingSign);

		Item item = Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, woodName + "_hanging_sign"),
				new HangingSignItem(hangingSign, wallHangingSign, new Item.Settings().maxCount(16)));

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> content.add(item));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(item));
	}
}
