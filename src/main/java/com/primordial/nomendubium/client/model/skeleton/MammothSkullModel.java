package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class MammothSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public MammothSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.00F, -3.00F, 0.00F, 6.00F, 6.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-8.50F, -11.00F, -13.00F, 17.00F, 14.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(92, 0).addBox(-6.50F, -16.50F, -10.50F, 13.00F, 6.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -1.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(139, 0).addBox(-5.00F, 0.00F, -9.50F, 10.00F, 3.50F, 9.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 3.0F, -2.0F));
        PartDefinition L_tusk = head.addOrReplaceChild("L_tusk", CubeListBuilder.create()
            .texOffs(180, 0).addBox(-2.00F, -2.00F, -14.00F, 4.00F, 4.00F, 15.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-6.5F, 1.5F, -12.0F, -0.35F, 0.22F, 0.0F));
        PartDefinition L_tusk_mid = L_tusk.addOrReplaceChild("L_tusk_mid", CubeListBuilder.create()
            .texOffs(219, 0).addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.85F, -0.25F, 0.0F));
        PartDefinition L_tusk_tip = L_tusk_mid.addOrReplaceChild("L_tusk_tip", CubeListBuilder.create()
            .texOffs(0, 29).addBox(-1.00F, -1.00F, -10.00F, 2.00F, 2.00F, 11.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.72F, -0.30F, 0.0F));
        PartDefinition R_tusk = head.addOrReplaceChild("R_tusk", CubeListBuilder.create()
            .texOffs(180, 0).mirror().addBox(-2.00F, -2.00F, -14.00F, 4.00F, 4.00F, 15.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(6.5F, 1.5F, -12.0F, -0.35F, -0.22F, 0.0F));
        PartDefinition R_tusk_mid = R_tusk.addOrReplaceChild("R_tusk_mid", CubeListBuilder.create()
            .texOffs(219, 0).mirror().addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.85F, 0.25F, 0.0F));
        PartDefinition R_tusk_tip = R_tusk_mid.addOrReplaceChild("R_tusk_tip", CubeListBuilder.create()
            .texOffs(0, 29).mirror().addBox(-1.00F, -1.00F, -10.00F, 2.00F, 2.00F, 11.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.72F, 0.30F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
