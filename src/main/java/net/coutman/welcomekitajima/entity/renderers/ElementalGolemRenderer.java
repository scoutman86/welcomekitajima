package net.coutman.welcomekitajima.entity.renderers;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.ElementalGolem;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.IronGolemEntityModel;
import net.minecraft.util.Identifier;

public class ElementalGolemRenderer extends MobEntityRenderer<ElementalGolem, IronGolemEntityModel<ElementalGolem>> {
    public ElementalGolemRenderer(EntityRendererFactory.Context context) {
        super(context, new IronGolemEntityModel<>(context.getPart(EntityModelLayers.IRON_GOLEM)), 0.5f);
    }

    @Override
    public Identifier getTexture(ElementalGolem entity) {
        String elementName = entity.getElement().name().toLowerCase();
        return new Identifier(WelcomeKitajima.MODID, "textures/entity/golem/" + elementName + ".png");
    }
}