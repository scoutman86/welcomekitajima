package net.coutman.welcomekitajima.entity.renderers;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.ElementalSpirit;
import net.coutman.welcomekitajima.entity.models.VexSpiritModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

public class ElementalSpiritRenderer extends MobEntityRenderer<ElementalSpirit, VexSpiritModel<ElementalSpirit>> {
    public ElementalSpiritRenderer(EntityRendererFactory.Context context) {
        super(context, new VexSpiritModel<>(context.getPart(EntityModelLayers.ALLAY)), 0.5f);
    }

    @Override
    public Identifier getTexture(ElementalSpirit entity) {
        String elementName = entity.getElement().name().toLowerCase();
        return new Identifier(WelcomeKitajima.MODID, "textures/entity/spirit/" + elementName + ".png");
    }
}