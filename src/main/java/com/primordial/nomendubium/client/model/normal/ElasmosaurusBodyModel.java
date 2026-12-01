package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class ElasmosaurusBodyModel extends ChimeraBodyModel {
    private final ModelPart lFront, rFront, lBack, rBack;

    public ElasmosaurusBodyModel(ModelPart root) {
        super(root, Gait.SHELLED);
        ModelPart body = root.getChild("body");
        this.lFront = body.getChild("L_front_flipper");
        this.rFront = body.getChild("R_front_flipper");
        this.lBack = body.getChild("L_back_flipper");
        this.rBack = body.getChild("R_back_flipper");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swim = ((PrimordialChimera) entity).ndPrimordial$getSwimAnimation(ageInTicks - entity.tickCount);
        float phase = ageInTicks * (0.16F + 0.16F * swim) + limbSwing * 0.55F;
        float amp = 0.16F + 0.44F * Mth.clamp(limbSwingAmount + swim * 0.55F, 0.0F, 1.0F);

        // Authentic plesiosaur underwater "four-wing flying" alternating figure-8 stroke!
        this.lFront.zRot += Mth.sin(phase) * amp;
        this.lFront.yRot += Mth.cos(phase) * amp * 0.45F;
        this.rFront.zRot -= Mth.sin(phase) * amp;
        this.rFront.yRot -= Mth.cos(phase) * amp * 0.45F;

        this.lBack.zRot += Mth.sin(phase - 1.55F) * amp * 0.90F;
        this.lBack.yRot += Mth.cos(phase - 1.55F) * amp * 0.40F;
        this.rBack.zRot -= Mth.sin(phase - 1.55F) * amp * 0.90F;
        this.rBack.yRot -= Mth.cos(phase - 1.55F) * amp * 0.40F;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-12.00F, -14.00F, -18.00F, 24.00F, 14.00F, 36.00F, new CubeDeformation(0.00F))
            .texOffs(121, 0).addBox(-9.50F, -16.00F, -14.00F, 19.00F, 3.00F, 28.00F, new CubeDeformation(0.00F))
            .texOffs(0, 51).addBox(-9.50F, -1.00F, -13.00F, 19.00F, 3.00F, 26.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -9.0F, 0.0F));
        PartDefinition L_front_flipper = body.addOrReplaceChild("L_front_flipper", CubeListBuilder.create()
            .texOffs(91, 51).addBox(-20.00F, -1.50F, -5.00F, 20.00F, 3.00F, 10.00F, new CubeDeformation(0.00F))
            .texOffs(152, 51).addBox(-31.00F, -1.00F, -3.50F, 12.00F, 2.00F, 7.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-11.0F, -12.0F, -10.0F, 0.0F, 0.22F, -0.26F));
        PartDefinition R_front_flipper = body.addOrReplaceChild("R_front_flipper", CubeListBuilder.create()
            .texOffs(91, 51).mirror().addBox(0.00F, -1.50F, -5.00F, 20.00F, 3.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(152, 51).mirror().addBox(19.00F, -1.00F, -3.50F, 12.00F, 2.00F, 7.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(11.0F, -12.0F, -10.0F, 0.0F, -0.22F, 0.26F));
        PartDefinition L_back_flipper = body.addOrReplaceChild("L_back_flipper", CubeListBuilder.create()
            .texOffs(91, 51).addBox(-18.00F, -1.50F, -4.50F, 18.00F, 3.00F, 9.00F, new CubeDeformation(0.00F))
            .texOffs(152, 51).addBox(-28.00F, -1.00F, -3.00F, 11.00F, 2.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-10.5F, -12.0F, 11.0F, 0.0F, 0.30F, -0.26F));
        PartDefinition R_back_flipper = body.addOrReplaceChild("R_back_flipper", CubeListBuilder.create()
            .texOffs(91, 51).mirror().addBox(0.00F, -1.50F, -4.50F, 18.00F, 3.00F, 9.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(152, 51).mirror().addBox(17.00F, -1.00F, -3.00F, 11.00F, 2.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(10.5F, -12.0F, 11.0F, 0.0F, -0.30F, 0.26F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, -18.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, 18.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -25.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
