package com.primordial.nomendubium.client.model.normal;

import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class BrachiosaurusBodyModel extends ChimeraBodyModel {
    public BrachiosaurusBodyModel(ModelPart root) {
        super(root, Gait.HULKING,
            leg("R_front_leg", 0.0F, 0.25F),
            leg("L_back_leg", 0.0F, -6.5F),
            leg("L_front_leg", (float) Math.PI, 0.25F),
            leg("R_back_leg", (float) Math.PI, -6.5F)
        );
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-14.00F, -22.00F, -24.00F, 28.00F, 26.00F, 48.00F, new CubeDeformation(0.00F))
            .texOffs(153, 0).addBox(-11.00F, -25.00F, -22.00F, 22.00F, 4.00F, 24.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -32.0F, 0.0F, -0.16F, 0.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(0, 75).addBox(-5.00F, -4.00F, -5.00F, 10.00F, 42.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(-12.0F, -38.0F, -15.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(0, 75).mirror().addBox(-5.00F, -4.00F, -5.00F, 10.00F, 42.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(12.0F, -38.0F, -15.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(41, 75).addBox(-5.00F, -4.00F, -5.00F, 10.00F, 34.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offset(-12.0F, -30.0F, 15.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(41, 75).mirror().addBox(-5.00F, -4.00F, -5.00F, 10.00F, 34.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(12.0F, -30.0F, 15.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -48.0F, -23.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -36.0F, 24.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -57.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
