package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class BrachiosaurusNeckHeadModel extends ChimeraHeadModel {
    private final ModelPart neckPart;

    public BrachiosaurusNeckHeadModel(ModelPart root) {
        super(root, "head", 1.0F, "jaw");
        this.neckPart = root.getChild("entire_head").getChild("neck");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float slam = Mth.sin(progress * Mth.PI);
        this.neckPart.xRot += 0.42F * slam;
        this.head.y += 10.0F * slam;
        this.head.z -= 8.0F * slam;
        this.head.xRot += 0.35F * slam;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 6.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.50F, -18.00F, -4.50F, 9.00F, 20.00F, 9.00F, new CubeDeformation(0.00F))
            .texOffs(37, 0).addBox(-3.50F, -37.00F, -3.50F, 7.00F, 21.00F, 7.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.36F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-4.00F, -5.00F, -8.00F, 8.00F, 6.00F, 9.00F, new CubeDeformation(0.00F))
            .texOffs(101, 0).addBox(-2.50F, -10.50F, -10.50F, 5.00F, 6.00F, 8.00F, new CubeDeformation(0.00F))
            .texOffs(0, 30).addBox(-3.50F, -3.50F, -15.00F, 7.00F, 4.50F, 8.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -33.5F, -8.5F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(31, 30).addBox(-3.00F, 0.00F, -13.50F, 6.00F, 3.00F, 12.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.5F, -1.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 6.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
