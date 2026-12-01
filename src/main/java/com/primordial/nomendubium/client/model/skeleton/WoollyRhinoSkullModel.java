package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class WoollyRhinoSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public WoollyRhinoSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.00F, -3.00F, 0.00F, 6.00F, 6.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-7.50F, -8.00F, -13.00F, 15.00F, 12.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(88, 0).addBox(-6.00F, -5.00F, -23.50F, 12.00F, 8.50F, 11.50F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.14F, 0.0F, 0.0F));
        PartDefinition front_horn = head.addOrReplaceChild("front_horn", CubeListBuilder.create()
            .texOffs(137, 0).addBox(-2.00F, -13.00F, -3.00F, 4.00F, 14.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -4.5F, -21.5F, 0.36F, 0.0F, 0.0F));
        PartDefinition front_horn_tip = front_horn.addOrReplaceChild("front_horn_tip", CubeListBuilder.create()
            .texOffs(158, 0).addBox(-1.25F, -10.50F, -2.00F, 2.50F, 11.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -12.0F, 0.0F, -0.32F, 0.0F, 0.0F));
        PartDefinition rear_horn = head.addOrReplaceChild("rear_horn", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1.50F, -7.50F, -2.00F, 3.00F, 8.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -6.0F, -13.0F, 0.16F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(188, 0).addBox(-5.00F, 0.00F, -21.00F, 10.00F, 4.00F, 18.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 3.0F, -1.5F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
