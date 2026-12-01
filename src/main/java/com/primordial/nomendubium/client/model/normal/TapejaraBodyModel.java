package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class TapejaraBodyModel extends ChimeraBodyModel {
    private final ModelPart lWing, lWingOuter, rWing, rWingOuter;

    public TapejaraBodyModel(ModelPart root) {
        super(root, Gait.AVIAN,
            leg("L_leg", "L_calf", "L_foot", 0.0F, 0.9F),
            leg("R_leg", "R_calf", "R_foot", (float) Math.PI, 0.9F)
        );
        ModelPart body = root.getChild("body");
        this.lWing = body.getChild("L_wing");
        this.lWingOuter = this.lWing.getChild("L_wing_outer");
        this.rWing = body.getChild("R_wing");
        this.rWingOuter = this.rWing.getChild("R_wing_outer");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float partial = ageInTicks - entity.tickCount;
        float flight = Mth.clamp(((PrimordialChimera) entity).ndPrimordial$getFlightAnimation(partial), 0.0F, 1.0F);
        float ground = 1.0F - flight;
        float walkSwing = Mth.cos(limbSwing * 0.72F) * 0.25F * Mth.clamp(limbSwingAmount, 0.0F, 1.0F);

        float foldedInnerZ = -1.24F;
        float foldedInnerY = 0.20F;
        float foldedOuterZ = 2.46F;
        float foldedOuterY = 0.80F;
        float foldedOuterX = -0.15F;

        // Zippier, faster wingbeats than Quetzalcoatlus!
        float flapPhase = ageInTicks * 0.48F;
        float soarInnerZ = Mth.sin(flapPhase) * 0.40F - 0.04F;
        float soarInnerY = 0.08F;
        float soarOuterZ = Mth.sin(flapPhase - 0.55F) * 0.32F;
        float soarOuterY = 0.16F;

        this.lWing.zRot = Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.lWing.yRot = Mth.lerp(flight, foldedInnerY, soarInnerY);
        this.lWing.xRot = walkSwing * ground;
        this.lWingOuter.zRot = Mth.lerp(flight, foldedOuterZ, soarOuterZ);
        this.lWingOuter.yRot = Mth.lerp(flight, foldedOuterY, soarOuterY);
        this.lWingOuter.xRot = Mth.lerp(flight, foldedOuterX, 0.0F);

        this.rWing.zRot = -Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.rWing.yRot = -Mth.lerp(flight, foldedInnerY, soarInnerY);
        this.rWing.xRot = -walkSwing * ground;
        this.rWingOuter.zRot = -Mth.lerp(flight, foldedOuterZ, soarOuterZ);
        this.rWingOuter.yRot = -Mth.lerp(flight, foldedOuterY, soarOuterY);
        this.rWingOuter.xRot = Mth.lerp(flight, foldedOuterX, 0.0F);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6.50F, -13.00F, -12.00F, 13.00F, 13.00F, 24.00F, new CubeDeformation(0.00F))
            .texOffs(75, 0).addBox(-5.00F, 0.00F, -9.00F, 10.00F, 3.00F, 16.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -22.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(128, 0).addBox(-2.00F, -1.00F, -2.00F, 4.00F, 13.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offset(-4.5F, -23.0F, 7.0F));
        PartDefinition L_calf = L_leg.addOrReplaceChild("L_calf", CubeListBuilder.create()
            .texOffs(145, 0).addBox(-1.50F, -1.00F, -1.50F, 3.00F, 11.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 11.0F, 0.5F));
        PartDefinition L_foot = L_calf.addOrReplaceChild("L_foot", CubeListBuilder.create()
            .texOffs(158, 0).addBox(-2.50F, 0.00F, -4.50F, 5.00F, 2.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 9.5F, -0.5F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(128, 0).mirror().addBox(-2.00F, -1.00F, -2.00F, 4.00F, 13.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(4.5F, -23.0F, 7.0F));
        PartDefinition R_calf = R_leg.addOrReplaceChild("R_calf", CubeListBuilder.create()
            .texOffs(145, 0).mirror().addBox(-1.50F, -1.00F, -1.50F, 3.00F, 11.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 11.0F, 0.5F));
        PartDefinition R_foot = R_calf.addOrReplaceChild("R_foot", CubeListBuilder.create()
            .texOffs(158, 0).mirror().addBox(-2.50F, 0.00F, -4.50F, 5.00F, 2.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 9.5F, -0.5F));
        PartDefinition L_wing = body.addOrReplaceChild("L_wing", CubeListBuilder.create()
            .texOffs(181, 0).addBox(-20.00F, -2.00F, -2.50F, 20.00F, 4.00F, 5.00F, new CubeDeformation(0.00F))
            .texOffs(0, 38).addBox(-20.00F, 0.00F, 0.00F, 20.00F, 0.00F, 16.00F, new CubeDeformation(0.00F)), PartPose.offset(-6.5F, -30.0F, -7.0F));
        PartDefinition L_wing_outer = L_wing.addOrReplaceChild("L_wing_outer", CubeListBuilder.create()
            .texOffs(73, 38).addBox(-25.00F, -1.50F, -1.50F, 25.00F, 3.00F, 3.00F, new CubeDeformation(0.00F))
            .texOffs(130, 38).addBox(-25.00F, 0.00F, 0.00F, 25.00F, 0.00F, 16.00F, new CubeDeformation(0.00F)), PartPose.offset(-19.0F, 0.0F, 0.0F));
        PartDefinition R_wing = body.addOrReplaceChild("R_wing", CubeListBuilder.create()
            .texOffs(181, 0).mirror().addBox(0.00F, -2.00F, -2.50F, 20.00F, 4.00F, 5.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 38).mirror().addBox(0.00F, 0.00F, 0.00F, 20.00F, 0.00F, 16.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.5F, -30.0F, -7.0F));
        PartDefinition R_wing_outer = R_wing.addOrReplaceChild("R_wing_outer", CubeListBuilder.create()
            .texOffs(73, 38).mirror().addBox(0.00F, -1.50F, -1.50F, 25.00F, 3.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(130, 38).mirror().addBox(0.00F, 0.00F, 0.00F, 25.00F, 0.00F, 16.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(19.0F, 0.0F, 0.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -30.0F, -12.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -27.0F, 12.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -35.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
