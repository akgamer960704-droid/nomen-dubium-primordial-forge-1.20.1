package com.primordial.nomendubium.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class StegosaurusTailFossilModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public StegosaurusTailFossilModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.00F, -2.00F, 0.00F, 4.00F, 4.00F, 20.00F, new CubeDeformation(0.00F))
            .texOffs(49, 0).addBox(-2.00F, -13.00F, 1.00F, 0.00F, 10.00F, 18.00F, new CubeDeformation(0.00F))
            .texOffs(86, 0).addBox(2.00F, -13.00F, 1.00F, 0.00F, 10.00F, 18.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F, -0.10F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(0, 29).addBox(-1.50F, -1.50F, 0.00F, 3.00F, 3.00F, 22.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, 19.0F));
        PartDefinition L_thag1 = tail_tip.addOrReplaceChild("L_thag1", CubeListBuilder.create()
            .texOffs(51, 29).addBox(-14.00F, -1.50F, -1.50F, 15.00F, 3.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-2.5F, -1.0F, 12.0F, 0.0F, 0.35F, 0.42F));
        PartDefinition R_thag1 = tail_tip.addOrReplaceChild("R_thag1", CubeListBuilder.create()
            .texOffs(51, 29).mirror().addBox(-1.00F, -1.50F, -1.50F, 15.00F, 3.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(2.5F, -1.0F, 12.0F, 0.0F, -0.35F, -0.42F));
        PartDefinition L_thag2 = tail_tip.addOrReplaceChild("L_thag2", CubeListBuilder.create()
            .texOffs(88, 29).addBox(-12.00F, -1.25F, -1.25F, 13.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 18.0F, 0.0F, 0.45F, 0.35F));
        PartDefinition R_thag2 = tail_tip.addOrReplaceChild("R_thag2", CubeListBuilder.create()
            .texOffs(88, 29).mirror().addBox(-1.00F, -1.25F, -1.25F, 13.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(2.0F, -1.0F, 18.0F, 0.0F, -0.45F, -0.35F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
