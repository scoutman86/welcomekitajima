package net.coutman.welcomekitajima.block;

import net.coutman.welcomekitajima.init.TreeRegistry;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingBlock;
import net.minecraft.client.render.RenderLayer;

public class Saplings {
    public static Block FUYUKI_SAPLING = new SaplingBlock(
            new TreeRegistry.FuyukiGrower(),
            AbstractBlock.Settings.copy(Blocks.OAK_SAPLING)
    );

    public static Block MIYASHITA_SAKURA_SAPLING = new SaplingBlock(
            new TreeRegistry.MiyashitaSakuraGrower(),
            AbstractBlock.Settings.copy(Blocks.CHERRY_SAPLING)
    );

    public static Block ASHWOOD_SAPLING =  new SaplingBlock(
            new TreeRegistry.AshwoodTreeGrower(),
            AbstractBlock.Settings.copy(Blocks.DARK_OAK_SAPLING)
    );

    public static Block HINOKI_SAPLING =  new SaplingBlock(
            new TreeRegistry.HinokiTreeGrower(),
            AbstractBlock.Settings.copy(Blocks.OAK_SAPLING)
    );

    public static void clientInit() {
        BlockRenderLayerMap.INSTANCE.putBlock(FUYUKI_SAPLING, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(MIYASHITA_SAKURA_SAPLING, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ASHWOOD_SAPLING, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(HINOKI_SAPLING, RenderLayer.getCutoutMipped());
    }
}
