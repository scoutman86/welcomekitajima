package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.block.LabyrinthStoneBlockFamily;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class SoundRegistry {
	public static final SoundEvent CATALYST_SHOOT = SoundEvent.of(new Identifier(WelcomeKitajima.MODID, "item.catalyst.shoot"));
	public static final SoundEvent LABYRINTH_GUITAR = SoundEvent.of(new Identifier(WelcomeKitajima.MODID, "block.note_block.labyrinth_guitar"));
	public static final SoundEvent SHOTGUN_SHOOT = SoundEvent.of(new Identifier(WelcomeKitajima.MODID, "item.shotgun.shoot"));
	public static final SoundEvent RIFLE_SHOOT = SoundEvent.of(new Identifier(WelcomeKitajima.MODID, "item.rifle.shoot"));

	public static void load() {
		Registry.register(
				Registries.SOUND_EVENT,
				new Identifier(WelcomeKitajima.MODID, "item.catalyst.shoot"),
				CATALYST_SHOOT
		);
		Registry.register(
				Registries.SOUND_EVENT,
				new Identifier(WelcomeKitajima.MODID, "block.note_block.labyrinth_guitar"),
				LABYRINTH_GUITAR
		);
		Registry.register(
				Registries.SOUND_EVENT,
				new Identifier(WelcomeKitajima.MODID, "item.shotgun.shoot"),
				SHOTGUN_SHOOT
		);
		Registry.register(
				Registries.SOUND_EVENT,
				new Identifier(WelcomeKitajima.MODID, "item.rifle.shoot"),
				RIFLE_SHOOT
		);
	}
}
