package com.primordial.nomendubium.client.model.normal;

import com.primordial.nomendubium.common.PrimordialChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class DiplocaulusTailModel extends ChimeraTailModel {
    private final ModelPart tailPart, tipPart;

    public DiplocaulusTailModel(ModelPart root) {
        super(root, "tail_tip", 0.78F);
        this.tailPart = root.getChild("tail");
        this.tipPart = this.tailPart.getChild("tail_tip");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swim = ((PrimordialChimera) entity).ndPrimordial$getSwimAnimation(ageInTicks - entity.tickCount);
        float p = ageInTicks * (0.24F + 0.16F * swim) + limbSwing * 0.75F;
        float amp = 0.14F + 0.36F * swim;
        this.tailPart.yRot += Mth.sin(p) * amp;
        this.tipPart.yRot += Mth.sin(p - 0.95F) * amp * 1.45F;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.50F, -4.50F, 0.00F, 9.00F, 9.00F, 22.00F, new CubeDeformation(0.00F))
            .texOffs(63, 0).addBox(0.00F, -11.00F, 0.00F, 0.00F, 8.00F, 22.00F, new CubeDeformation(0.00F))
            .texOffs(0, 32).addBox(0.00F, 3.00F, 2.00F, 0.00F, 6.00F, 20.00F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(41, 32).addBox(-2.50F, -3.00F, 0.00F, 5.00F, 6.00F, 26.00F, new CubeDeformation(0.00F))
            .texOffs(0, 65).addBox(0.00F, -10.00F, 0.00F, 0.00F, 9.00F, 28.00F, new CubeDeformation(0.00F))
            .texOffs(57, 65).addBox(0.00F, 2.00F, 0.00F, 0.00F, 8.00F, 28.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 21.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
