package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class SabertoothSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public SabertoothSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(47, 0).addBox(-7.00F, -6.50F, -11.00F, 14.00F, 10.00F, 12.00F, new CubeDeformation(0.00F))
            .texOffs(0, 23).addBox(-4.50F, -3.50F, -18.00F, 9.00F, 6.50F, 7.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -1.0F, 0.0F));
        PartDefinition L_fang = head.addOrReplaceChild("L_fang", CubeListBuilder.create()
            .texOffs(27, 0).addBox(-1.00F, 0.00F, -1.50F, 2.00F, 7.50F, 3.00F, new CubeDeformation(0.00F))
            .texOffs(38, 0).addBox(-0.75F, 6.50F, -1.00F, 1.50F, 4.50F, 2.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-4.0F, 2.5F, -15.5F, 0.14F, 0.0F, 0.05F));
        PartDefinition R_fang = head.addOrReplaceChild("R_fang", CubeListBuilder.create()
            .texOffs(27, 0).mirror().addBox(-1.00F, 0.00F, -1.50F, 2.00F, 7.50F, 3.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(38, 0).mirror().addBox(-0.75F, 6.50F, -1.00F, 1.50F, 4.50F, 2.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(4.0F, 2.5F, -15.5F, 0.14F, 0.0F, -0.05F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(35, 23).addBox(-3.80F, 0.00F, -15.50F, 7.60F, 3.50F, 13.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 2.5F, -1.5F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
