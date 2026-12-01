package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MammothHeadModel extends ChimeraHeadModel {
    private final ModelPart trunkUpper, trunkLower;

    public MammothHeadModel(ModelPart root) {
        super(root, "head", 0.85F, "jaw");
        this.trunkUpper = this.head.getChild("trunk_upper");
        this.trunkLower = this.trunkUpper.getChild("trunk_lower");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float gore = Mth.sin(progress * Mth.PI);

        // Gentle idle/walk trunk swing
        float sway = Mth.sin(ageInTicks * 0.11F) * 0.08F + Mth.cos(limbSwing * 0.65F) * 0.12F * Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        this.trunkUpper.xRot += sway - 0.72F * gore;
        this.trunkLower.xRot += sway * 1.4F - 0.65F * gore;
        this.trunkUpper.zRot += Mth.sin(ageInTicks * 0.07F) * 0.06F;

        // Tusk Gore: dip down then scoop violently upward!
        this.head.xRot += (progress < 0.35F ? 0.35F * (progress / 0.35F) : -0.52F * gore);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-9.00F, -9.00F, 0.00F, 18.00F, 18.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(68, 0).addBox(-9.50F, -12.00F, -14.00F, 19.00F, 16.00F, 15.00F, new CubeDeformation(0.00F))
            .texOffs(137, 0).addBox(-7.50F, -17.50F, -11.50F, 15.00F, 6.00F, 11.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -1.0F, 0.0F));
        PartDefinition L_ear = head.addOrReplaceChild("L_ear", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-5.00F, -4.00F, -1.00F, 5.00F, 8.00F, 2.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-9.5F, -6.0F, -5.0F, 0.0F, 0.35F, 0.0F));
        PartDefinition R_ear = head.addOrReplaceChild("R_ear", CubeListBuilder.create()
            .texOffs(53, 0).mirror().addBox(0.00F, -4.00F, -1.00F, 5.00F, 8.00F, 2.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(9.5F, -6.0F, -5.0F, 0.0F, -0.35F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(190, 0).addBox(-5.50F, 0.00F, -10.00F, 11.00F, 4.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 3.0F, -2.0F));
        PartDefinition trunk_upper = head.addOrReplaceChild("trunk_upper", CubeListBuilder.create()
            .texOffs(0, 32).addBox(-3.50F, -2.00F, -3.50F, 7.00F, 15.00F, 7.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -2.0F, -14.0F, -0.18F, 0.0F, 0.0F));
        PartDefinition trunk_lower = trunk_upper.addOrReplaceChild("trunk_lower", CubeListBuilder.create()
            .texOffs(29, 32).addBox(-2.50F, 0.00F, -2.50F, 5.00F, 14.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 12.5F, 0.0F, 0.28F, 0.0F, 0.0F));
        PartDefinition L_tusk = head.addOrReplaceChild("L_tusk", CubeListBuilder.create()
            .texOffs(50, 32).addBox(-2.00F, -2.00F, -14.00F, 4.00F, 4.00F, 15.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-6.5F, 1.5F, -12.0F, -0.35F, 0.22F, 0.0F));
        PartDefinition L_tusk_mid = L_tusk.addOrReplaceChild("L_tusk_mid", CubeListBuilder.create()
            .texOffs(89, 32).addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.85F, -0.25F, 0.0F));
        PartDefinition L_tusk_tip = L_tusk_mid.addOrReplaceChild("L_tusk_tip", CubeListBuilder.create()
            .texOffs(124, 32).addBox(-1.00F, -1.00F, -10.00F, 2.00F, 2.00F, 11.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.72F, -0.30F, 0.0F));
        PartDefinition R_tusk = head.addOrReplaceChild("R_tusk", CubeListBuilder.create()
            .texOffs(50, 32).mirror().addBox(-2.00F, -2.00F, -14.00F, 4.00F, 4.00F, 15.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(6.5F, 1.5F, -12.0F, -0.35F, -0.22F, 0.0F));
        PartDefinition R_tusk_mid = R_tusk.addOrReplaceChild("R_tusk_mid", CubeListBuilder.create()
            .texOffs(89, 32).mirror().addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.85F, 0.25F, 0.0F));
        PartDefinition R_tusk_tip = R_tusk_mid.addOrReplaceChild("R_tusk_tip", CubeListBuilder.create()
            .texOffs(124, 32).mirror().addBox(-1.00F, -1.00F, -10.00F, 2.00F, 2.00F, 11.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.72F, 0.30F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
