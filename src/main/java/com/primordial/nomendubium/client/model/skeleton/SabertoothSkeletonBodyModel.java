package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class SabertoothSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public SabertoothSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.00F, -13.00F, -17.00F, 16.00F, 12.00F, 22.00F, new CubeDeformation(0.00F))
            .texOffs(77, 0).addBox(-2.00F, -15.00F, -18.00F, 4.00F, 3.50F, 36.00F, new CubeDeformation(0.00F))
            .texOffs(158, 0).addBox(-6.00F, -12.00F, 8.00F, 12.00F, 8.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -16.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(201, 0).addBox(-2.00F, -2.00F, -2.00F, 4.00F, 21.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offset(-6.5F, -20.0F, -12.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(201, 0).mirror().addBox(-2.00F, -2.00F, -2.00F, 4.00F, 21.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.5F, -20.0F, -12.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(201, 0).addBox(-2.00F, -2.00F, -2.00F, 4.00F, 21.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offset(-6.0F, -20.0F, 12.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(201, 0).mirror().addBox(-2.00F, -2.00F, -2.00F, 4.00F, 21.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.0F, -20.0F, 12.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -25.0F, -18.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 18.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -32.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
