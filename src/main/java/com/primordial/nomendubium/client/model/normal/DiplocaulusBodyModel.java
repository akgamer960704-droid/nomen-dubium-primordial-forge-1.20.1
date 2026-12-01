package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class DiplocaulusBodyModel extends ChimeraBodyModel {
    private final ModelPart torsoPart, lFront, rFront, lBack, rBack;

    public DiplocaulusBodyModel(ModelPart root) {
        super(root, Gait.SHELLED,
            leg("R_front_leg", 0.0F, 0.6F),
            leg("L_back_leg", 0.0F, -3.5F),
            leg("L_front_leg", (float) Math.PI, 0.6F),
            leg("R_back_leg", (float) Math.PI, -3.5F)
        );
        ModelPart body = root.getChild("body");
        this.torsoPart = body.getChild("torso");
        this.lFront = body.getChild("L_front_leg");
        this.rFront = body.getChild("R_front_leg");
        this.lBack = body.getChild("L_back_leg");
        this.rBack = body.getChild("R_back_leg");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swim = ((PrimordialChimera) entity).ndPrimordial$getSwimAnimation(ageInTicks - entity.tickCount);
        if (swim > 0.01F) {
            float p = ageInTicks * 0.30F + limbSwing * 0.65F;
            this.torsoPart.yRot += Mth.sin(p) * 0.16F * swim;
            // Tuck salamander legs streamlined backward while gliding underwater
            this.lFront.yRot += 0.65F * swim;
            this.rFront.yRot -= 0.65F * swim;
            this.lBack.yRot += 0.55F * swim;
            this.rBack.yRot -= 0.55F * swim;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-13.00F, -12.00F, -20.00F, 26.00F, 12.00F, 40.00F, new CubeDeformation(0.00F))
            .texOffs(133, 0).addBox(-10.00F, -14.00F, -15.00F, 20.00F, 3.00F, 30.00F, new CubeDeformation(0.00F))
            .texOffs(0, 53).addBox(0.00F, -21.00F, -16.00F, 0.00F, 8.00F, 34.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -8.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(69, 53).addBox(-10.00F, -2.00F, -3.50F, 11.00F, 5.00F, 7.00F, new CubeDeformation(0.00F))
            .texOffs(106, 53).addBox(-14.00F, 2.00F, -5.00F, 8.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-12.0F, -10.0F, -12.0F, 0.0F, 0.22F, -0.55F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(69, 53).mirror().addBox(-1.00F, -2.00F, -3.50F, 11.00F, 5.00F, 7.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(106, 53).mirror().addBox(6.00F, 2.00F, -5.00F, 8.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(12.0F, -10.0F, -12.0F, 0.0F, -0.22F, 0.55F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(69, 53).addBox(-10.00F, -2.00F, -3.50F, 11.00F, 5.00F, 7.00F, new CubeDeformation(0.00F))
            .texOffs(106, 53).addBox(-14.00F, 2.00F, -5.00F, 8.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-12.0F, -10.0F, 12.0F, 0.0F, -0.28F, -0.55F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(69, 53).mirror().addBox(-1.00F, -2.00F, -3.50F, 11.00F, 5.00F, 7.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(106, 53).mirror().addBox(6.00F, 2.00F, -5.00F, 8.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(12.0F, -10.0F, 12.0F, 0.0F, 0.28F, 0.55F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, -20.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, 20.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -22.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
