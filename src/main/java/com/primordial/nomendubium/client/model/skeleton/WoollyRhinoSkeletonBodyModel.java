package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class WoollyRhinoSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public WoollyRhinoSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-12.00F, -18.00F, -18.00F, 24.00F, 17.00F, 32.00F, new CubeDeformation(0.00F))
            .texOffs(113, 0).addBox(-2.50F, -20.00F, -20.00F, 5.00F, 4.50F, 40.00F, new CubeDeformation(0.00F))
            .texOffs(204, 0).addBox(0.00F, -26.00F, -18.00F, 0.00F, 7.00F, 18.00F, new CubeDeformation(0.00F))
            .texOffs(0, 50).addBox(-10.00F, -16.00F, 10.00F, 20.00F, 11.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -18.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(59, 50).addBox(-3.00F, -2.00F, -3.00F, 6.00F, 22.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offset(-10.5F, -20.0F, -12.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(59, 50).mirror().addBox(-3.00F, -2.00F, -3.00F, 6.00F, 22.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(10.5F, -20.0F, -12.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(59, 50).addBox(-3.00F, -2.00F, -3.00F, 6.00F, 22.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offset(-10.5F, -20.0F, 12.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(59, 50).mirror().addBox(-3.00F, -2.00F, -3.00F, 6.00F, 22.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(10.5F, -20.0F, 12.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -28.0F, -20.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -27.0F, 20.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -42.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
