package com.primordial.nomendubium.client.model.normal;

import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class WoollyRhinoTailModel extends ChimeraTailModel {
    public WoollyRhinoTailModel(ModelPart root) {
        super(root, "tail_tip", 1.25F);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 9.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F, -0.52F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-2.00F, -2.00F, 0.00F, 4.00F, 4.00F, 6.00F, new CubeDeformation(0.00F))
            .texOffs(0, 15).addBox(-2.50F, -2.50F, 5.00F, 5.00F, 5.00F, 5.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 8.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }
}
