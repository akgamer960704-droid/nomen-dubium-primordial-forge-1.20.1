package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class TapejaraSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public TapejaraSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 5.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.50F, -16.00F, -1.50F, 3.00F, 18.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.24F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(13, 0).addBox(-3.00F, -5.00F, -8.50F, 6.00F, 6.00F, 9.50F, new CubeDeformation(0.00F))
            .texOffs(46, 0).addBox(0.00F, -25.00F, -19.00F, 0.00F, 21.00F, 30.00F, new CubeDeformation(0.00F))
            .texOffs(0, 52).addBox(-1.80F, -3.00F, -18.00F, 3.60F, 4.00F, 10.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -15.5F, -2.5F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(31, 52).addBox(-1.50F, 0.00F, -16.50F, 3.00F, 2.00F, 13.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 5.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
