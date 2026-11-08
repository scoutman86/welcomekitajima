
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.item.*;
import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CreativeTabRegistry {
	public static RegistryKey<ItemGroup> TAB_SPECIALTIES = RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(WelcomeKitajima.MODID, "specialties"));
	public static RegistryKey<ItemGroup> TAB_BOSS_DROPS = RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(WelcomeKitajima.MODID, "boss_drops"));
	public static RegistryKey<ItemGroup> SMITHING_CRAFTING_ITEMS = RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(WelcomeKitajima.MODID, "crafting_materials"));
	public static RegistryKey<ItemGroup> GENERAL_KITAJIMA_TAB = RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(WelcomeKitajima.MODID, "general_kitajima_tab"));

	public static void load() {
		Registry.register(Registries.ITEM_GROUP, TAB_SPECIALTIES,
				FabricItemGroup.builder().displayName(Text.translatable("item_group.welcomekitajima.specialties")).icon(() -> new ItemStack(ItemRegistry.KNUCKLE_SANDWICH)).build());
		Registry.register(Registries.ITEM_GROUP, TAB_BOSS_DROPS,
				FabricItemGroup.builder().displayName(Text.translatable("item_group.welcomekitajima.boss_drops")).icon(() -> new ItemStack(ItemRegistry.PROJECTION_PYRO_DROP)).build());
		Registry.register(Registries.ITEM_GROUP, SMITHING_CRAFTING_ITEMS,
				FabricItemGroup.builder().displayName(Text.translatable("item_group.welcomekitajima.crafting_materials")).icon(() -> new ItemStack(TransformEssence.TRANSFORM_ESSENCE)).build());
		Registry.register(Registries.ITEM_GROUP, GENERAL_KITAJIMA_TAB,
				FabricItemGroup.builder().displayName(Text.translatable("item_group.welcomekitajima.general_kitajima_tab")).icon(() -> new ItemStack(Vision.DENDRO_VISION)).build());
	}
}
