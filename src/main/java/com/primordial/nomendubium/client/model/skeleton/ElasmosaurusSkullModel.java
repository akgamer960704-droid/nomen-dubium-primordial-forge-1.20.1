package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class ElasmosaurusSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public ElasmosaurusSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 2.0F));
        PartDefinition neck_base = entire_head.addOrReplaceChild("neck_base", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.00F, -2.00F, -28.00F, 4.00F, 4.00F, 30.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.34F, 0.0F, 0.0F));
        PartDefinition neck_upper = neck_base.addOrReplaceChild("neck_upper", CubeListBuilder.create()
            .texOffs(0, 35).addBox(-1.50F, -1.50F, -26.00F, 3.00F, 3.00F, 28.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -26.0F, 0.24F, 0.0F, 0.0F));
        PartDefinition head = neck_upper.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(63, 35).addBox(-3.00F, -3.00F, -14.00F, 6.00F, 4.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(0, 67).addBox(-2.80F, 0.50F, -13.50F, 5.60F, 2.50F, 12.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -25.0F, 0.14F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(37, 67).addBox(-2.50F, 0.00F, -13.50F, 5.00F, 2.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(74, 67).addBox(-2.40F, -2.00F, -13.00F, 4.80F, 2.50F, 11.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 2.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
