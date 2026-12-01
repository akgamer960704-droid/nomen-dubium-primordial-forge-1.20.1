package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class DeinosuchusHeadModel extends ChimeraHeadModel {
    public DeinosuchusHeadModel(ModelPart root) {
        super(root, "head", 0.90F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float clamp = Mth.sin(progress * Mth.PI);
        // Death Roll Clamp: jaw snaps wide open then violently twists side-to-side!
        this.jaw.xRot += 0.78F * clamp;
        this.head.zRot += Mth.sin(progress * Mth.TWO_PI) * 0.42F;
        this.head.z -= 3.5F * clamp;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));
        PartDefinition neck = entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-9.00F, -6.00F, 0.00F, 18.00F, 12.00F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(74, 0).addBox(-9.00F, -6.00F, -13.00F, 18.00F, 7.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(55, 0).addBox(-8.50F, -8.50F, -12.00F, 4.00F, 4.00F, 5.00F, new CubeDeformation(0.00F))
            .texOffs(55, 0).mirror().addBox(4.50F, -8.50F, -12.00F, 4.00F, 4.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(139, 0).addBox(-6.50F, -5.00F, -32.00F, 13.00F, 6.00F, 20.00F, new CubeDeformation(0.00F))
            .texOffs(206, 0).addBox(-7.00F, -6.00F, -37.00F, 14.00F, 7.00F, 6.00F, new CubeDeformation(0.00F))
            .texOffs(0, 27).addBox(-6.20F, 0.50F, -35.00F, 12.40F, 3.00F, 26.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(79, 27).addBox(-8.50F, 0.00F, -13.00F, 17.00F, 5.00F, 13.00F, new CubeDeformation(0.00F))
            .texOffs(140, 27).addBox(-6.00F, 0.50F, -35.00F, 12.00F, 4.50F, 23.00F, new CubeDeformation(0.00F))
            .texOffs(0, 57).addBox(-5.40F, -2.00F, -34.00F, 10.80F, 3.00F, 24.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.5F, 0.0F));
        PartDefinition body_connection = entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
