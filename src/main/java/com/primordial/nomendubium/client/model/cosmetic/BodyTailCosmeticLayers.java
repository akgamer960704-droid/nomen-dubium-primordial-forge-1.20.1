package com.primordial.nomendubium.client.model.cosmetic;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class BodyTailCosmeticLayers {
    private BodyTailCosmeticLayers() {}

    public static LayerDefinition createStegosaurusPlatesLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.20F, -16.00F, -18.00F, 0.00F, 17.00F, 36.00F, new CubeDeformation(0.00F))
            .texOffs(0, 54).addBox(3.20F, -16.00F, -18.00F, 0.00F, 17.00F, 36.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createMegalodonFinLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.50F, -9.00F, -7.00F, 3.00F, 10.00F, 15.00F, new CubeDeformation(0.00F))
            .texOffs(37, 0).addBox(0.00F, -23.00F, -7.00F, 0.00F, 24.00F, 20.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createSpinosaurusSailLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.00F, -23.00F, -19.00F, 0.00F, 24.00F, 38.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createShaggyManeLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-11.50F, -2.00F, -17.00F, 23.00F, 12.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(0, 27).addBox(-9.00F, -5.00F, -15.00F, 18.00F, 4.00F, 12.00F, new CubeDeformation(0.00F))
            .texOffs(61, 27).addBox(-11.70F, 9.50F, -17.00F, 0.00F, 8.00F, 14.00F, new CubeDeformation(0.00F))
            .texOffs(90, 27).addBox(11.70F, 9.50F, -17.00F, 0.00F, 8.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 1.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createAnkylosaurSpikesLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create(), PartPose.offset(0.0F, 3.0F, 0.0F));
        PartDefinition L_flank = cosmetic.addOrReplaceChild("L_flank", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.00F, -1.00F, -14.00F, 4.00F, 6.00F, 28.00F, new CubeDeformation(0.00F)), PartPose.offset(-10.0F, 0.0F, 0.0F));
        PartDefinition L_sp1 = L_flank.addOrReplaceChild("L_sp1", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-10.00F, -1.50F, -1.50F, 11.00F, 3.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-1.5F, 1.5F, -10.0F, 0.0F, -0.35F, 0.18F));
        PartDefinition L_sp2 = L_flank.addOrReplaceChild("L_sp2", CubeListBuilder.create()
            .texOffs(94, 0).addBox(-8.00F, -1.25F, -1.25F, 9.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-1.5F, 1.5F, 0.0F, 0.0F, -0.22F, 0.14F));
        PartDefinition L_sp3 = L_flank.addOrReplaceChild("L_sp3", CubeListBuilder.create()
            .texOffs(94, 0).addBox(-8.00F, -1.25F, -1.25F, 9.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-1.5F, 1.5F, 10.0F, 0.0F, -0.15F, 0.10F));
        PartDefinition R_flank = cosmetic.addOrReplaceChild("R_flank", CubeListBuilder.create()
            .texOffs(0, 0).mirror().addBox(-2.00F, -1.00F, -14.00F, 4.00F, 6.00F, 28.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(10.0F, 0.0F, 0.0F));
        PartDefinition R_sp1 = R_flank.addOrReplaceChild("R_sp1", CubeListBuilder.create()
            .texOffs(65, 0).mirror().addBox(-1.00F, -1.50F, -1.50F, 11.00F, 3.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(1.5F, 1.5F, -10.0F, 0.0F, 0.35F, -0.18F));
        PartDefinition R_sp2 = R_flank.addOrReplaceChild("R_sp2", CubeListBuilder.create()
            .texOffs(94, 0).mirror().addBox(-1.00F, -1.25F, -1.25F, 9.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(1.5F, 1.5F, 0.0F, 0.0F, 0.22F, -0.14F));
        PartDefinition R_sp3 = R_flank.addOrReplaceChild("R_sp3", CubeListBuilder.create()
            .texOffs(94, 0).mirror().addBox(-1.00F, -1.25F, -1.25F, 9.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(1.5F, 1.5F, 10.0F, 0.0F, 0.15F, -0.10F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createThagomizerSpikesLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create()
            .texOffs(70, 0).addBox(-3.50F, -3.50F, 14.00F, 7.00F, 7.00F, 12.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition L_thag1 = cosmetic.addOrReplaceChild("L_thag1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-14.00F, -1.50F, -1.50F, 15.00F, 3.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-3.0F, -1.0F, 17.0F, 0.0F, 0.36F, 0.42F));
        PartDefinition R_thag1 = cosmetic.addOrReplaceChild("R_thag1", CubeListBuilder.create()
            .texOffs(0, 0).mirror().addBox(-1.00F, -1.50F, -1.50F, 15.00F, 3.00F, 3.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(3.0F, -1.0F, 17.0F, 0.0F, -0.36F, -0.42F));
        PartDefinition L_thag2 = cosmetic.addOrReplaceChild("L_thag2", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-12.00F, -1.25F, -1.25F, 13.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-2.5F, -1.0F, 23.0F, 0.0F, 0.46F, 0.35F));
        PartDefinition R_thag2 = cosmetic.addOrReplaceChild("R_thag2", CubeListBuilder.create()
            .texOffs(37, 0).mirror().addBox(-1.00F, -1.25F, -1.25F, 13.00F, 2.50F, 2.50F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(2.5F, -1.0F, 23.0F, 0.0F, -0.46F, -0.35F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
