package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class TriceratopsSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public TriceratopsSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(27, 0).addBox(-7.50F, -7.00F, -13.00F, 15.00F, 11.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(86, 0).addBox(-5.00F, -4.00F, -22.00F, 10.00F, 7.50F, 9.50F, new CubeDeformation(0.00F))
            .texOffs(127, 0).addBox(-3.00F, -2.00F, -26.00F, 6.00F, 5.50F, 4.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition frill = head.addOrReplaceChild("frill", CubeListBuilder.create()
            .texOffs(150, 0).addBox(-14.50F, -17.00F, -1.50F, 29.00F, 20.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -4.0F, -2.0F, -0.38F, 0.0F, 0.0F));
        PartDefinition L_brow_horn = head.addOrReplaceChild("L_brow_horn", CubeListBuilder.create()
            .texOffs(215, 0).addBox(-1.50F, -1.50F, -12.00F, 3.00F, 3.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(0, 26).addBox(-1.00F, -1.00F, -21.00F, 2.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-5.5F, -6.5F, -8.0F, 0.16F, 0.10F, 0.0F));
        PartDefinition R_brow_horn = head.addOrReplaceChild("R_brow_horn", CubeListBuilder.create()
            .texOffs(215, 0).mirror().addBox(-1.50F, -1.50F, -12.00F, 3.00F, 3.00F, 13.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 26).mirror().addBox(-1.00F, -1.00F, -21.00F, 2.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(5.5F, -6.5F, -8.0F, 0.16F, -0.10F, 0.0F));
        PartDefinition nose_horn = head.addOrReplaceChild("nose_horn", CubeListBuilder.create()
            .texOffs(25, 26).addBox(-1.25F, -7.00F, -1.50F, 2.50F, 7.50F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -4.0F, -21.0F, 0.30F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(38, 26).addBox(-4.00F, 0.00F, -21.50F, 8.00F, 3.50F, 18.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 3.0F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
