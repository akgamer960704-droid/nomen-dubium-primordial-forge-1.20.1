package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class MammothSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public MammothSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-13.00F, -20.00F, -19.00F, 26.00F, 20.00F, 34.00F, new CubeDeformation(0.00F))
            .texOffs(121, 0).addBox(-2.50F, -23.00F, -21.00F, 5.00F, 5.00F, 42.00F, new CubeDeformation(0.00F))
            .texOffs(0, 55).addBox(0.00F, -30.00F, -19.00F, 0.00F, 8.00F, 22.00F, new CubeDeformation(0.00F))
            .texOffs(45, 55).addBox(-11.00F, -18.00F, 10.00F, 22.00F, 12.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -22.0F, 0.0F, -0.10F, 0.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(110, 55).addBox(-3.00F, -3.00F, -3.00F, 6.00F, 29.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offset(-11.5F, -26.0F, -13.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(110, 55).mirror().addBox(-3.00F, -3.00F, -3.00F, 6.00F, 29.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(11.5F, -26.0F, -13.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(135, 55).addBox(-3.00F, -3.00F, -3.00F, 6.00F, 26.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offset(-11.5F, -23.0F, 13.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(135, 55).mirror().addBox(-3.00F, -3.00F, -3.00F, 6.00F, 26.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(11.5F, -23.0F, 13.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, -21.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -30.0F, 21.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -49.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
