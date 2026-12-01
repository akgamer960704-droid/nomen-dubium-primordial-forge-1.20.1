package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class DiplocaulusSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public DiplocaulusSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-12.00F, -11.00F, -18.00F, 24.00F, 10.00F, 34.00F, new CubeDeformation(0.00F))
            .texOffs(117, 0).addBox(-2.00F, -13.00F, -20.00F, 4.00F, 4.00F, 40.00F, new CubeDeformation(0.00F))
            .texOffs(0, 45).addBox(0.00F, -18.00F, -16.00F, 0.00F, 6.00F, 32.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -8.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(65, 45).addBox(-11.00F, -1.50F, -2.50F, 12.00F, 3.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-11.0F, -10.0F, -12.0F, 0.0F, 0.22F, -0.55F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(65, 45).mirror().addBox(-1.00F, -1.50F, -2.50F, 12.00F, 3.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(11.0F, -10.0F, -12.0F, 0.0F, -0.22F, 0.55F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(65, 45).addBox(-11.00F, -1.50F, -2.50F, 12.00F, 3.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-11.0F, -10.0F, 12.0F, 0.0F, -0.28F, -0.55F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(65, 45).mirror().addBox(-1.00F, -1.50F, -2.50F, 12.00F, 3.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(11.0F, -10.0F, 12.0F, 0.0F, 0.28F, 0.55F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, -20.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, 20.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -22.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
