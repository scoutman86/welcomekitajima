package net.coutman.welcomekitajima.entity.renderers;

import com.google.common.collect.Maps;
import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.ACCGrunt;
import net.coutman.welcomekitajima.entity.ElementalVariance;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.Identifier;
import java.util.Map;

public class ACCGruntRenderer extends MobEntityRenderer<ACCGrunt, PlayerEntityModel<ACCGrunt>> {
    private static final Map<ElementalVariance, Identifier> LOCATION_BY_VARIANT = Maps.newEnumMap(ElementalVariance.class);

    static {
        LOCATION_BY_VARIANT.put(ElementalVariance.PYRO, new Identifier(WelcomeKitajima.MODID, "textures/entity/acc_grunt/pyro.png"));
        LOCATION_BY_VARIANT.put(ElementalVariance.HYDRO, new Identifier(WelcomeKitajima.MODID, "textures/entity/acc_grunt/hydro.png"));
        LOCATION_BY_VARIANT.put(ElementalVariance.ANEMO, new Identifier(WelcomeKitajima.MODID, "textures/entity/acc_grunt/anemo.png"));
        LOCATION_BY_VARIANT.put(ElementalVariance.ELECTRO, new Identifier(WelcomeKitajima.MODID, "textures/entity/acc_grunt/electro.png"));
        LOCATION_BY_VARIANT.put(ElementalVariance.DENDRO, new Identifier(WelcomeKitajima.MODID, "textures/entity/acc_grunt/dendro.png"));
        LOCATION_BY_VARIANT.put(ElementalVariance.CRYO, new Identifier(WelcomeKitajima.MODID, "textures/entity/acc_grunt/cryo.png"));
        LOCATION_BY_VARIANT.put(ElementalVariance.GEO, new Identifier(WelcomeKitajima.MODID, "textures/entity/acc_grunt/geo.png"));
    }

    public ACCGruntRenderer(EntityRendererFactory.Context context) {
        super(context, new PlayerEntityModel<>(context.getPart(EntityModelLayers.PLAYER_SLIM), true), 0.5f);

        this.addFeature(new HeldItemFeatureRenderer<>(this, context.getHeldItemRenderer()));
    }

    @Override
    public Identifier getTexture(ACCGrunt entity) {
        return LOCATION_BY_VARIANT.getOrDefault(entity.getVariant(), LOCATION_BY_VARIANT.get(ElementalVariance.ANEMO));
    }
}