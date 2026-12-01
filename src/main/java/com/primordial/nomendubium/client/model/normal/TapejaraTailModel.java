package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class TapejaraTailModel extends ChimeraTailModel {
    private final ModelPart tailPart;

    public TapejaraTailModel(ModelPart root) {
        super(root, "tail_tip", 0.70F);
        this.tailPart = root.getChild("tail");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float flight = ((PrimordialChimera) entity).ndPrimordial$getFlightAnimation(ageInTicks - entity.tickCount);
        this.tailPart.xRot += 0.20F * flight;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 8.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(27, 0).addBox(-1.50F, -1.50F, 0.00F, 3.00F, 3.00F, 10.00F, new CubeDeformation(0.00F))
            .texOffs(0, 14).addBox(-4.50F, 0.00F, 3.00F, 9.00F, 0.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }
}
