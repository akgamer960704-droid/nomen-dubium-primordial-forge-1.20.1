package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class DiplocaulusHeadModel extends ChimeraHeadModel {
    public DiplocaulusHeadModel(ModelPart root) {
        super(root, "head", 0.90F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        // Wide Boomerang Sweep head-swing animation!
        this.head.yRot += Mth.sin(progress * Mth.TWO_PI) * 0.72F;
        this.jaw.xRot += Mth.sin(progress * Mth.PI) * 0.42F;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-7.00F, -4.50F, 0.00F, 14.00F, 9.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(45, 0).addBox(-9.00F, -4.50F, -12.00F, 18.00F, 6.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(108, 0).addBox(-7.50F, -3.50F, -20.00F, 15.00F, 4.50F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition L_horn = head.addOrReplaceChild("L_horn", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-14.00F, -2.00F, -3.50F, 16.00F, 4.00F, 7.00F, new CubeDeformation(0.00F))
            .texOffs(204, 0).addBox(-22.00F, -1.50F, -2.50F, 9.00F, 3.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-8.0F, -1.5F, -6.0F, 0.0F, 0.52F, 0.0F));
        PartDefinition R_horn = head.addOrReplaceChild("R_horn", CubeListBuilder.create()
            .texOffs(157, 0).mirror().addBox(-2.00F, -2.00F, -3.50F, 16.00F, 4.00F, 7.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(204, 0).mirror().addBox(13.00F, -1.50F, -2.50F, 9.00F, 3.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(8.0F, -1.5F, -6.0F, 0.0F, -0.52F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 20).addBox(-7.00F, 0.00F, -18.50F, 14.00F, 3.50F, 17.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.5F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
