
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class PaintingRegistry {
	public static void load() {
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "bob_omb_battlefield"), new PaintingVariant(64, 64));
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "whomps_fortress"), new PaintingVariant(64, 64));
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "tall_tall_mountain"), new PaintingVariant(64, 64));
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "watashi_wa_ame"), new PaintingVariant(64, 48));
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "emu_is_meaning_smile"), new PaintingVariant(128, 128));
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "mario_luigi"), new PaintingVariant(32, 32));
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "cd_sonic"), new PaintingVariant(64, 48));
		Registry.register(Registries.PAINTING_VARIANT, new Identifier(WelcomeKitajima.MODID, "it_will_be"), new PaintingVariant(64, 32));
	}
}
