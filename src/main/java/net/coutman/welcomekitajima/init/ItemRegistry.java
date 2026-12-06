package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.item.*;
import net.coutman.welcomekitajima.item.specialty.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.coutman.welcomekitajima.WelcomeKitajima;

public class ItemRegistry {
	public static Item EMPTY_SEKAI_STONE;
	public static Item EMPTY_SEKAI_TILES;
	public static Item EMPTY_SEKAI_TRUSS;
	// studiopolis
	public static Item POLISHED_STUDIOPOLIS_CONCRETE;
	public static Item SMOOTH_STUDIOPOLIS_CONCRETE;
	public static Item SMOOTH_STUDIOPOLIS_CONCRETE_STAIRS;
	public static Item SMOOTH_STUDIOPOLIS_CONCRETE_SLAB;
	public static Item STUDIOPOLIS_TILES;
	public static Item STUDIOPOLIS_TILE_STAIRS;
	public static Item STUDIOPOLIS_TILE_SLAB;
	public static Item STUDIOPOLIS_TILE_PILLAR;
	public static Item STUDIOPOLIS_TRUSS;
	public static Item STUDIOPOLIS_LAMP;
	// misc
	public static Item WOODEN_MIPS_DOOR;
	public static Item SINGLE_STAR_WOODEN_MIPS_DOOR;
	public static Item METAL_MIPS_DOOR;
	// specialties
	public static Item SECRET_ART;
	public static Item KNUCKLE_SANDWICH;
	// banner patterns because fuck you
	public static Item PYRO_BANNER_PATTERN;
	public static Item HYDRO_BANNER_PATTERN;
	public static Item ANEMO_BANNER_PATTERN;
	public static Item ELECTRO_BANNER_PATTERN;
	public static Item DENDRO_BANNER_PATTERN;
	public static Item CRYO_BANNER_PATTERN;
	public static Item GEO_BANNER_PATTERN;
	public static Item MIYASHITA_BANNER_PATTERN;
	// boss drops
	public static Item PROJECTION_PYRO_DROP;
	public static Item PROJECTION_ELECTRO_DROP;

	// tree
	public static Item FUYUKI_LOG;
	public static Item MIYASHITA_SAKURA_LOG;
	public static Item ASHWOOD_LOG;
	public static Item HINOKI_LOG;

	public static Item FUYUKI_WOOD;
	public static Item MIYASHITA_SAKURA_WOOD;
	public static Item ASHWOOD_WOOD;
	public static Item HINOKI_WOOD;

	public static Item FUYUKI_PLANKS;
	public static Item MIYASHITA_SAKURA_PLANKS;
	public static Item ASHWOOD_PLANKS;
	public static Item HINOKI_PLANKS;

	public static Item FUYUKI_LEAVES;
	public static Item MIYASHITA_SAKURA_LEAVES;
	public static Item ASHWOOD_LEAVES;
	public static Item HINOKI_LEAVES;

	public static Item FUYUKI_SAPLING;
	public static Item MIYASHITA_SAKURA_SAPLING;
	public static Item ASHWOOD_SAPLING;
	public static Item HINOKI_SAPLING;

	public static Item FUYUKI_STAIRS;
	public static Item MIYASHITA_SAKURA_STAIRS;
	public static Item ASHWOOD_STAIRS;
	public static Item HINOKI_STAIRS;

	public static Item FUYUKI_SLAB;
	public static Item MIYASHITA_SAKURA_SLAB;
	public static Item ASHWOOD_SLAB;
	public static Item HINOKI_SLAB;

	public static Item FUYUKI_FENCE;
	public static Item MIYASHITA_SAKURA_FENCE;
	public static Item ASHWOOD_FENCE;
	public static Item HINOKI_FENCE;

	public static Item FUYUKI_FENCE_GATE;
	public static Item MIYASHITA_SAKURA_FENCE_GATE;
	public static Item ASHWOOD_FENCE_GATE;
	public static Item HINOKI_FENCE_GATE;

	public static Item FUYUKI_PRESSURE_PLATE;
	public static Item MIYASHITA_SAKURA_PRESSURE_PLATE;
	public static Item ASHWOOD_PRESSURE_PLATE;
	public static Item HINOKI_PRESSURE_PLATE;

	public static Item FUYUKI_BUTTON;
	public static Item MIYASHITA_SAKURA_BUTTON;
	public static Item ASHWOOD_BUTTON;
	public static Item HINOKI_BUTTON;

	public static Item FUYUKI_DOOR;
	public static Item MIYASHITA_SAKURA_DOOR;
	public static Item ASHWOOD_DOOR;
	public static Item HINOKI_DOOR;

	public static Item FUYUKI_TRAPDOOR;
	public static Item MIYASHITA_SAKURA_TRAPDOOR;
	public static Item ASHWOOD_TRAPDOOR;
	public static Item HINOKI_TRAPDOOR;

	public static Item STRIPPED_FUYUKI_LOG;
	public static Item STRIPPED_MIYASHITA_SAKURA_LOG;
	public static Item STRIPPED_ASHWOOD_LOG;
	public static Item STRIPPED_HINOKI_LOG;

	public static Item STRIPPED_FUYUKI_WOOD;
	public static Item STRIPPED_MIYASHITA_SAKURA_WOOD;
	public static Item STRIPPED_ASHWOOD_WOOD;
	public static Item STRIPPED_HINOKI_WOOD;

	// fuck off
	public static Item LABYRINTH_STONE;
	public static Item COBBLED_LABYRINTH_STONE;
	public static Item COBBLED_LABYRINTH_STONE_STAIRS;
	public static Item COBBLED_LABYRINTH_STONE_SLAB;
	public static Item POLISHED_LABYRINTH_STONE;
	public static Item POLISHED_LABYRINTH_STONE_STAIRS;
	public static Item POLISHED_LABYRINTH_STONE_SLAB;
	public static Item POLISHED_LABYRINTH_STONE_BRICKS;
	public static Item POLISHED_LABYRINTH_STONE_BRICK_STAIRS;
	public static Item POLISHED_LABYRINTH_STONE_BRICK_SLAB;
	public static Item POLISHED_LABYRINTH_STONE_TILES;
	public static Item POLISHED_LABYRINTH_STONE_TILE_STAIRS;
	public static Item POLISHED_LABYRINTH_STONE_TILE_SLAB;
	public static Item CHISELED_LABYRINTH_STONE;
	public static Item CHISELED_LABYRINTH_STONE_STAIRS;
	public static Item CHISELED_LABYRINTH_STONE_SLAB;

	// oculi
	public static Item CRYOCULUS;

	public static void load() {
		// empty sekai blocks
		EMPTY_SEKAI_STONE = register("empty_sekai_stone", new BlockItem(BlockRegistry.EMPTY_SEKAI_STONE, new Item.Settings()));
		EMPTY_SEKAI_TILES = register("empty_sekai_tiles", new BlockItem(BlockRegistry.EMPTY_SEKAI_TILES, new Item.Settings()));
		EMPTY_SEKAI_TRUSS = register("empty_sekai_truss", new BlockItem(BlockRegistry.EMPTY_SEKAI_TRUSS, new Item.Settings()));

		// studiopolis
		POLISHED_STUDIOPOLIS_CONCRETE = register("polished_studiopolis_concrete", new BlockItem(BlockRegistry.POLISHED_STUDIOPOLIS_CONCRETE, new Item.Settings()));
		SMOOTH_STUDIOPOLIS_CONCRETE = register("smooth_studiopolis_concrete", new BlockItem(BlockRegistry.SMOOTH_STUDIOPOLIS_CONCRETE, new Item.Settings()));
		SMOOTH_STUDIOPOLIS_CONCRETE_STAIRS = register("smooth_studiopolis_concrete_stairs", new BlockItem(BlockRegistry.SMOOTH_STUDIOPOLIS_CONCRETE_STAIRS, new Item.Settings()));
		SMOOTH_STUDIOPOLIS_CONCRETE_SLAB = register("smooth_studiopolis_concrete_slab", new BlockItem(BlockRegistry.SMOOTH_STUDIOPOLIS_CONCRETE_SLAB, new Item.Settings()));
		STUDIOPOLIS_TILES = register("studiopolis_tiles", new BlockItem(BlockRegistry.STUDIOPOLIS_TILES, new Item.Settings()));
		STUDIOPOLIS_TILE_STAIRS = register("studiopolis_tile_stairs", new BlockItem(BlockRegistry.STUDIOPOLIS_TILE_STAIRS, new Item.Settings()));
		STUDIOPOLIS_TILE_SLAB = register("studiopolis_tile_slab", new BlockItem(BlockRegistry.STUDIOPOLIS_TILE_SLAB, new Item.Settings()));
		STUDIOPOLIS_TILE_PILLAR = register("studiopolis_tile_pillar", new BlockItem(BlockRegistry.STUDIOPOLIS_TILE_PILLAR, new Item.Settings()));
		STUDIOPOLIS_TRUSS = register("studiopolis_truss", new BlockItem(BlockRegistry.STUDIOPOLIS_TRUSS, new Item.Settings()));
		STUDIOPOLIS_LAMP = register("studiopolis_lamp", new BlockItem(BlockRegistry.STUDIOPOLIS_LAMP, new Item.Settings()));


		Vision.register();
		Projection.register();

		ACCBadges.register();
		GolemBolts.register();
		RadiantDroplets.register();

		KitajimaLocalSpecialty.register();
		MiyashitaLocalSpecialty.register();
		HanasatoLocalSpecialty.register();

		TransformEssence.register();

		WeaponBillet.registerBilletFamilies();

		SwordWeapon.register();
		BowWeapon.register();
		ClaymoreWeapon.register();
		CatalystWeapon.register();

		PolearmWeapon.register();

		SoulFragmentDrop.register();

		LosSpawnEggs.register();

		ElementCrystals.registerCrystals();

		// boss drops
		PROJECTION_PYRO_DROP = register("projection_pyro_drop", new ProjectionPyroDrop());
		PROJECTION_ELECTRO_DROP = register("projection_electro_drop", new ProjectionElectroDrop());

		// specialty foods
		SECRET_ART = register("secret_art", new CitlaliTataco());
		KNUCKLE_SANDWICH = register("knuckle_sandwich", new KnucklesToast());

		// AAAAAAAAAAAAA
		PYRO_BANNER_PATTERN = register("pyro_banner_pattern", new PyroPatternItem());
		HYDRO_BANNER_PATTERN = register("hydro_banner_pattern", new HydroPatternItem());
		ANEMO_BANNER_PATTERN = register("anemo_banner_pattern", new AnemoPatternItem());
		ELECTRO_BANNER_PATTERN = register("electro_banner_pattern", new ElectroPatternItem());
		DENDRO_BANNER_PATTERN = register("dendro_banner_pattern", new DendroPatternItem());
		CRYO_BANNER_PATTERN = register("cryo_banner_pattern", new CryoPatternItem());
		GEO_BANNER_PATTERN = register("geo_banner_pattern", new GeoPatternItem());
		MIYASHITA_BANNER_PATTERN = register("miyashita_banner_pattern", new MiyashitaSakuraPatternItem());

		// fuyuki
		FUYUKI_LOG = register("fuyuki_log", new BlockItem(BlockRegistry.FUYUKI_LOG, new Item.Settings()));
		FUYUKI_WOOD = register("fuyuki_wood", new BlockItem(BlockRegistry.FUYUKI_WOOD, new Item.Settings()));
		STRIPPED_FUYUKI_LOG = register("stripped_fuyuki_log", new BlockItem(BlockRegistry.STRIPPED_FUYUKI_LOG, new Item.Settings()));
		STRIPPED_FUYUKI_WOOD = register("stripped_fuyuki_wood", new BlockItem(BlockRegistry.STRIPPED_FUYUKI_WOOD, new Item.Settings()));
		FUYUKI_LEAVES = register("fuyuki_leaves", new BlockItem(BlockRegistry.FUYUKI_LEAVES, new Item.Settings()));
		FUYUKI_SAPLING = register("fuyuki_sapling", new BlockItem(BlockRegistry.FUYUKI_SAPLING, new Item.Settings()));
		FUYUKI_PLANKS = register("fuyuki_planks", new BlockItem(BlockRegistry.FUYUKI_PLANKS, new Item.Settings()));
		FUYUKI_STAIRS = register("fuyuki_stairs", new BlockItem(BlockRegistry.FUYUKI_STAIRS, new Item.Settings()));
		FUYUKI_SLAB = register("fuyuki_slab", new BlockItem(BlockRegistry.FUYUKI_SLAB, new Item.Settings()));
		FUYUKI_FENCE = register("fuyuki_fence", new BlockItem(BlockRegistry.FUYUKI_FENCE, new Item.Settings()));
		FUYUKI_FENCE_GATE = register("fuyuki_fence_gate", new BlockItem(BlockRegistry.FUYUKI_FENCE_GATE, new Item.Settings()));
		FUYUKI_DOOR = register("fuyuki_door", new BlockItem(BlockRegistry.FUYUKI_DOOR, new Item.Settings()));
		FUYUKI_TRAPDOOR = register("fuyuki_trapdoor", new BlockItem(BlockRegistry.FUYUKI_TRAPDOOR, new Item.Settings()));
		FUYUKI_PRESSURE_PLATE = register("fuyuki_pressure_plate", new BlockItem(BlockRegistry.FUYUKI_PRESSURE_PLATE, new Item.Settings()));
		FUYUKI_BUTTON = register("fuyuki_button", new BlockItem(BlockRegistry.FUYUKI_BUTTON, new Item.Settings()));

		// miyashita_sakura
		MIYASHITA_SAKURA_LOG = register("miyashita_sakura_log", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_LOG, new Item.Settings()));
		MIYASHITA_SAKURA_WOOD = register("miyashita_sakura_wood", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_WOOD, new Item.Settings()));
		STRIPPED_MIYASHITA_SAKURA_LOG = register("stripped_miyashita_sakura_log", new BlockItem(BlockRegistry.STRIPPED_MIYASHITA_SAKURA_LOG, new Item.Settings()));
		STRIPPED_MIYASHITA_SAKURA_WOOD = register("stripped_miyashita_sakura_wood", new BlockItem(BlockRegistry.STRIPPED_MIYASHITA_SAKURA_WOOD, new Item.Settings()));
		MIYASHITA_SAKURA_LEAVES = register("miyashita_sakura_leaves", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_LEAVES, new Item.Settings()));
		MIYASHITA_SAKURA_SAPLING = register("miyashita_sakura_sapling", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_SAPLING, new Item.Settings()));
		MIYASHITA_SAKURA_PLANKS = register("miyashita_sakura_planks", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_PLANKS, new Item.Settings()));
		MIYASHITA_SAKURA_STAIRS = register("miyashita_sakura_stairs", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_STAIRS, new Item.Settings()));
		MIYASHITA_SAKURA_SLAB = register("miyashita_sakura_slab", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_SLAB, new Item.Settings()));
		MIYASHITA_SAKURA_FENCE = register("miyashita_sakura_fence", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_FENCE, new Item.Settings()));
		MIYASHITA_SAKURA_FENCE_GATE = register("miyashita_sakura_fence_gate", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_FENCE_GATE, new Item.Settings()));
		MIYASHITA_SAKURA_DOOR = register("miyashita_sakura_door", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_DOOR, new Item.Settings()));
		MIYASHITA_SAKURA_TRAPDOOR = register("miyashita_sakura_trapdoor", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_TRAPDOOR, new Item.Settings()));
		MIYASHITA_SAKURA_PRESSURE_PLATE = register("miyashita_sakura_pressure_plate", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_PRESSURE_PLATE, new Item.Settings()));
		MIYASHITA_SAKURA_BUTTON = register("miyashita_sakura_button", new BlockItem(BlockRegistry.MIYASHITA_SAKURA_BUTTON, new Item.Settings()));

		// ashwood
		ASHWOOD_LOG = register("ashwood_log", new BlockItem(BlockRegistry.ASHWOOD_LOG, new Item.Settings()));
		ASHWOOD_WOOD = register("ashwood_wood", new BlockItem(BlockRegistry.ASHWOOD_WOOD, new Item.Settings()));
		STRIPPED_ASHWOOD_LOG = register("stripped_ashwood_log", new BlockItem(BlockRegistry.STRIPPED_ASHWOOD_LOG, new Item.Settings()));
		STRIPPED_ASHWOOD_WOOD = register("stripped_ashwood_wood", new BlockItem(BlockRegistry.STRIPPED_ASHWOOD_WOOD, new Item.Settings()));
		ASHWOOD_LEAVES = register("ashwood_leaves", new BlockItem(BlockRegistry.ASHWOOD_LEAVES, new Item.Settings()));
		ASHWOOD_SAPLING = register("ashwood_sapling", new BlockItem(BlockRegistry.ASHWOOD_SAPLING, new Item.Settings()));
		ASHWOOD_PLANKS = register("ashwood_planks", new BlockItem(BlockRegistry.ASHWOOD_PLANKS, new Item.Settings()));
		ASHWOOD_STAIRS = register("ashwood_stairs", new BlockItem(BlockRegistry.ASHWOOD_STAIRS, new Item.Settings()));
		ASHWOOD_SLAB = register("ashwood_slab", new BlockItem(BlockRegistry.ASHWOOD_SLAB, new Item.Settings()));
		ASHWOOD_FENCE = register("ashwood_fence", new BlockItem(BlockRegistry.ASHWOOD_FENCE, new Item.Settings()));
		ASHWOOD_FENCE_GATE = register("ashwood_fence_gate", new BlockItem(BlockRegistry.ASHWOOD_FENCE_GATE, new Item.Settings()));
		ASHWOOD_DOOR = register("ashwood_door", new BlockItem(BlockRegistry.ASHWOOD_DOOR, new Item.Settings()));
		ASHWOOD_TRAPDOOR = register("ashwood_trapdoor", new BlockItem(BlockRegistry.ASHWOOD_TRAPDOOR, new Item.Settings()));
		ASHWOOD_PRESSURE_PLATE = register("ashwood_pressure_plate", new BlockItem(BlockRegistry.ASHWOOD_PRESSURE_PLATE, new Item.Settings()));
		ASHWOOD_BUTTON = register("ashwood_button", new BlockItem(BlockRegistry.ASHWOOD_BUTTON, new Item.Settings()));

		// hinoki
		HINOKI_LOG = register("hinoki_log", new BlockItem(BlockRegistry.HINOKI_LOG, new Item.Settings()));
		HINOKI_WOOD = register("hinoki_wood", new BlockItem(BlockRegistry.HINOKI_WOOD, new Item.Settings()));
		STRIPPED_HINOKI_LOG = register("stripped_hinoki_log", new BlockItem(BlockRegistry.STRIPPED_HINOKI_LOG, new Item.Settings()));
		STRIPPED_HINOKI_WOOD = register("stripped_hinoki_wood", new BlockItem(BlockRegistry.STRIPPED_HINOKI_WOOD, new Item.Settings()));
		HINOKI_LEAVES = register("hinoki_leaves", new BlockItem(BlockRegistry.HINOKI_LEAVES, new Item.Settings()));
		HINOKI_SAPLING = register("hinoki_sapling", new BlockItem(BlockRegistry.HINOKI_SAPLING, new Item.Settings()));
		HINOKI_PLANKS = register("hinoki_planks", new BlockItem(BlockRegistry.HINOKI_PLANKS, new Item.Settings()));
		HINOKI_STAIRS = register("hinoki_stairs", new BlockItem(BlockRegistry.HINOKI_STAIRS, new Item.Settings()));
		HINOKI_SLAB = register("hinoki_slab", new BlockItem(BlockRegistry.HINOKI_SLAB, new Item.Settings()));
		HINOKI_FENCE = register("hinoki_fence", new BlockItem(BlockRegistry.HINOKI_FENCE, new Item.Settings()));
		HINOKI_FENCE_GATE = register("hinoki_fence_gate", new BlockItem(BlockRegistry.HINOKI_FENCE_GATE, new Item.Settings()));
		HINOKI_DOOR = register("hinoki_door", new BlockItem(BlockRegistry.HINOKI_DOOR, new Item.Settings()));
		HINOKI_TRAPDOOR = register("hinoki_trapdoor", new BlockItem(BlockRegistry.HINOKI_TRAPDOOR, new Item.Settings()));
		HINOKI_PRESSURE_PLATE = register("hinoki_pressure_plate", new BlockItem(BlockRegistry.HINOKI_PRESSURE_PLATE, new Item.Settings()));
		HINOKI_BUTTON = register("hinoki_button", new BlockItem(BlockRegistry.HINOKI_BUTTON, new Item.Settings()));

		// fucking piece of shit I hate you
		LABYRINTH_STONE = register("labyrinth_stone", new BlockItem(BlockRegistry.LABYRINTH_STONE, new Item.Settings()));
		COBBLED_LABYRINTH_STONE = register("cobbled_labyrinth_stone", new BlockItem(BlockRegistry.COBBLED_LABYRINTH_STONE, new Item.Settings()));
		COBBLED_LABYRINTH_STONE_STAIRS = register("cobbled_labyrinth_stone_stairs", new BlockItem(BlockRegistry.COBBLED_LABYRINTH_STONE_STAIRS, new Item.Settings()));
		COBBLED_LABYRINTH_STONE_SLAB = register("cobbled_labyrinth_stone_slab", new BlockItem(BlockRegistry.COBBLED_LABYRINTH_STONE_SLAB, new Item.Settings()));
		POLISHED_LABYRINTH_STONE = register("polished_labyrinth_stone", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_STAIRS = register("polished_labyrinth_stone_stairs", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_STAIRS, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_SLAB = register("polished_labyrinth_stone_slab", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_SLAB, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_BRICKS = register("polished_labyrinth_stone_bricks", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_BRICKS, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_BRICK_STAIRS = register("polished_labyrinth_stone_brick_stairs", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_BRICK_STAIRS, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_BRICK_SLAB = register("polished_labyrinth_stone_brick_slab", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_BRICK_SLAB, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_TILES = register("polished_labyrinth_stone_tiles", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_TILES, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_TILE_STAIRS = register("polished_labyrinth_stone_tile_stairs", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_TILE_STAIRS, new Item.Settings()));
		POLISHED_LABYRINTH_STONE_TILE_SLAB = register("polished_labyrinth_stone_tile_slab", new BlockItem(BlockRegistry.POLISHED_LABYRINTH_STONE_TILE_SLAB, new Item.Settings()));
		CHISELED_LABYRINTH_STONE = register("chiseled_labyrinth_stone", new BlockItem(BlockRegistry.CHISELED_LABYRINTH_STONE, new Item.Settings()));
		CHISELED_LABYRINTH_STONE_STAIRS = register("chiseled_labyrinth_stone_stairs", new BlockItem(BlockRegistry.CHISELED_LABYRINTH_STONE_STAIRS, new Item.Settings()));
		CHISELED_LABYRINTH_STONE_SLAB = register("chiseled_labyrinth_stone_slab", new BlockItem(BlockRegistry.CHISELED_LABYRINTH_STONE_SLAB, new Item.Settings()));

		CRYOCULUS = register("cryoculus", new BlockItem(BlockRegistry.CRYOCULUS, new Item.Settings()));
	}

	private static Item register(String registryName, Item item) {
		return Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, registryName), item);
	}
}
