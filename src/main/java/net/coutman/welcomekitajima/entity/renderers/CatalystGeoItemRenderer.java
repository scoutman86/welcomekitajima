package net.coutman.welcomekitajima.entity.renderers;

import net.coutman.welcomekitajima.entity.models.CatalystModel;
import net.coutman.welcomekitajima.item.CatalystWeapon;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CatalystGeoItemRenderer extends GeoItemRenderer<CatalystWeapon> {
    public CatalystGeoItemRenderer() {
        super(new CatalystModel());
    }
}
