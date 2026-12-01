package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class DiplocaulusSkullModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public DiplocaulusSkullModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.50F, -2.00F, 0.00F, 5.00F, 4.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(27, 0).addBox(-8.50F, -4.00F, -12.00F, 17.00F, 5.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(88, 0).addBox(-7.00F, -3.00F, -19.50F, 14.00F, 4.00F, 8.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition L_horn = head.addOrReplaceChild("L_horn", CubeListBuilder.create()
            .texOffs(135, 0).addBox(-14.00F, -1.50F, -3.00F, 16.00F, 3.00F, 6.00F, new CubeDeformation(0.00F))
            .texOffs(180, 0).addBox(-22.00F, -1.00F, -2.00F, 9.00F, 2.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-8.0F, -1.5F, -6.0F, 0.0F, 0.52F, 0.0F));
        PartDefinition R_horn = head.addOrReplaceChild("R_horn", CubeListBuilder.create()
            .texOffs(135, 0).mirror().addBox(-2.00F, -1.50F, -3.00F, 16.00F, 3.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(180, 0).mirror().addBox(13.00F, -1.00F, -2.00F, 9.00F, 2.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(8.0F, -1.5F, -6.0F, 0.0F, -0.52F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 19).addBox(-6.50F, 0.00F, -18.00F, 13.00F, 3.00F, 16.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.5F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
