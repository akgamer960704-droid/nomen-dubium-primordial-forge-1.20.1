package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class DeinosuchusSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public DeinosuchusSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-8.50F, -6.00F, -13.00F, 17.00F, 6.50F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(92, 0).addBox(-6.00F, -4.50F, -32.00F, 12.00F, 5.00F, 20.00F, new CubeDeformation(0.00F))
            .texOffs(157, 0).addBox(-6.50F, -5.00F, -37.00F, 13.00F, 5.50F, 6.00F, new CubeDeformation(0.00F))
            .texOffs(0, 26).addBox(-5.80F, 0.50F, -35.00F, 11.60F, 3.00F, 26.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(77, 26).addBox(-8.00F, 0.00F, -13.00F, 16.00F, 4.50F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(136, 26).addBox(-5.50F, 0.50F, -35.00F, 11.00F, 4.00F, 23.00F, new CubeDeformation(0.00F))
            .texOffs(0, 56).addBox(-5.00F, -2.00F, -34.00F, 10.00F, 3.00F, 24.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.5F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
