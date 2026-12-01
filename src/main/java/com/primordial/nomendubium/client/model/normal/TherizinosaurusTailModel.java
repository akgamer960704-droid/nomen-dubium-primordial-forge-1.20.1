package com.primordial.nomendubium.client.model.normal;

import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class TherizinosaurusTailModel extends ChimeraTailModel {
    public TherizinosaurusTailModel(ModelPart root) {
        super(root, "tail_tip", 0.90F);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.50F, -4.50F, 0.00F, 9.00F, 9.00F, 14.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F, -0.15F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(47, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(0, 24).addBox(-9.00F, 0.00F, 4.00F, 18.00F, 0.00F, 16.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 13.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
