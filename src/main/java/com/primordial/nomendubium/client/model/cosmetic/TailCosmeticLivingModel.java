package com.primordial.nomendubium.client.model.cosmetic;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class TailCosmeticLivingModel extends NomenDubiumEntityModel<ChimeraEntity> {
    private final ModelPart cosmetic;

    public TailCosmeticLivingModel(ModelPart root) {
        super(root);
        this.cosmetic = root.getChild("cosmetic");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        final float partial = ageInTicks - entity.tickCount;
        final float swim = ((PrimordialChimera) entity).ndPrimordial$getSwimAnimation(partial);
        final float move = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        final float wag = Mth.sin(ageInTicks * (0.14F + 0.16F * swim) + limbSwing * 0.65F);
        this.cosmetic.yRot += wag * (0.12F + 0.14F * move + 0.22F * swim);
    }
}
