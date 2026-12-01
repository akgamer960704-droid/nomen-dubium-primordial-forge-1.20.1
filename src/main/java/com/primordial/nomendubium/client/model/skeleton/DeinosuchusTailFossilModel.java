package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class DeinosuchusTailFossilModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public DeinosuchusTailFossilModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.50F, -2.50F, 0.00F, 5.00F, 5.00F, 22.00F, new CubeDeformation(0.00F))
            .texOffs(55, 0).addBox(0.00F, -8.00F, 0.00F, 0.00F, 14.00F, 22.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(0, 37).addBox(-1.50F, -1.50F, 0.00F, 3.00F, 3.00F, 26.00F, new CubeDeformation(0.00F))
            .texOffs(59, 37).addBox(0.00F, -8.00F, 0.00F, 0.00F, 14.00F, 26.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, 21.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
