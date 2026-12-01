package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class BrachiosaurusNeckSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public BrachiosaurusNeckSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.00F, -37.00F, -2.00F, 4.00F, 39.00F, 4.00F, new CubeDeformation(0.00F))
            .texOffs(17, 0).addBox(0.00F, -35.00F, 2.00F, 0.00F, 35.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.36F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(26, 0).addBox(-3.50F, -5.00F, -8.00F, 7.00F, 6.00F, 9.00F, new CubeDeformation(0.00F))
            .texOffs(59, 0).addBox(-2.00F, -10.00F, -10.00F, 4.00F, 5.50F, 7.00F, new CubeDeformation(0.00F))
            .texOffs(82, 0).addBox(-3.00F, -3.50F, -14.50F, 6.00F, 4.00F, 7.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -33.5F, -8.5F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 44).addBox(-2.50F, 0.00F, -13.00F, 5.00F, 2.50F, 11.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
