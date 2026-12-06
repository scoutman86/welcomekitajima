package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.block.entity.*;
import net.coutman.welcomekitajima.entity.renderers.CryoculusRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BlockEntityRegistry {
    public static BlockEntityType<Cryoculus> CRYOCULUS = Registry.register(
            Registries.BLOCK_ENTITY_TYPE,
            Identifier.of(WelcomeKitajima.MODID, "cryoculus"),
            FabricBlockEntityTypeBuilder.create(Cryoculus::new, BlockRegistry.CRYOCULUS).build()
    );

    public static void load() {
    }

    @SuppressWarnings("deprecation")
    public static void clientLoadRenderers() {
        BlockEntityRendererRegistry.register(CRYOCULUS, CryoculusRenderer::new);
    }
}
