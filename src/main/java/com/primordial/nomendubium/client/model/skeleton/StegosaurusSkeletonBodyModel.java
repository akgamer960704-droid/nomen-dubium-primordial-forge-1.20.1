package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class StegosaurusSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public StegosaurusSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-9.50F, -17.00F, -17.00F, 19.00F, 16.00F, 30.00F, new CubeDeformation(0.00F))
            .texOffs(99, 0).addBox(-2.00F, -20.00F, -19.00F, 4.00F, 4.00F, 38.00F, new CubeDeformation(0.00F))
            .texOffs(184, 0).addBox(-3.20F, -36.00F, -18.00F, 0.00F, 17.00F, 36.00F, new CubeDeformation(0.00F))
            .texOffs(0, 54).addBox(3.20F, -36.00F, -18.00F, 0.00F, 17.00F, 36.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -18.0F, 0.0F, 0.10F, 0.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(73, 54).addBox(-2.50F, -2.00F, -2.50F, 5.00F, 19.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offset(-9.0F, -17.0F, -12.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(73, 54).mirror().addBox(-2.50F, -2.00F, -2.50F, 5.00F, 19.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(9.0F, -17.0F, -12.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(94, 54).addBox(-2.50F, -2.00F, -2.50F, 5.00F, 24.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offset(-9.5F, -22.0F, 11.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(94, 54).mirror().addBox(-2.50F, -2.00F, -2.50F, 5.00F, 24.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(9.5F, -22.0F, 11.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, -19.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -28.0F, 19.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -40.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
