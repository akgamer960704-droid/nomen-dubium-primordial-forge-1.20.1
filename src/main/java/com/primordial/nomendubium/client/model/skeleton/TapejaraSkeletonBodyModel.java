package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class TapejaraSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public TapejaraSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6.00F, -12.00F, -11.00F, 12.00F, 10.00F, 20.00F, new CubeDeformation(0.00F))
            .texOffs(65, 0).addBox(-1.50F, -13.00F, -12.00F, 3.00F, 2.50F, 24.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -22.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-1.50F, -1.00F, -1.50F, 3.00F, 22.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offset(-4.5F, -23.0F, 7.0F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(120, 0).mirror().addBox(-1.50F, -1.00F, -1.50F, 3.00F, 22.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(4.5F, -23.0F, 7.0F));
        PartDefinition L_wing = body.addOrReplaceChild("L_wing", CubeListBuilder.create()
            .texOffs(133, 0).addBox(-20.00F, -1.00F, -1.50F, 20.00F, 2.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-6.5F, -30.0F, -7.0F, 0.0F, 0.0F, -0.30F));
        PartDefinition L_wing_outer = L_wing.addOrReplaceChild("L_wing_outer", CubeListBuilder.create()
            .texOffs(180, 0).addBox(-24.00F, -1.00F, -1.00F, 24.00F, 2.00F, 2.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-19.0F, 0.0F, 0.0F, 0.0F, 0.16F, 0.45F));
        PartDefinition R_wing = body.addOrReplaceChild("R_wing", CubeListBuilder.create()
            .texOffs(133, 0).mirror().addBox(0.00F, -1.00F, -1.50F, 20.00F, 2.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(6.5F, -30.0F, -7.0F, 0.0F, 0.0F, 0.30F));
        PartDefinition R_wing_outer = R_wing.addOrReplaceChild("R_wing_outer", CubeListBuilder.create()
            .texOffs(180, 0).mirror().addBox(0.00F, -1.00F, -1.00F, 24.00F, 2.00F, 2.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(19.0F, 0.0F, 0.0F, 0.0F, -0.16F, -0.45F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -30.0F, -12.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -27.0F, 12.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -35.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
