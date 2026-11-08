package net.coutman.welcomekitajima;

import net.coutman.welcomekitajima.block.ashwood.AshwoodSignBlock;
import net.coutman.welcomekitajima.block.fuyuki.FuyukiSignBlock;
import net.coutman.welcomekitajima.block.miyashita_sakura.MiyashitaSakuraSignBlock;
import net.coutman.welcomekitajima.entity.models.CatalystProjectileModel;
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
	public void onInitializeClient() {
		// I have no idea what I'm doing so hopefully this works and I don't explode
		WoodRegistry.registerWoodTypes();

		EntityModelLayerRegistry.registerModelLayer(
				EntityModelLayers.createSign(WoodRegistry.FUYUKI_WOOD_TYPE),
				SignBlockEntityRenderer::getTexturedModelData
		);
		EntityModelLayerRegistry.registerModelLayer(
				EntityModelLayers.createSign(WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE),
				SignBlockEntityRenderer::getTexturedModelData
		);
		EntityModelLayerRegistry.registerModelLayer(
				EntityModelLayers.createSign(WoodRegistry.ASHWOOD_WOOD_TYPE),
				SignBlockEntityRenderer::getTexturedModelData
		);

		BlockEntityRendererRegistry.register(FuyukiSignBlock.FUYUKI_SIGN_BLOCK_ENTITY, SignBlockEntityRenderer::new);
		BlockEntityRendererRegistry.register(MiyashitaSakuraSignBlock.MIYASHITA_SAKURA_SIGN_BLOCK_ENTITY, SignBlockEntityRenderer::new);
		BlockEntityRendererRegistry.register(AshwoodSignBlock.ASHWOOD_SIGN_BLOCK_ENTITY, SignBlockEntityRenderer::new);

		BlockRegistry.clientLoad();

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
				BlockRegistry.ASHWOOD_LEAVES
		);

		ColorProviderRegistry.ITEM.register(
				(stack, tintIndex) -> FoliageColors.getDefaultColor(),
				BlockRegistry.FUYUKI_LEAVES,
				BlockRegistry.ASHWOOD_LEAVES
		);

		BowWeapon.registerBowPredicates();
	}
}
