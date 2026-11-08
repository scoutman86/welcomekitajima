
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;

public class BiomeRegistry {
	public static RegistryKey<Biome> EMPTY_SEKAI = RegistryKey.of(RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "empty_sekai"));
	// Kitajima Prefecture
	public static RegistryKey<Biome> KITAJIMA_PREFECTURE = RegistryKey.of(
			RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "kitajima_prefecture")
	);
	public static RegistryKey<Biome> KAZAGURUMA_ARCHIPELAGO = RegistryKey.of(
			RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "kazaguruma_archipelago")
	);
	public static RegistryKey<Biome> CHEMICAL_PLANT = RegistryKey.of(
			RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "chemical_plant")
	);
	public static RegistryKey<Biome> YUKIMIYA = RegistryKey.of(
			RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "yukimiya")
	);
	// Miyashita Prefecture
	public static RegistryKey<Biome> MIYASHITA_PREFECTURE = RegistryKey.of(
			RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "miyashita_prefecture")
	);
	public static RegistryKey<Biome> STARDUST_VALLEY = RegistryKey.of(
			RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "stardust_valley")
	);
	// Hanasato Prefecture
	public static RegistryKey<Biome> HANASATO_PREFECTURE = RegistryKey.of(
			RegistryKeys.BIOME, new Identifier(WelcomeKitajima.MODID, "hanasato_prefecture")
	);

	public static void loadEndBiomes() {
	}

	public static void load(MinecraftServer server) {
		Registry<DimensionType> dimensionTypeRegistry = server.getRegistryManager().get(RegistryKeys.DIMENSION_TYPE);
		Registry<DimensionOptions> levelStemTypeRegistry = server.getRegistryManager().get(RegistryKeys.DIMENSION);
		Registry<Biome> biomeRegistry = server.getRegistryManager().get(RegistryKeys.BIOME);
		for (DimensionOptions levelStem : levelStemTypeRegistry.stream().toList()) {
			DimensionType dimensionType = levelStem.dimensionTypeEntry().value();

		}
	}
}
