package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class TherizinosaurusBodyModel extends ChimeraBodyModel {
    private final ModelPart lArm, rArm, lForearm, rForearm;

    public TherizinosaurusBodyModel(ModelPart root) {
        super(root, Gait.AVIAN,
            leg("L_leg", "L_calf", "L_foot", 0.0F, 0.9F),
            leg("R_leg", "R_calf", "R_foot", (float) Math.PI, 0.9F)
        );
        ModelPart body = root.getChild("body");
        this.lArm = body.getChild("L_arm");
        this.rArm = body.getChild("R_arm");
        this.lForearm = this.lArm.getChild("L_forearm");
        this.rForearm = this.rArm.getChild("R_forearm");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float partial = ageInTicks - entity.tickCount;
        float slash = Mth.sin(Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(partial), 0.0F, 1.0F) * Mth.PI);
        float idle = Mth.sin(ageInTicks * 0.09F) * 0.06F;

        // Dramatic alternating Scythe Claw cross-slash on attack!
        this.lArm.xRot += idle - 0.95F * slash;
        this.rArm.xRot -= idle + 0.95F * slash;
        this.lForearm.yRot += 0.65F * slash;
        this.rForearm.yRot -= 0.65F * slash;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-10.50F, -22.00F, -14.00F, 21.00F, 22.00F, 28.00F, new CubeDeformation(0.00F))
            .texOffs(99, 0).addBox(-8.50F, -25.00F, -13.00F, 17.00F, 5.00F, 16.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -24.0F, 0.0F, -0.26F, 0.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(166, 0).addBox(-4.00F, -4.00F, -5.00F, 8.00F, 17.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(-9.5F, -28.0F, 5.0F));
        PartDefinition L_calf = L_leg.addOrReplaceChild("L_calf", CubeListBuilder.create()
            .texOffs(203, 0).addBox(-2.50F, -2.00F, -2.50F, 5.00F, 16.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 13.0F, 3.0F));
        PartDefinition L_foot = L_calf.addOrReplaceChild("L_foot", CubeListBuilder.create()
            .texOffs(0, 51).addBox(-4.50F, 0.00F, -7.00F, 9.00F, 2.50F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 13.5F, -1.5F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(166, 0).mirror().addBox(-4.00F, -4.00F, -5.00F, 8.00F, 17.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(9.5F, -28.0F, 5.0F));
        PartDefinition R_calf = R_leg.addOrReplaceChild("R_calf", CubeListBuilder.create()
            .texOffs(203, 0).mirror().addBox(-2.50F, -2.00F, -2.50F, 5.00F, 16.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 13.0F, 3.0F));
        PartDefinition R_foot = R_calf.addOrReplaceChild("R_foot", CubeListBuilder.create()
            .texOffs(0, 51).mirror().addBox(-4.50F, 0.00F, -7.00F, 9.00F, 2.50F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 13.5F, -1.5F));
        PartDefinition L_arm = body.addOrReplaceChild("L_arm", CubeListBuilder.create()
            .texOffs(39, 51).addBox(-2.50F, -2.00F, -2.50F, 5.00F, 14.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-11.0F, -40.0F, -10.0F, 0.25F, 0.0F, 0.14F));
        PartDefinition L_forearm = L_arm.addOrReplaceChild("L_forearm", CubeListBuilder.create()
            .texOffs(60, 51).addBox(-2.00F, -2.00F, -13.00F, 4.00F, 4.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(97, 51).addBox(0.00F, 1.50F, -13.00F, 0.00F, 6.00F, 13.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.18F, 0.12F, 0.0F));
        PartDefinition L_claws = L_forearm.addOrReplaceChild("L_claws", CubeListBuilder.create()
            .texOffs(124, 51).addBox(-2.10F, -1.00F, -12.00F, 1.50F, 2.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(155, 51).addBox(-2.00F, 0.50F, -20.00F, 1.00F, 1.50F, 9.00F, new CubeDeformation(0.00F))
            .texOffs(124, 51).addBox(-0.75F, -1.00F, -12.00F, 1.50F, 2.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(155, 51).addBox(-0.50F, 0.00F, -20.00F, 1.00F, 1.50F, 9.00F, new CubeDeformation(0.00F))
            .texOffs(124, 51).addBox(0.60F, -1.00F, -11.00F, 1.50F, 2.00F, 12.00F, new CubeDeformation(0.00F))
            .texOffs(155, 51).addBox(0.80F, 0.50F, -18.50F, 1.00F, 1.50F, 8.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.28F, 0.0F, 0.0F));
        PartDefinition R_arm = body.addOrReplaceChild("R_arm", CubeListBuilder.create()
            .texOffs(39, 51).mirror().addBox(-2.50F, -2.00F, -2.50F, 5.00F, 14.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(11.0F, -40.0F, -10.0F, 0.25F, 0.0F, -0.14F));
        PartDefinition R_forearm = R_arm.addOrReplaceChild("R_forearm", CubeListBuilder.create()
            .texOffs(60, 51).mirror().addBox(-2.00F, -2.00F, -13.00F, 4.00F, 4.00F, 14.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(97, 51).mirror().addBox(0.00F, 1.50F, -13.00F, 0.00F, 6.00F, 13.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.18F, -0.12F, 0.0F));
        PartDefinition R_claws = R_forearm.addOrReplaceChild("R_claws", CubeListBuilder.create()
            .texOffs(124, 51).mirror().addBox(-2.10F, -1.00F, -11.00F, 1.50F, 2.00F, 12.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(155, 51).mirror().addBox(-1.80F, 0.50F, -18.50F, 1.00F, 1.50F, 8.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(124, 51).mirror().addBox(-0.75F, -1.00F, -12.00F, 1.50F, 2.00F, 13.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(155, 51).mirror().addBox(-0.50F, 0.00F, -20.00F, 1.00F, 1.50F, 9.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(124, 51).mirror().addBox(0.60F, -1.00F, -12.00F, 1.50F, 2.00F, 13.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(155, 51).mirror().addBox(1.00F, 0.50F, -20.00F, 1.00F, 1.50F, 9.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.28F, 0.0F, 0.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -45.0F, -13.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -33.0F, 14.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -47.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
