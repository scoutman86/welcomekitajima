package net.coutman.welcomekitajima.entity.models;

import net.coutman.welcomekitajima.item.CatalystWeapon;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class CatalystModel extends GeoModel<CatalystWeapon> {
    @Override
    public Identifier getModelResource(CatalystWeapon catalystWeapon) {
        return catalystWeapon.geometry;
    }

    @Override
    public Identifier getAnimationResource(CatalystWeapon catalystWeapon) {
        return catalystWeapon.animations;
    }

    @Override
    public Identifier getTextureResource(CatalystWeapon catalystWeapon) {
        return catalystWeapon.geoItemTex;
    }
}
