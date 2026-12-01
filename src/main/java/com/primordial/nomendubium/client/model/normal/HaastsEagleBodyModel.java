package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class HaastsEagleBodyModel extends ChimeraBodyModel {
    private final ModelPart lWing, lWingOuter, rWing, rWingOuter;

    public HaastsEagleBodyModel(ModelPart root) {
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
        float idle = Mth.sin(ageInTicks * 0.08F) * 0.03F * ground;

        // Ground posture: regal folded eagle wings tucked cleanly against the flanks!
        float foldedInnerZ = -1.28F + idle;
        float foldedInnerY = 0.92F;
        float foldedOuterZ = 0.25F;
        float foldedOuterY = 0.45F;

        // Airborne posture: colossal soaring eagle wings with powerful deep wingbeats!
        float flapPhase = ageInTicks * 0.40F;
        float soarInnerZ = Mth.sin(flapPhase) * 0.42F - 0.06F;
        float soarInnerY = 0.06F;
        float soarOuterZ = Mth.sin(flapPhase - 0.60F) * 0.34F;
        float soarOuterY = 0.14F;

        this.lWing.zRot = Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.lWing.yRot = Mth.lerp(flight, foldedInnerY, soarInnerY);
        this.lWingOuter.zRot = Mth.lerp(flight, foldedOuterZ, soarOuterZ);
        this.lWingOuter.yRot = Mth.lerp(flight, foldedOuterY, soarOuterY);

        this.rWing.zRot = -Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.rWing.yRot = -Mth.lerp(flight, foldedInnerY, soarInnerY);
        this.rWingOuter.zRot = -Mth.lerp(flight, foldedOuterZ, soarOuterZ);
        this.rWingOuter.yRot = -Mth.lerp(flight, foldedOuterY, soarOuterY);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-9.00F, -16.00F, -15.00F, 18.00F, 16.00F, 30.00F, new CubeDeformation(0.00F))
            .texOffs(97, 0).addBox(-7.00F, 0.00F, -12.00F, 14.00F, 4.00F, 22.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -22.0F, 0.0F, -0.14F, 0.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(170, 0).addBox(-3.00F, -2.00F, -3.50F, 6.00F, 13.00F, 7.00F, new CubeDeformation(0.00F)), PartPose.offset(-6.0F, -24.0F, 6.0F));
        PartDefinition L_calf = L_leg.addOrReplaceChild("L_calf", CubeListBuilder.create()
            .texOffs(197, 0).addBox(-2.00F, -1.00F, -2.00F, 4.00F, 12.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 10.5F, 1.5F));
        PartDefinition L_foot = L_calf.addOrReplaceChild("L_foot", CubeListBuilder.create()
            .texOffs(214, 0).addBox(-3.50F, 0.00F, -6.50F, 7.00F, 2.50F, 9.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 11.0F, -1.0F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(170, 0).mirror().addBox(-3.00F, -2.00F, -3.50F, 6.00F, 13.00F, 7.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.0F, -24.0F, 6.0F));
        PartDefinition R_calf = R_leg.addOrReplaceChild("R_calf", CubeListBuilder.create()
            .texOffs(197, 0).mirror().addBox(-2.00F, -1.00F, -2.00F, 4.00F, 12.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 10.5F, 1.5F));
        PartDefinition R_foot = R_calf.addOrReplaceChild("R_foot", CubeListBuilder.create()
            .texOffs(214, 0).mirror().addBox(-3.50F, 0.00F, -6.50F, 7.00F, 2.50F, 9.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 11.0F, -1.0F));
        PartDefinition L_wing = body.addOrReplaceChild("L_wing", CubeListBuilder.create()
            .texOffs(0, 47).addBox(-24.00F, -2.50F, -3.00F, 24.00F, 5.00F, 6.00F, new CubeDeformation(0.00F))
            .texOffs(61, 47).addBox(-24.00F, 0.00F, 0.00F, 24.00F, 0.00F, 20.00F, new CubeDeformation(0.00F)), PartPose.offset(-9.0F, -34.0F, -7.0F));
        PartDefinition L_wing_outer = L_wing.addOrReplaceChild("L_wing_outer", CubeListBuilder.create()
            .texOffs(150, 47).addBox(-28.00F, -2.00F, -2.00F, 28.00F, 4.00F, 4.00F, new CubeDeformation(0.00F))
            .texOffs(0, 68).addBox(-28.00F, 0.00F, 0.00F, 28.00F, 0.00F, 20.00F, new CubeDeformation(0.00F)), PartPose.offset(-23.0F, 0.0F, 0.0F));
        PartDefinition R_wing = body.addOrReplaceChild("R_wing", CubeListBuilder.create()
            .texOffs(0, 47).mirror().addBox(0.00F, -2.50F, -3.00F, 24.00F, 5.00F, 6.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(61, 47).mirror().addBox(0.00F, 0.00F, 0.00F, 24.00F, 0.00F, 20.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(9.0F, -34.0F, -7.0F));
        PartDefinition R_wing_outer = R_wing.addOrReplaceChild("R_wing_outer", CubeListBuilder.create()
            .texOffs(150, 47).mirror().addBox(0.00F, -2.00F, -2.00F, 28.00F, 4.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 68).mirror().addBox(0.00F, 0.00F, 0.00F, 28.00F, 0.00F, 20.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(23.0F, 0.0F, 0.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, -15.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -29.0F, 15.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -39.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
