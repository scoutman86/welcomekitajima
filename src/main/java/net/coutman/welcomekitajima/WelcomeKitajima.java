package net.coutman.welcomekitajima;

import net.coutman.welcomekitajima.init.*;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.fabricmc.api.ModInitializer;

import static net.coutman.welcomekitajima.enchantment.FanfareEnchantment.FANFARE;

public class WelcomeKitajima implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger();
	public static final String MODID = "welcomekitajima";
	public static final Boolean IncludeExperimentalElementalFeatures = true;

	@Override
	public void onInitialize() {
		LOGGER.info("Welcome to Kitajima is initializing...");
		CreativeTabRegistry.load();
		WoodRegistry.registerWoodTypes();
		BlockRegistry.load();
		BlockEntityRegistry.load();
		ItemRegistry.load();
		EntityRegistry.load();
		PaintingRegistry.load();
		SoundRegistry.load();
		BannerPatternRegistry.load();
		BiomeRegistry.loadEndBiomes();
		Registry.register(Registries.ENCHANTMENT, new Identifier(WelcomeKitajima.MODID, "fanfare"), FANFARE);
		ServerLifecycleEvents.SERVER_STARTING.register(BiomeRegistry::load);
		LOGGER.info("Welcome to Kitajima!");
	}
}
