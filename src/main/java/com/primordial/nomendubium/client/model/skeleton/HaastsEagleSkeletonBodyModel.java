package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class HaastsEagleSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public HaastsEagleSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.00F, -15.00F, -14.00F, 16.00F, 13.00F, 26.00F, new CubeDeformation(0.00F))
            .texOffs(85, 0).addBox(-1.50F, -16.00F, -15.00F, 3.00F, 3.00F, 30.00F, new CubeDeformation(0.00F))
            .texOffs(152, 0).addBox(-4.00F, -2.00F, -10.00F, 8.00F, 5.00F, 16.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -22.0F, 0.0F, -0.14F, 0.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(201, 0).addBox(-1.50F, -1.00F, -1.50F, 3.00F, 23.00F, 3.00F, new CubeDeformation(0.00F))
            .texOffs(214, 0).addBox(-3.00F, 21.00F, -5.50F, 6.00F, 2.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(-6.0F, -24.0F, 6.0F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(201, 0).mirror().addBox(-1.50F, -1.00F, -1.50F, 3.00F, 23.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(214, 0).mirror().addBox(-3.00F, 21.00F, -5.50F, 6.00F, 2.00F, 8.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.0F, -24.0F, 6.0F));
        PartDefinition L_wing = body.addOrReplaceChild("L_wing", CubeListBuilder.create()
            .texOffs(0, 40).addBox(-24.00F, -1.50F, -2.00F, 24.00F, 3.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-9.0F, -34.0F, -7.0F, 0.0F, 0.0F, -0.25F));
        PartDefinition L_wing_outer = L_wing.addOrReplaceChild("L_wing_outer", CubeListBuilder.create()
            .texOffs(57, 40).addBox(-26.00F, -1.00F, -1.50F, 26.00F, 2.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-23.0F, 0.0F, 0.0F, 0.0F, 0.18F, 0.35F));
        PartDefinition R_wing = body.addOrReplaceChild("R_wing", CubeListBuilder.create()
            .texOffs(0, 40).mirror().addBox(0.00F, -1.50F, -2.00F, 24.00F, 3.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(9.0F, -34.0F, -7.0F, 0.0F, 0.0F, 0.25F));
        PartDefinition R_wing_outer = R_wing.addOrReplaceChild("R_wing_outer", CubeListBuilder.create()
            .texOffs(57, 40).mirror().addBox(0.00F, -1.00F, -1.50F, 26.00F, 2.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(23.0F, 0.0F, 0.0F, 0.0F, -0.18F, -0.35F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, -15.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -29.0F, 15.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -39.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
