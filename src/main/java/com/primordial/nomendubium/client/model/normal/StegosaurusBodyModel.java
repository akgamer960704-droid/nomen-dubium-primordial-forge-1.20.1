package com.primordial.nomendubium.client.model.normal;

import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class StegosaurusBodyModel extends ChimeraBodyModel {
    public StegosaurusBodyModel(ModelPart root) {
        super(root, Gait.HULKING,
            leg("R_front_leg", 0.0F, 0.25F),
            leg("L_back_leg", 0.0F, -5.5F),
            leg("L_front_leg", (float) Math.PI, 0.25F),
            leg("R_back_leg", (float) Math.PI, -5.5F)
        );
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-10.50F, -18.00F, -19.00F, 21.00F, 18.00F, 38.00F, new CubeDeformation(0.00F))
            .texOffs(119, 0).addBox(-8.50F, -22.00F, -12.00F, 17.00F, 5.00F, 26.00F, new CubeDeformation(0.00F))
            .texOffs(0, 57).addBox(-3.20F, -37.00F, -18.00F, 0.00F, 17.00F, 36.00F, new CubeDeformation(0.00F))
            .texOffs(73, 57).addBox(3.20F, -37.00F, -18.00F, 0.00F, 17.00F, 36.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -18.0F, 0.0F, 0.10F, 0.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(146, 57).addBox(-3.50F, -3.00F, -3.50F, 7.00F, 20.00F, 7.00F, new CubeDeformation(0.00F)), PartPose.offset(-9.0F, -17.0F, -12.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(146, 57).mirror().addBox(-3.50F, -3.00F, -3.50F, 7.00F, 20.00F, 7.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(9.0F, -17.0F, -12.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(175, 57).addBox(-4.00F, -3.00F, -4.00F, 8.00F, 25.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(-9.5F, -22.0F, 11.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(175, 57).mirror().addBox(-4.00F, -3.00F, -4.00F, 8.00F, 25.00F, 8.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(9.5F, -22.0F, 11.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, -19.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -28.0F, 19.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -40.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
