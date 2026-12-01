package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class HaastsEagleHeadModel extends ChimeraHeadModel {
    public HaastsEagleHeadModel(ModelPart root) {
        super(root, "head", 1.0F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float rend = Mth.sin(progress * Mth.PI);
        this.head.z -= 5.0F * rend;
        this.head.xRot += 0.30F * rend;
        this.jaw.xRot += 0.55F * rend;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 5.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.50F, -10.00F, -3.00F, 9.00F, 13.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.20F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-5.00F, -7.00F, -10.00F, 10.00F, 8.50F, 11.00F, new CubeDeformation(0.00F))
            .texOffs(80, 0).addBox(-2.50F, -5.00F, -18.00F, 5.00F, 5.50F, 8.50F, new CubeDeformation(0.00F))
            .texOffs(109, 0).addBox(-2.00F, -2.50F, -21.00F, 4.00F, 6.50F, 3.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -9.5F, -2.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 23).addBox(-2.00F, 0.00F, -16.50F, 4.00F, 2.50F, 14.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 5.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
