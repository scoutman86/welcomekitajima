package net.coutman.welcomekitajima;

import net.coutman.welcomekitajima.entity.models.CatalystProjectileModel;
import net.coutman.welcomekitajima.init.BlockEntityRegistry;
import net.coutman.welcomekitajima.init.EntityRegistry;
import net.coutman.welcomekitajima.init.WoodRegistry;
import net.coutman.welcomekitajima.item.BowWeapon;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

import net.coutman.welcomekitajima.init.BlockRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.client.color.world.FoliageColors;
import net.minecraft.client.render.block.entity.SignBlockEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;

@Environment(EnvType.CLIENT)
public class ClientInit implements ClientModInitializer {
	@Override
	@SuppressWarnings("deprecation")
	public void onInitializeClient() {
		BlockRegistry.clientLoad();

		BlockEntityRegistry.clientLoadRenderers();

		EntityModelLayerRegistry.registerModelLayer(
				CatalystProjectileModel.LAYER_LOCATION,
				CatalystProjectileModel::createBodyLayer
		);
		EntityRegistry.clientLoadRenderer();
		ColorProviderRegistry.BLOCK.register(
				(state, world, pos, tintIndex) -> {
					if (world != null && pos != null) {
						return BiomeColors.getFoliageColor(world, pos);
					}
					return FoliageColors.getDefaultColor();
				},
				BlockRegistry.FUYUKI_LEAVES,
				BlockRegistry.ASHWOOD_LEAVES,
				BlockRegistry.HINOKI_LEAVES
		);

		ColorProviderRegistry.ITEM.register(
				(stack, tintIndex) -> FoliageColors.getDefaultColor(),
				BlockRegistry.FUYUKI_LEAVES,
				BlockRegistry.ASHWOOD_LEAVES,
				BlockRegistry.HINOKI_LEAVES
		);

		BowWeapon.registerBowPredicates();
	}
}
