package com.primordial.nomendubium.client.model.cosmetic;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class HeadCosmeticLivingModel extends NomenDubiumEntityModel<ChimeraEntity> {
    private final ModelPart cosmetic;

    public HeadCosmeticLivingModel(ModelPart root) {
        super(root);
        this.cosmetic = root.getChild("cosmetic");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        final float partialTick = ageInTicks - entity.tickCount;
        final float sitRaw = Mth.clamp(entity.getSitAnimation(partialTick), 0.0F, 1.0F);
        final float sit = sitRaw * sitRaw * (3.0F - 2.0F * sitRaw);
        final float movement = Mth.clamp(limbSwingAmount, 0.0F, 1.0F) * (1.0F - sit);
        final float yaw = Mth.clamp(netHeadYaw, -50.0F, 50.0F) * Mth.DEG_TO_RAD;
        final float pitch = Mth.clamp(headPitch, -35.0F, 35.0F) * Mth.DEG_TO_RAD;

        this.cosmetic.yRot += yaw * 0.65F;
        this.cosmetic.xRot += pitch * 0.55F;
        this.cosmetic.xRot += Mth.sin(ageInTicks * 0.075F) * 0.018F;
        this.cosmetic.zRot += Mth.sin(ageInTicks * 0.055F) * 0.012F;
        this.cosmetic.xRot += Mth.cos(limbSwing * 1.2F) * 0.035F * movement;
        this.cosmetic.xRot += 0.10F * sit;
        this.cosmetic.yRot += Mth.sin(ageInTicks * 0.035F) * 0.025F * sit;
    }
}
