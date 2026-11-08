package net.coutman.welcomekitajima.entity.models;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

public class VexSpiritModel<T extends net.minecraft.entity.passive.AllayEntity> extends net.minecraft.client.render.entity.model.SinglePartEntityModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightWing;
    private final ModelPart leftWing;
    private final ModelPart head;

    public VexSpiritModel(ModelPart $$0) {
        super(RenderLayer::getEntityTranslucent);
        this.root = $$0.getChild("root");
        this.body = this.root.getChild("body");
        this.rightArm = this.body.getChild("right_arm");
        this.leftArm = this.body.getChild("left_arm");
        this.rightWing = this.body.getChild("right_wing");
        this.leftWing = this.body.getChild("left_wing");
        this.head = this.root.getChild("head");
    }

    public static TexturedModelData createBodyLayer() {
        ModelData $$0 = new ModelData();
        ModelPartData $$1 = $$0.getRoot();
        ModelPartData $$2 = $$1.addChild("root", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -2.5F, 0.0F));
        $$2.addChild(
                "head",
                ModelPartBuilder.create().uv(0, 0).cuboid(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 20.0F, 0.0F)
        );
        ModelPartData $$3 = $$2.addChild(
                "body",
                ModelPartBuilder.create()
                        .uv(0, 10)
                        .cuboid(-1.5F, 0.0F, -1.0F, 3.0F, 4.0F, 2.0F, new Dilation(0.0F))
                        .uv(0, 16)
                        .cuboid(-1.5F, 1.0F, -1.0F, 3.0F, 5.0F, 2.0F, new Dilation(-0.2F)),
                ModelTransform.pivot(0.0F, 20.0F, 0.0F)
        );
        $$3.addChild(
                "right_arm",
                ModelPartBuilder.create().uv(23, 0).cuboid(-1.25F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(-0.1F)),
                ModelTransform.pivot(-1.75F, 0.25F, 0.0F)
        );
        $$3.addChild(
                "left_arm",
                ModelPartBuilder.create().uv(23, 6).cuboid(-0.75F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(-0.1F)),
                ModelTransform.pivot(1.75F, 0.25F, 0.0F)
        );
        $$3.addChild(
                "left_wing",
                ModelPartBuilder.create().uv(16, 14).mirrored().cuboid(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 8.0F, new Dilation(0.0F)).mirrored(false),
                ModelTransform.pivot(0.5F, 1.0F, 1.0F)
        );
        $$3.addChild(
                "right_wing",
                ModelPartBuilder.create().uv(16, 14).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 8.0F, new Dilation(0.0F)),
                ModelTransform.pivot(-0.5F, 1.0F, 1.0F)
        );
        return TexturedModelData.of($$0, 32, 32);
    }

    public void setAngles(AllayEntity $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        this.getPart().traverse().forEach(ModelPart::resetTransform);
        this.head.yaw = $$4 * (float) (Math.PI / 180.0);
        this.head.pitch = $$5 * (float) (Math.PI / 180.0);
        float $$6 = MathHelper.cos($$3 * 5.5F * (float) (Math.PI / 180.0)) * 0.1F;
        this.rightArm.roll = (float) (Math.PI / 5) + $$6;
        this.leftArm.roll = -((float) (Math.PI / 5) + $$6);
        /*
        if ($$0.isCharging()) {
            this.body.xRot = 0.0F;
            this.setArmsCharging($$0.getMainHandItem(), $$0.getOffhandItem(), $$6);
        } else {
            this.body.xRot = (float) (Math.PI / 20);
        }
         */

        this.leftWing.yaw = 1.0995574F + MathHelper.cos($$3 * 45.836624F * (float) (Math.PI / 180.0)) * (float) (Math.PI / 180.0) * 16.2F;
        this.rightWing.yaw = -this.leftWing.yaw;
        this.leftWing.pitch = 0.47123888F;
        this.leftWing.roll = -0.47123888F;
        this.rightWing.pitch = 0.47123888F;
        this.rightWing.roll = 0.47123888F;
    }

    private void setArmsCharging(ItemStack $$0, ItemStack $$1, float $$2) {
        if ($$0.isEmpty() && $$1.isEmpty()) {
            this.rightArm.pitch = -1.2217305F;
            this.rightArm.yaw = (float) (Math.PI / 12);
            this.rightArm.roll = -0.47123888F - $$2;
            this.leftArm.pitch = -1.2217305F;
            this.leftArm.yaw = (float) (-Math.PI / 12);
            this.leftArm.roll = 0.47123888F + $$2;
        } else {
            if (!$$0.isEmpty()) {
                this.rightArm.pitch = (float) (Math.PI * 7.0 / 6.0);
                this.rightArm.yaw = (float) (Math.PI / 12);
                this.rightArm.roll = -0.47123888F - $$2;
            }

            if (!$$1.isEmpty()) {
                this.leftArm.pitch = (float) (Math.PI * 7.0 / 6.0);
                this.leftArm.yaw = (float) (-Math.PI / 12);
                this.leftArm.roll = 0.47123888F + $$2;
            }
        }
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    public void translateToHand(Arm $$0, MatrixStack $$1) {
        boolean $$2 = $$0 == Arm.RIGHT;
        ModelPart $$3 = $$2 ? this.rightArm : this.leftArm;
        this.root.rotate($$1);
        this.body.rotate($$1);
        $$3.rotate($$1);
        $$1.scale(0.55F, 0.55F, 0.55F);
        this.offsetStackPosition($$1, $$2);
    }

    private void offsetStackPosition(MatrixStack $$0, boolean $$1) {
        if ($$1) {
            $$0.translate(0.046875, -0.15625, 0.078125);
        } else {
            $$0.translate(-0.046875, -0.15625, 0.078125);
        }
    }
}
