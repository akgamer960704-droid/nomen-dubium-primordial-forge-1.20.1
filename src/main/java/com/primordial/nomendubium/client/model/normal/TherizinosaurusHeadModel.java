package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class TherizinosaurusHeadModel extends ChimeraHeadModel {
    public TherizinosaurusHeadModel(ModelPart root) {
        super(root, "head", 1.0F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float strike = Mth.sin(progress * Mth.PI);
        this.head.xRot += 0.28F * strike;
        this.jaw.xRot += 0.45F * strike;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.00F, -28.00F, -4.00F, 8.00F, 30.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.28F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(33, 0).addBox(-4.00F, -5.00F, -9.00F, 8.00F, 6.50F, 10.00F, new CubeDeformation(0.00F))
            .texOffs(70, 0).addBox(0.00F, -11.00F, -7.00F, 0.00F, 7.00F, 12.00F, new CubeDeformation(0.00F))
            .texOffs(95, 0).addBox(-2.50F, -3.50F, -16.50F, 5.00F, 4.50F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -26.5F, -4.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 39).addBox(-2.20F, 0.00F, -15.00F, 4.40F, 2.50F, 13.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
