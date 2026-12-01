package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class ElasmosaurusHeadModel extends ChimeraHeadModel {
    private final ModelPart neckUpper, skullPart;

    public ElasmosaurusHeadModel(ModelPart root) {
        super(root, "neck_base", 0.55F, "neck_upper", "head", "jaw");
        this.neckUpper = this.head.getChild("neck_upper");
        this.skullPart = this.neckUpper.getChild("head");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float partial = ageInTicks - entity.tickCount;
        float swim = ((PrimordialChimera) entity).ndPrimordial$getSwimAnimation(partial);
        float strike = Mth.sin(Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(partial), 0.0F, 1.0F) * Mth.PI);

        // Graceful serpentine S-curve undulation along the extra-long plesiosaur neck!
        float wave = ageInTicks * (0.12F + 0.14F * swim);
        this.head.yRot += Mth.sin(wave) * (0.08F + 0.10F * swim);
        this.neckUpper.yRot += Mth.sin(wave - 1.1F) * (0.12F + 0.14F * swim) + Mth.clamp(netHeadYaw, -45.0F, 45.0F) * Mth.DEG_TO_RAD * 0.35F;
        this.skullPart.yRot += Mth.sin(wave - 2.2F) * 0.08F;

        // Serpentine Strike: straighten neck forward and snap needle jaws wide!
        this.head.xRot += 0.34F * strike;
        this.neckUpper.xRot -= 0.24F * strike;
        this.jaw.xRot += 0.72F * strike;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 2.0F));
        PartDefinition neck_base = entire_head.addOrReplaceChild("neck_base", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.00F, -4.00F, -28.00F, 8.00F, 8.00F, 30.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.34F, 0.0F, 0.0F));
        PartDefinition neck_upper = neck_base.addOrReplaceChild("neck_upper", CubeListBuilder.create()
            .texOffs(0, 39).addBox(-3.00F, -3.00F, -26.00F, 6.00F, 6.00F, 28.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -26.0F, 0.24F, 0.0F, 0.0F));
        PartDefinition head = neck_upper.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(69, 39).addBox(-3.50F, -3.50F, -14.00F, 7.00F, 4.50F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(0, 74).addBox(-3.20F, 0.50F, -13.50F, 6.40F, 2.50F, 12.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -25.0F, 0.14F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(39, 74).addBox(-3.00F, 0.00F, -13.50F, 6.00F, 2.50F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(78, 74).addBox(-2.80F, -2.00F, -13.00F, 5.60F, 2.50F, 11.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 2.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
