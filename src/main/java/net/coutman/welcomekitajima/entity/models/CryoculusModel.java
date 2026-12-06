package net.coutman.welcomekitajima.entity.models;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.block.entity.Cryoculus;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class CryoculusModel extends GeoModel<Cryoculus> {
    private final Identifier model = new Identifier(WelcomeKitajima.MODID, "geo/block/cryoculus.geo.json");
    private final Identifier animations = new Identifier(WelcomeKitajima.MODID, "animations/block/cryoculus.animation.json");
    private final Identifier texture = new Identifier(WelcomeKitajima.MODID, "textures/block/cryoculus.png");

    @Override
    public Identifier getModelResource(Cryoculus cryoculus) {
        return model;
    }

    @Override
    public Identifier getTextureResource(Cryoculus cryoculus) {
        return texture;
    }

    @Override
    public Identifier getAnimationResource(Cryoculus cryoculus) {
        return animations;
    }
}
