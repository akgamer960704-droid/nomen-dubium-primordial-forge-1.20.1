package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class TherizinosaurusSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public TherizinosaurusSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-9.50F, -20.00F, -13.00F, 19.00F, 19.00F, 24.00F, new CubeDeformation(0.00F))
            .texOffs(87, 0).addBox(-2.00F, -22.00F, -14.00F, 4.00F, 4.00F, 28.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -24.0F, 0.0F, -0.26F, 0.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-2.50F, -2.00F, -2.50F, 5.00F, 29.00F, 5.00F, new CubeDeformation(0.00F))
            .texOffs(173, 0).addBox(-4.00F, 27.00F, -6.50F, 8.00F, 2.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(-9.5F, -28.0F, 5.0F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(152, 0).mirror().addBox(-2.50F, -2.00F, -2.50F, 5.00F, 29.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(173, 0).mirror().addBox(-4.00F, 27.00F, -6.50F, 8.00F, 2.00F, 9.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(9.5F, -28.0F, 5.0F));
        PartDefinition L_arm = body.addOrReplaceChild("L_arm", CubeListBuilder.create()
            .texOffs(208, 0).addBox(-1.50F, -1.50F, -1.50F, 3.00F, 13.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-11.0F, -40.0F, -10.0F, 0.25F, 0.0F, 0.14F));
        PartDefinition L_forearm = L_arm.addOrReplaceChild("L_forearm", CubeListBuilder.create()
            .texOffs(221, 0).addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.18F, 0.12F, 0.0F));
        PartDefinition L_claws = L_forearm.addOrReplaceChild("L_claws", CubeListBuilder.create()
            .texOffs(0, 44).addBox(-2.00F, -0.75F, -18.00F, 1.50F, 1.50F, 19.00F, new CubeDeformation(0.00F))
            .texOffs(0, 44).addBox(-0.75F, -0.75F, -18.00F, 1.50F, 1.50F, 19.00F, new CubeDeformation(0.00F))
            .texOffs(0, 44).addBox(0.50F, -0.75F, -17.00F, 1.50F, 1.50F, 18.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.28F, 0.0F, 0.0F));
        PartDefinition R_arm = body.addOrReplaceChild("R_arm", CubeListBuilder.create()
            .texOffs(208, 0).mirror().addBox(-1.50F, -1.50F, -1.50F, 3.00F, 13.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(11.0F, -40.0F, -10.0F, 0.25F, 0.0F, -0.14F));
        PartDefinition R_forearm = R_arm.addOrReplaceChild("R_forearm", CubeListBuilder.create()
            .texOffs(221, 0).mirror().addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 11.5F, 0.0F, 0.18F, -0.12F, 0.0F));
        PartDefinition R_claws = R_forearm.addOrReplaceChild("R_claws", CubeListBuilder.create()
            .texOffs(0, 44).mirror().addBox(-2.00F, -0.75F, -17.00F, 1.50F, 1.50F, 18.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 44).mirror().addBox(-0.75F, -0.75F, -18.00F, 1.50F, 1.50F, 19.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 44).mirror().addBox(0.50F, -0.75F, -18.00F, 1.50F, 1.50F, 19.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.28F, 0.0F, 0.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -45.0F, -13.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -33.0F, 14.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -47.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
