package com.primordial.nomendubium.client.model.normal;

import com.mojang.blaze3d.vertex.PoseStack;
import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import org.joml.Matrix4fc;

public final class BrachiosaurusNeckedBodyModel extends ChimeraBodyModel {
    private final ModelPart bodyPart;
    private final ModelPart neckPart;
    private final ModelPart neckTip;

    public BrachiosaurusNeckedBodyModel(ModelPart root) {
        super(root, Gait.HULKING,
            leg("R_front_leg", 0.0F, 0.25F),
            leg("L_back_leg", 0.0F, -6.5F),
            leg("L_front_leg", (float) Math.PI, 0.25F),
            leg("R_back_leg", (float) Math.PI, -6.5F)
        );
        this.bodyPart = root.getChild("body");
        this.neckPart = this.bodyPart.getChild("neck");
        this.neckTip = this.neckPart.getChild("neck_tip");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float partial = ageInTicks - entity.tickCount;
        float move = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        float slam = Mth.sin(Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(partial), 0.0F, 1.0F) * Mth.PI);

        // Majestic gentle neck sway while idling/walking + dramatic downward Canopy Slam!
        this.neckPart.xRot += Mth.sin(ageInTicks * 0.07F) * 0.035F + Mth.cos(limbSwing * 0.62F) * 0.06F * move + 0.55F * slam;
        this.neckPart.yRot += Mth.clamp(netHeadYaw, -40.0F, 40.0F) * Mth.DEG_TO_RAD * 0.35F;
    }

    @Override
    public void moveToHead(PoseStack poseStack) {
        // Keep any attached Chimera head locked cleanly onto the swaying top of the Brachiosaurus neck!
        final PoseStack connectionPose = new PoseStack();
        this.bodyPart.translateAndRotate(connectionPose);
        this.neckPart.translateAndRotate(connectionPose);
        this.neckTip.translateAndRotate(connectionPose);
        final Matrix4fc transform = connectionPose.last().pose();
        poseStack.translate(transform.m30(), transform.m31(), transform.m32());
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-14.00F, -22.00F, -24.00F, 28.00F, 26.00F, 48.00F, new CubeDeformation(0.00F))
            .texOffs(153, 0).addBox(-11.00F, -25.00F, -22.00F, 22.00F, 4.00F, 24.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -32.0F, 0.0F, -0.16F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 75).addBox(-6.50F, -24.00F, -6.50F, 13.00F, 28.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(53, 75).addBox(-5.00F, -48.00F, -5.00F, 10.00F, 26.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -46.0F, -20.0F, 0.36F, 0.0F, 0.0F));
        PartDefinition neck_tip = neck.addOrReplaceChild("neck_tip", CubeListBuilder.create(), PartPose.offset(0.0F, -46.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(94, 75).addBox(-5.00F, -4.00F, -5.00F, 10.00F, 42.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(-12.0F, -38.0F, -15.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(94, 75).mirror().addBox(-5.00F, -4.00F, -5.00F, 10.00F, 42.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(12.0F, -38.0F, -15.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(135, 75).addBox(-5.00F, -4.00F, -5.00F, 10.00F, 34.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(-12.0F, -30.0F, 15.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(135, 75).mirror().addBox(-5.00F, -4.00F, -5.00F, 10.00F, 34.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(12.0F, -30.0F, 15.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -89.05F, -36.20F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -36.0F, 24.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -57.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
