package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class StegosaurusHeadModel extends ChimeraHeadModel {
    public StegosaurusHeadModel(ModelPart root) {
        super(root, "head", 1.0F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float bash = Mth.sin(progress * Mth.PI);
        this.head.z -= 4.0F * bash;
        this.head.xRot += 0.25F * bash;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 10.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.00F, -4.50F, -2.00F, 8.00F, 9.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(43, 0).addBox(-2.00F, -10.50F, -1.00F, 0.00F, 7.00F, 11.00F, new CubeDeformation(0.00F))
            .texOffs(66, 0).addBox(2.00F, -10.50F, -1.00F, 0.00F, 7.00F, 11.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(89, 0).addBox(-3.50F, -3.50F, -9.00F, 7.00F, 5.50F, 9.00F, new CubeDeformation(0.00F))
            .texOffs(0, 23).addBox(-2.50F, -2.50F, -14.00F, 5.00F, 4.00F, 5.50F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, -2.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(23, 23).addBox(-2.50F, 0.00F, -12.50F, 5.00F, 2.50F, 11.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.5F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 10.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
