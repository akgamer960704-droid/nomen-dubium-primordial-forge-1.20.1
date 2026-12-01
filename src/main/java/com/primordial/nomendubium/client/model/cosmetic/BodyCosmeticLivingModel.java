package com.primordial.nomendubium.client.model.cosmetic;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class BodyCosmeticLivingModel extends NomenDubiumEntityModel<ChimeraEntity> {
    private final ModelPart cosmetic;

    public BodyCosmeticLivingModel(ModelPart root) {
        super(root);
        this.cosmetic = root.getChild("cosmetic");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        final float movement = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        // Subtle breathing & stride sway locked cleanly onto moveToBack()
        this.cosmetic.y += Mth.sin(ageInTicks * 0.08F) * 0.12F;
        this.cosmetic.zRot += Mth.sin(limbSwing * 0.65F) * 0.035F * movement;
    }
}
