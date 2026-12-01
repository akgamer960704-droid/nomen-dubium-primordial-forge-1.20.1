package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class TriceratopsHeadModel extends ChimeraHeadModel {
    public TriceratopsHeadModel(ModelPart root) {
        super(root, "head", 0.85F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float thrust = Mth.sin(progress * Mth.PI);
        // Tri-Horn Charge thrust!
        this.head.xRot += (progress < 0.4F ? 0.30F : -0.35F) * thrust;
        this.head.z -= 5.0F * thrust;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.00F, -7.00F, 0.00F, 16.00F, 14.00F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(49, 0).addBox(-8.00F, -7.50F, -13.00F, 16.00F, 12.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(110, 0).addBox(-5.50F, -4.50F, -22.50F, 11.00F, 8.00F, 10.00F, new CubeDeformation(0.00F))
            .texOffs(153, 0).addBox(-3.50F, -2.50F, -26.50F, 7.00F, 6.50F, 5.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition frill = head.addOrReplaceChild("frill", CubeListBuilder.create()
            .texOffs(178, 0).addBox(-14.50F, -17.00F, -1.50F, 29.00F, 20.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -4.0F, -2.0F, -0.38F, 0.0F, 0.0F));
        PartDefinition L_brow_horn = head.addOrReplaceChild("L_brow_horn", CubeListBuilder.create()
            .texOffs(0, 27).addBox(-1.50F, -1.50F, -12.00F, 3.00F, 3.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(33, 27).addBox(-1.00F, -1.00F, -21.00F, 2.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-5.5F, -6.5F, -8.0F, 0.16F, 0.10F, 0.0F));
        PartDefinition R_brow_horn = head.addOrReplaceChild("R_brow_horn", CubeListBuilder.create()
            .texOffs(0, 27).mirror().addBox(-1.50F, -1.50F, -12.00F, 3.00F, 3.00F, 13.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(33, 27).mirror().addBox(-1.00F, -1.00F, -21.00F, 2.00F, 2.00F, 10.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(5.5F, -6.5F, -8.0F, 0.16F, -0.10F, 0.0F));
        PartDefinition nose_horn = head.addOrReplaceChild("nose_horn", CubeListBuilder.create()
            .texOffs(58, 27).addBox(-1.25F, -7.00F, -1.50F, 2.50F, 7.50F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -4.0F, -21.0F, 0.30F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(71, 27).addBox(-4.50F, 0.00F, -22.00F, 9.00F, 4.00F, 19.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 3.0F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
