package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class TapejaraHeadModel extends ChimeraHeadModel {
    public TapejaraHeadModel(ModelPart root) {
        super(root, "head", 1.0F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float peck = Mth.sin(progress * Mth.PI);
        this.head.z -= 6.0F * peck;
        this.head.xRot += 0.28F * peck;
        this.jaw.xRot += 0.42F * peck;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 5.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.00F, -16.00F, -3.00F, 6.00F, 18.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.24F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(25, 0).addBox(-3.50F, -5.50F, -8.50F, 7.00F, 6.50F, 9.50F, new CubeDeformation(0.00F))
            .texOffs(60, 0).addBox(0.00F, -25.00F, -19.00F, 0.00F, 21.00F, 30.00F, new CubeDeformation(0.00F))
            .texOffs(0, 52).addBox(-2.00F, -3.50F, -18.50F, 4.00F, 4.50F, 11.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -15.5F, -2.5F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(31, 52).addBox(-1.80F, 0.00F, -17.00F, 3.60F, 2.50F, 14.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 5.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
