package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class QuetzalcoatlusBodyModel extends ChimeraBodyModel {
    private final ModelPart lWing, lWingOuter, rWing, rWingOuter;

    public QuetzalcoatlusBodyModel(ModelPart root) {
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
        float move = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        float idleBreath = Mth.sin(ageInTicks * 0.08F) * 0.025F * ground;

        // Ground posture: balanced quadrupedal azhdarchid wing-walking stance
        // Inner arms angle cleanly down as fore-stilts; outer wing-fingers fold steeply UP and BACK behind shoulders
        float walkSwing = Mth.cos(limbSwing * 0.72F) * 0.25F * move;
        float foldedInnerZ = -1.24F + idleBreath;
        float foldedInnerY = 0.20F;
        float foldedOuterZ = 2.46F;
        float foldedOuterY = 0.82F;
        float foldedOuterX = -0.15F;

        // Airborne posture: majestic wide wingspan with natural slight backward sweep & smooth flapping
        float flapPhase = ageInTicks * 0.36F;
        float soarInnerZ = Mth.sin(flapPhase) * 0.36F - 0.05F;
        float soarInnerY = 0.10F;
        float soarOuterZ = Mth.sin(flapPhase - 0.65F) * 0.28F;
        float soarOuterY = 0.18F;
        float soarOuterX = 0.0F;

        // Mirror-symmetric rotations for Left and Right wings
        this.lWing.zRot = Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.lWing.yRot = Mth.lerp(flight, foldedInnerY, soarInnerY);
        this.lWing.xRot = walkSwing * ground;
        this.lWingOuter.zRot = Mth.lerp(flight, foldedOuterZ, soarOuterZ);
        this.lWingOuter.yRot = Mth.lerp(flight, foldedOuterY, soarOuterY);
        this.lWingOuter.xRot = Mth.lerp(flight, foldedOuterX, soarOuterX);

        this.rWing.zRot = -Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.rWing.yRot = -Mth.lerp(flight, foldedInnerY, soarInnerY);
        this.rWing.xRot = -walkSwing * ground;
        this.rWingOuter.zRot = -Mth.lerp(flight, foldedOuterZ, soarOuterZ);
        this.rWingOuter.yRot = -Mth.lerp(flight, foldedOuterY, soarOuterY);
        this.rWingOuter.xRot = Mth.lerp(flight, foldedOuterX, soarOuterX);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.0F, -16.0F, -15.0F, 16.0F, 16.0F, 30.0F, new CubeDeformation(0.00F))
            .texOffs(93, 0).addBox(-6.0F, 0.0F, -11.0F, 12.0F, 4.0F, 20.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -28.0F, 0.0F));

        PartDefinition lLeg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(158, 0).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 18.0F, 6.0F, new CubeDeformation(0.00F)), PartPose.offset(-6.0F, -30.0F, 9.0F));
        PartDefinition lCalf = lLeg.addOrReplaceChild("L_calf", CubeListBuilder.create()
            .texOffs(183, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 15.0F, 1.0F));
        lCalf.addOrReplaceChild("L_foot", CubeListBuilder.create()
            .texOffs(200, 0).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 13.0F, -1.0F));

        PartDefinition rLeg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(158, 0).mirror().addBox(-3.0F, -2.0F, -3.0F, 6.0F, 18.0F, 6.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.0F, -30.0F, 9.0F));
        PartDefinition rCalf = rLeg.addOrReplaceChild("R_calf", CubeListBuilder.create()
            .texOffs(183, 0).mirror().addBox(-2.0F, -1.0F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 15.0F, 1.0F));
        rCalf.addOrReplaceChild("R_foot", CubeListBuilder.create()
            .texOffs(200, 0).mirror().addBox(-3.0F, 0.0F, -6.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 13.0F, -1.0F));

        // Left & Right wings share the EXACT same mirrored UVs for guaranteed 100% left-right symmetry!
        // Membranes are 0.0F-height planes tucked flush into the wing spar (z=0.0F) with zero gap!
        PartDefinition lWing = body.addOrReplaceChild("L_wing", CubeListBuilder.create()
            .texOffs(0, 48).addBox(-26.0F, -2.5F, -3.0F, 26.0F, 5.0F, 6.0F, new CubeDeformation(0.00F))
            .texOffs(0, 62).addBox(-26.0F, 0.0F, 0.0F, 26.0F, 0.0F, 20.0F, new CubeDeformation(0.00F)), PartPose.offset(-8.0F, -38.0F, -9.0F));
        lWing.addOrReplaceChild("L_wing_outer", CubeListBuilder.create()
            .texOffs(0, 86).addBox(-32.0F, -2.0F, -2.0F, 32.0F, 4.0F, 4.0F, new CubeDeformation(0.00F))
            .texOffs(78, 48).addBox(-2.0F, -1.0F, -5.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.00F))
            .texOffs(0, 96).addBox(-32.0F, 0.0F, 0.0F, 32.0F, 0.0F, 20.0F, new CubeDeformation(0.00F)), PartPose.offset(-25.0F, 0.0F, 0.0F));

        PartDefinition rWing = body.addOrReplaceChild("R_wing", CubeListBuilder.create()
            .texOffs(0, 48).mirror().addBox(0.0F, -2.5F, -3.0F, 26.0F, 5.0F, 6.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 62).mirror().addBox(0.0F, 0.0F, 0.0F, 26.0F, 0.0F, 20.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(8.0F, -38.0F, -9.0F));
        rWing.addOrReplaceChild("R_wing_outer", CubeListBuilder.create()
            .texOffs(0, 86).mirror().addBox(0.0F, -2.0F, -2.0F, 32.0F, 4.0F, 4.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(78, 48).mirror().addBox(-1.0F, -1.0F, -5.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 96).mirror().addBox(0.0F, 0.0F, 0.0F, 32.0F, 0.0F, 20.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(25.0F, 0.0F, 0.0F));

        body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -38.0F, -14.0F));
        body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, 15.0F));
        body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -44.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
