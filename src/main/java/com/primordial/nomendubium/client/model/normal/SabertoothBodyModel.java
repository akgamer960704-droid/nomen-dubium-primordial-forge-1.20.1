package com.primordial.nomendubium.client.model.normal;

import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class SabertoothBodyModel extends ChimeraBodyModel {
    public SabertoothBodyModel(ModelPart root) {
        super(root, Gait.AVIAN,
            leg("R_front_leg", 0.0F, 0.4F),
            leg("L_back_leg", 0.0F, -4.5F),
            leg("L_front_leg", (float) Math.PI, 0.4F),
            leg("R_back_leg", (float) Math.PI, -4.5F)
        );
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.50F, -14.00F, -18.00F, 17.00F, 14.00F, 19.00F, new CubeDeformation(0.00F))
            .texOffs(73, 0).addBox(-7.50F, -13.00F, 1.00F, 15.00F, 13.00F, 17.00F, new CubeDeformation(0.00F))
            .texOffs(138, 0).addBox(-7.50F, -15.50F, -16.00F, 15.00F, 3.00F, 12.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -16.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(193, 0).addBox(-3.00F, -2.00F, -3.50F, 6.00F, 20.00F, 7.00F, new CubeDeformation(0.00F))
            .texOffs(220, 0).addBox(-3.50F, 17.00F, -5.50F, 7.00F, 3.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(-6.5F, -20.0F, -12.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(193, 0).mirror().addBox(-3.00F, -2.00F, -3.50F, 6.00F, 20.00F, 7.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(220, 0).mirror().addBox(-3.50F, 17.00F, -5.50F, 7.00F, 3.00F, 8.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.5F, -20.0F, -12.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(0, 34).addBox(-3.00F, -3.00F, -4.00F, 6.00F, 21.00F, 8.00F, new CubeDeformation(0.00F))
            .texOffs(220, 0).addBox(-3.50F, 17.00F, -5.50F, 7.00F, 3.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(-6.0F, -20.0F, 12.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(0, 34).mirror().addBox(-3.00F, -3.00F, -4.00F, 6.00F, 21.00F, 8.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(220, 0).mirror().addBox(-3.50F, 17.00F, -5.50F, 7.00F, 3.00F, 8.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.0F, -20.0F, 12.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -25.0F, -18.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 18.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -32.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
