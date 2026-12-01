package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class ElasmosaurusTailModel extends ChimeraTailModel {
    private final ModelPart tailPart, tipPart;

    public ElasmosaurusTailModel(ModelPart root) {
        super(root, "tail_tip", 0.85F);
        this.tailPart = root.getChild("tail");
        this.tipPart = this.tailPart.getChild("tail_tip");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swim = ((PrimordialChimera) entity).ndPrimordial$getSwimAnimation(ageInTicks - entity.tickCount);
        if (swim > 0.01F) {
            float p = ageInTicks * 0.32F + limbSwing * 0.75F;
            this.tailPart.yRot += Mth.sin(p) * 0.25F * swim;
            this.tipPart.yRot += Mth.sin(p - 0.85F) * 0.38F * swim;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-5.00F, -4.50F, 0.00F, 10.00F, 9.00F, 14.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(49, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(88, 0).addBox(0.00F, -7.00F, 4.00F, 0.00F, 14.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 13.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
