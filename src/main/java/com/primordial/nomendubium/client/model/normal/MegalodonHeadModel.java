package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.head.ChimeraHeadModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MegalodonHeadModel extends ChimeraHeadModel {
    public MegalodonHeadModel(ModelPart root) {
        super(root, "head", 0.85F, "jaw");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float progress = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getAddonAttackProgress(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        float chomp = Mth.sin(progress * Mth.PI);
        this.jaw.xRot += 0.72F * chomp;
        this.head.xRot -= 0.14F * chomp;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition entire_head = root.addOrReplaceChild("entire_head", CubeListBuilder.create(), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 7.0F));

        // Broad muscular gill collar transitioning smoothly into any Chimera body
        entire_head.addOrReplaceChild("neck", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-10.0F, -8.0F, 0.0F, 20.0F, 16.0F, 8.0F, new CubeDeformation(0.00F)),
            PartPose.offset(0.0F, 0.0F, 0.0F));

        // Main shark cranium + angry sculpted brow ridges + recessed upper palate & triangular teeth
        PartDefinition head = entire_head.addOrReplaceChild("head", CubeListBuilder.create()
            // Broad shark cranium dome
            .texOffs(60, 0).addBox(-10.0F, -9.0F, -14.0F, 20.0F, 12.0F, 14.0F, new CubeDeformation(0.00F))
            // Left & right angry brow ridges framing the recessed shark eyes
            .texOffs(0, 30).addBox(-10.5F, -7.5F, -13.0F, 2.0F, 2.5F, 8.0F, new CubeDeformation(0.00F))
            .texOffs(0, 30).mirror().addBox(8.5F, -7.5F, -13.0F, 2.0F, 2.5F, 8.0F, new CubeDeformation(0.00F)).mirror(false)
            // Upper jaw gum / crimson palate arch tucked underneath the overhanging snout
            .texOffs(60, 30).addBox(-7.5F, -1.0F, -20.0F, 15.0F, 2.5F, 14.0F, new CubeDeformation(0.00F))
            // Upper serrated triangular shark teeth hanging cleanly below the gumline
            .texOffs(0, 50).addBox(-7.25F, 1.0F, -19.5F, 14.5F, 3.0F, 13.0F, new CubeDeformation(0.00F)),
            PartPose.offset(0.0F, 0.0F, 0.0F));

        // Sleek, gently sloped overhanging Megalodon conical snout (classic apex shark silhouette!)
        head.addOrReplaceChild("snout", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-8.5F, -5.0F, -10.0F, 17.0F, 7.0F, 11.0F, new CubeDeformation(0.00F))
            .texOffs(132, 22).addBox(-6.0F, -3.5F, -15.0F, 12.0F, 5.0F, 6.0F, new CubeDeformation(0.00F)),
            PartPose.offsetAndRotation(0.0F, -3.5F, -12.5F, 0.14F, 0.0F, 0.0F));

        // Tucked muscular underbite lower shark jaw + interlocking inner lower teeth
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(60, 50).addBox(-7.5F, 0.0F, -16.0F, 15.0F, 5.0F, 16.0F, new CubeDeformation(0.00F))
            .texOffs(132, 40).addBox(-5.5F, 0.5F, -20.0F, 11.0F, 4.0F, 5.0F, new CubeDeformation(0.00F))
            // Lower teeth tucked slightly inside upper teeth (13.5 < 14.5) -> zero clipping!
            .texOffs(0, 72).addBox(-6.75F, -2.5F, -18.5F, 13.5F, 3.0F, 13.0F, new CubeDeformation(0.00F)),
            PartPose.offsetAndRotation(0.0F, 2.5F, -2.0F, 0.08F, 0.0F, 0.0F));

        entire_head.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
