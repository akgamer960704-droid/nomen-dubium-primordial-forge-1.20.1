package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class SabertoothHeadModel extends ChimeraHeadModel {
    public SabertoothHeadModel(ModelPart root) {
        super(root, "head", 1.0F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float lunge = Mth.sin(progress * Mth.PI);
        // Dramatic wide gape for saber strike!
        this.jaw.xRot += 0.88F * lunge;
        this.head.xRot -= 0.16F * lunge;
        this.head.z -= 4.5F * lunge;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6.50F, -6.00F, 0.00F, 13.00F, 12.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 21).addBox(-7.50F, -7.00F, -11.00F, 15.00F, 11.00F, 12.00F, new CubeDeformation(0.00F))
            .texOffs(55, 21).addBox(-5.00F, -3.50F, -18.50F, 10.00F, 7.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -1.0F, 0.0F));
        PartDefinition L_ear = head.addOrReplaceChild("L_ear", CubeListBuilder.create()
            .texOffs(43, 0).addBox(-2.00F, -4.00F, -1.00F, 4.00F, 4.00F, 2.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-5.5F, -6.5F, -4.0F, 0.0F, 0.15F, -0.22F));
        PartDefinition R_ear = head.addOrReplaceChild("R_ear", CubeListBuilder.create()
            .texOffs(43, 0).mirror().addBox(-2.00F, -4.00F, -1.00F, 4.00F, 4.00F, 2.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(5.5F, -6.5F, -4.0F, 0.0F, -0.15F, 0.22F));
        PartDefinition L_fang = head.addOrReplaceChild("L_fang", CubeListBuilder.create()
            .texOffs(56, 0).addBox(-1.00F, 0.00F, -1.50F, 2.00F, 7.50F, 3.00F, new CubeDeformation(0.00F))
            .texOffs(67, 0).addBox(-0.75F, 6.50F, -1.00F, 1.50F, 4.50F, 2.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-4.2F, 2.5F, -15.5F, 0.14F, 0.0F, 0.05F));
        PartDefinition R_fang = head.addOrReplaceChild("R_fang", CubeListBuilder.create()
            .texOffs(56, 0).mirror().addBox(-1.00F, 0.00F, -1.50F, 2.00F, 7.50F, 3.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(67, 0).mirror().addBox(-0.75F, 6.50F, -1.00F, 1.50F, 4.50F, 2.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(4.2F, 2.5F, -15.5F, 0.14F, 0.0F, -0.05F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 45).addBox(-4.20F, 0.00F, -16.00F, 8.40F, 4.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 2.5F, -1.5F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
