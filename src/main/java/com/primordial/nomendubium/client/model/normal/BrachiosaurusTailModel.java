package com.primordial.nomendubium.client.model.normal;

import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class BrachiosaurusTailModel extends ChimeraTailModel {
    public BrachiosaurusTailModel(ModelPart root) {
        super(root, "tail_tip", 1.35F);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6.50F, -6.50F, 0.00F, 13.00F, 13.00F, 20.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F, -0.14F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(67, 0).addBox(-4.00F, -4.00F, 0.00F, 8.00F, 8.00F, 22.00F, new CubeDeformation(0.00F))
            .texOffs(0, 34).addBox(-2.00F, -2.50F, 20.00F, 4.00F, 5.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, 19.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
