package net.coutman.welcomekitajima.entity.renderers;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.entity.CatalystProjectile;

import net.coutman.welcomekitajima.entity.models.CatalystProjectileModel;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import java.util.HashMap;
import java.util.Map;

public class CatalystProjectileRenderer extends EntityRenderer<CatalystProjectile> {
    private final CatalystProjectileModel model;

    private static final Identifier BALLS = new Identifier(WelcomeKitajima.MODID, "textures/entity/catalyst_beam.png");

    private static final Map<String, Identifier> ELEMENT_TEXTURES = new HashMap<>();

    static {
        ELEMENT_TEXTURES.put("pyro", new Identifier("welcomekitajima", "textures/entity/catalyst_beam_pyro.png"));
        ELEMENT_TEXTURES.put("hydro", new Identifier("welcomekitajima", "textures/entity/catalyst_beam_hydro.png"));
        ELEMENT_TEXTURES.put("anemo", new Identifier("welcomekitajima", "textures/entity/catalyst_beam_anemo.png"));
        ELEMENT_TEXTURES.put("electro", new Identifier("welcomekitajima", "textures/entity/catalyst_beam_electro.png"));
        ELEMENT_TEXTURES.put("dendro", new Identifier("welcomekitajima", "textures/entity/catalyst_beam_dendro.png"));
        ELEMENT_TEXTURES.put("cryo", new Identifier("welcomekitajima", "textures/entity/catalyst_beam_cryo.png"));
        ELEMENT_TEXTURES.put("geo", new Identifier("welcomekitajima", "textures/entity/catalyst_beam_geo.png"));
    }

    public CatalystProjectileRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new CatalystProjectileModel(context.getPart(CatalystProjectileModel.LAYER_LOCATION));
    }

    @Override
    public void render(CatalystProjectile entity, float entityYaw, float partialTicks, MatrixStack poseStack, VertexConsumerProvider buffer, int packedLight) {
        poseStack.push();

        poseStack.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Y.rotationDegrees(entity.getYaw() + 180.0f));
        poseStack.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_X.rotationDegrees(entity.getPitch()));

        VertexConsumer vertexConsumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(this.getTexture(entity)));

        this.model.render(
                poseStack,
                vertexConsumer,
                packedLight,
                OverlayTexture.DEFAULT_UV,
                1.0F, 1.0F, 1.0F, 1.0F
        );

        poseStack.pop();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public Identifier getTexture(CatalystProjectile entity) {
        String element = entity.getInfusedElementId();
        return ELEMENT_TEXTURES.getOrDefault(element, BALLS);
    }
}
