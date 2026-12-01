package com.primordial.nomendubium.client.model.normal;

import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class WoollyRhinoBodyModel extends ChimeraBodyModel {
    public WoollyRhinoBodyModel(ModelPart root) {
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
            .texOffs(0, 0).addBox(-13.00F, -19.00F, -20.00F, 26.00F, 19.00F, 40.00F, new CubeDeformation(0.00F))
            .texOffs(133, 0).addBox(-11.00F, -24.00F, -19.00F, 22.00F, 6.00F, 18.00F, new CubeDeformation(0.00F))
            .texOffs(0, 60).addBox(-13.20F, -1.00F, -18.00F, 0.00F, 6.00F, 36.00F, new CubeDeformation(0.00F))
            .texOffs(73, 60).addBox(13.20F, -1.00F, -18.00F, 0.00F, 6.00F, 36.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -18.0F, 0.0F));
        PartDefinition L_front_leg = body.addOrReplaceChild("L_front_leg", CubeListBuilder.create()
            .texOffs(146, 60).addBox(-4.50F, -3.00F, -4.50F, 9.00F, 23.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(-10.5F, -20.0F, -12.0F));
        PartDefinition R_front_leg = body.addOrReplaceChild("R_front_leg", CubeListBuilder.create()
            .texOffs(146, 60).mirror().addBox(-4.50F, -3.00F, -4.50F, 9.00F, 23.00F, 9.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(10.5F, -20.0F, -12.0F));
        PartDefinition L_back_leg = body.addOrReplaceChild("L_back_leg", CubeListBuilder.create()
            .texOffs(146, 60).addBox(-4.50F, -3.00F, -4.50F, 9.00F, 23.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(-10.5F, -20.0F, 12.0F));
        PartDefinition R_back_leg = body.addOrReplaceChild("R_back_leg", CubeListBuilder.create()
            .texOffs(146, 60).mirror().addBox(-4.50F, -3.00F, -4.50F, 9.00F, 23.00F, 9.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(10.5F, -20.0F, 12.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -28.0F, -20.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -27.0F, 20.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -42.0F, -4.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
