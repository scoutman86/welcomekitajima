package net.coutman.welcomekitajima.entity.renderers;

import net.coutman.welcomekitajima.block.entity.Cryoculus;
import net.coutman.welcomekitajima.entity.models.CryoculusModel;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class CryoculusRenderer extends GeoBlockRenderer<Cryoculus> {
    public CryoculusRenderer(BlockEntityRendererFactory.Context context) {
        super(new CryoculusModel());
    }
}
