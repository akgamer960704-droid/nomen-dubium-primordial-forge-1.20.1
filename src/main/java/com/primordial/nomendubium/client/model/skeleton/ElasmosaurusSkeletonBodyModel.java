package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class ElasmosaurusSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public ElasmosaurusSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-11.00F, -13.00F, -16.00F, 22.00F, 12.00F, 30.00F, new CubeDeformation(0.00F))
            .texOffs(105, 0).addBox(-2.00F, -15.00F, -18.00F, 4.00F, 4.00F, 36.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -9.0F, 0.0F));
        PartDefinition L_front_flipper = body.addOrReplaceChild("L_front_flipper", CubeListBuilder.create()
            .texOffs(186, 0).addBox(-26.00F, -1.00F, -4.50F, 26.00F, 2.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-11.0F, -12.0F, -10.0F, 0.0F, 0.22F, -0.26F));
        PartDefinition R_front_flipper = body.addOrReplaceChild("R_front_flipper", CubeListBuilder.create()
            .texOffs(186, 0).mirror().addBox(0.00F, -1.00F, -4.50F, 26.00F, 2.00F, 9.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(11.0F, -12.0F, -10.0F, 0.0F, -0.22F, 0.26F));
        PartDefinition L_back_flipper = body.addOrReplaceChild("L_back_flipper", CubeListBuilder.create()
            .texOffs(186, 0).addBox(-24.00F, -1.00F, -4.00F, 24.00F, 2.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-10.5F, -12.0F, 11.0F, 0.0F, 0.30F, -0.26F));
        PartDefinition R_back_flipper = body.addOrReplaceChild("R_back_flipper", CubeListBuilder.create()
            .texOffs(186, 0).mirror().addBox(0.00F, -1.00F, -4.00F, 24.00F, 2.00F, 8.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(10.5F, -12.0F, 11.0F, 0.0F, -0.30F, 0.26F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, -18.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, 18.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -25.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
