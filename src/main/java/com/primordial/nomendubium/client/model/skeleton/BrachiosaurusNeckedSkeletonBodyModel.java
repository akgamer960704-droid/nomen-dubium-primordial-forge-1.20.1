package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class BrachiosaurusNeckedSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public BrachiosaurusNeckedSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-13.00F, -20.00F, -21.00F, 26.00F, 22.00F, 38.00F, new CubeDeformation(0.00F))
            .texOffs(129, 0).addBox(-2.50F, -23.00F, -24.00F, 5.00F, 5.00F, 48.00F, new CubeDeformation(0.00F))
            .texOffs(0, 61).addBox(0.00F, -28.00F, -22.00F, 0.00F, 6.00F, 44.00F, new CubeDeformation(0.00F))
            .texOffs(89, 61).addBox(-11.00F, -18.00F, 12.00F, 22.00F, 12.00F, 11.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -32.0F, 0.0F, -0.16F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(156, 61).addBox(-3.00F, -48.00F, -3.00F, 6.00F, 52.00F, 6.00F, new CubeDeformation(0.00F))
            .texOffs(181, 61).addBox(0.00F, -46.00F, 3.00F, 0.00F, 46.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -46.0F, -20.0F, 0.36F, 0.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(192, 61).addBox(-3.00F, -3.00F, -3.00F, 6.00F, 41.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offset(-12.0F, -38.0F, -15.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(192, 61).mirror().addBox(-3.00F, -3.00F, -3.00F, 6.00F, 41.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(12.0F, -38.0F, -15.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(217, 61).addBox(-3.00F, -3.00F, -3.00F, 6.00F, 33.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offset(-12.0F, -30.0F, 15.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(217, 61).mirror().addBox(-3.00F, -3.00F, -3.00F, 6.00F, 33.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(12.0F, -30.0F, 15.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -89.05F, -36.20F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -36.0F, 24.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -57.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
