package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class WoollyRhinoHeadModel extends ChimeraHeadModel {
    public WoollyRhinoHeadModel(ModelPart root) {
        super(root, "head", 0.85F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float batter = Mth.sin(progress * Mth.PI);
        // Horn Batter: lower horn low then fling violently upward to launch targets!
        this.head.xRot += (progress < 0.35F ? 0.38F * (progress / 0.35F) : -0.62F * batter);
        this.head.z -= 4.0F * batter;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.50F, -8.00F, 0.00F, 17.00F, 16.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-8.00F, -8.50F, -13.00F, 16.00F, 13.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(127, 0).addBox(-6.50F, -5.50F, -24.00F, 13.00F, 9.50F, 12.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.14F, 0.0F, 0.0F));
        PartDefinition L_ear = head.addOrReplaceChild("L_ear", CubeListBuilder.create()
            .texOffs(51, 0).addBox(-2.00F, -5.00F, -1.00F, 3.50F, 5.00F, 2.50F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-6.5F, -7.5F, -3.5F, -0.15F, 0.25F, -0.35F));
        PartDefinition R_ear = head.addOrReplaceChild("R_ear", CubeListBuilder.create()
            .texOffs(51, 0).mirror().addBox(-1.50F, -5.00F, -1.00F, 3.50F, 5.00F, 2.50F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(6.5F, -7.5F, -3.5F, -0.15F, -0.25F, 0.35F));
        PartDefinition front_horn = head.addOrReplaceChild("front_horn", CubeListBuilder.create()
            .texOffs(178, 0).addBox(-2.00F, -13.00F, -3.00F, 4.00F, 14.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -4.5F, -21.5F, 0.36F, 0.0F, 0.0F));
        PartDefinition front_horn_tip = front_horn.addOrReplaceChild("front_horn_tip", CubeListBuilder.create()
            .texOffs(199, 0).addBox(-1.25F, -10.50F, -2.00F, 2.50F, 11.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -12.0F, 0.0F, -0.32F, 0.0F, 0.0F));
        PartDefinition rear_horn = head.addOrReplaceChild("rear_horn", CubeListBuilder.create()
            .texOffs(214, 0).addBox(-1.50F, -7.50F, -2.00F, 3.00F, 8.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -6.0F, -13.0F, 0.16F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 28).addBox(-5.50F, 0.00F, -21.50F, 11.00F, 4.50F, 19.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 3.0F, -1.5F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
