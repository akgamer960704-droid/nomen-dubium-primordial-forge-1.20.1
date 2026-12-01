package com.primordial.nomendubium.client.model.cosmetic;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class HeadCosmeticLayers {
    private HeadCosmeticLayers() {}

    public static LayerDefinition createTapejaraCrestLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.00F, -28.00F, -24.00F, 0.00F, 22.00F, 32.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createSabertoothFangsLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition L_fang = cosmetic.addOrReplaceChild("L_fang", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.00F, 0.00F, -1.50F, 2.00F, 8.50F, 3.00F, new CubeDeformation(0.00F))
            .texOffs(11, 0).addBox(-0.75F, 7.50F, -1.00F, 1.50F, 5.00F, 2.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-5.5F, 1.0F, -18.0F, 0.14F, 0.0F, 0.06F));
        PartDefinition R_fang = cosmetic.addOrReplaceChild("R_fang", CubeListBuilder.create()
            .texOffs(0, 0).mirror().addBox(-1.00F, 0.00F, -1.50F, 2.00F, 8.50F, 3.00F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(11, 0).mirror().addBox(-0.75F, 7.50F, -1.00F, 1.50F, 5.00F, 2.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(5.5F, 1.0F, -18.0F, 0.14F, 0.0F, -0.06F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createWoollyRhinoHornLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition horn_base = cosmetic.addOrReplaceChild("horn_base", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.25F, -14.00F, -3.00F, 4.50F, 15.00F, 6.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -6.0F, -20.0F, 0.38F, 0.0F, 0.0F));
        PartDefinition horn_tip = horn_base.addOrReplaceChild("horn_tip", CubeListBuilder.create()
            .texOffs(23, 0).addBox(-1.25F, -12.00F, -2.00F, 2.50F, 12.50F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, -0.32F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createTriceratopsFrillLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition frill = cosmetic.addOrReplaceChild("frill", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-15.50F, -18.00F, -1.50F, 31.00F, 21.00F, 3.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -5.0F, -5.0F, -0.38F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createMammothTusksLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition L_tusk = cosmetic.addOrReplaceChild("L_tusk", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.00F, -2.00F, -14.00F, 4.00F, 4.00F, 15.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-7.5F, 1.5F, -12.0F, -0.32F, 0.24F, 0.0F));
        PartDefinition L_tusk_mid = L_tusk.addOrReplaceChild("L_tusk_mid", CubeListBuilder.create()
            .texOffs(39, 0).addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.85F, -0.25F, 0.0F));
        PartDefinition L_tusk_tip = L_tusk_mid.addOrReplaceChild("L_tusk_tip", CubeListBuilder.create()
            .texOffs(74, 0).addBox(-1.00F, -1.00F, -10.00F, 2.00F, 2.00F, 11.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.72F, -0.30F, 0.0F));
        PartDefinition R_tusk = cosmetic.addOrReplaceChild("R_tusk", CubeListBuilder.create()
            .texOffs(0, 0).mirror().addBox(-2.00F, -2.00F, -14.00F, 4.00F, 4.00F, 15.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(7.5F, 1.5F, -12.0F, -0.32F, -0.24F, 0.0F));
        PartDefinition R_tusk_mid = R_tusk.addOrReplaceChild("R_tusk_mid", CubeListBuilder.create()
            .texOffs(39, 0).mirror().addBox(-1.50F, -1.50F, -13.00F, 3.00F, 3.00F, 14.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.85F, 0.25F, 0.0F));
        PartDefinition R_tusk_tip = R_tusk_mid.addOrReplaceChild("R_tusk_tip", CubeListBuilder.create()
            .texOffs(74, 0).mirror().addBox(-1.00F, -1.00F, -10.00F, 2.00F, 2.00F, 11.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.72F, 0.30F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createPrimalBrowHornsLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition L_horn = cosmetic.addOrReplaceChild("L_horn", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.00F, -8.50F, -2.00F, 4.00F, 9.00F, 4.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-6.5F, -7.5F, -10.0F, 0.25F, 0.0F, -0.68F));
        PartDefinition L_horn_tip = L_horn.addOrReplaceChild("L_horn_tip", CubeListBuilder.create()
            .texOffs(17, 0).addBox(-1.25F, -7.00F, -1.25F, 2.50F, 7.50F, 2.50F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(0.0F, -7.5F, 0.0F, -0.35F, 0.0F, 0.28F));
        PartDefinition R_horn = cosmetic.addOrReplaceChild("R_horn", CubeListBuilder.create()
            .texOffs(0, 0).mirror().addBox(-2.00F, -8.50F, -2.00F, 4.00F, 9.00F, 4.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(6.5F, -7.5F, -10.0F, 0.25F, 0.0F, 0.68F));
        PartDefinition R_horn_tip = R_horn.addOrReplaceChild("R_horn_tip", CubeListBuilder.create()
            .texOffs(17, 0).mirror().addBox(-1.25F, -7.00F, -1.25F, 2.50F, 7.50F, 2.50F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(0.0F, -7.5F, 0.0F, -0.35F, 0.0F, -0.28F));
        return LayerDefinition.create(mesh, 128, 128);
    }
    public static LayerDefinition createRaptorPlumeLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition cosmetic = root.addOrReplaceChild("cosmetic", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.00F, -18.00F, -15.00F, 0.00F, 12.00F, 22.00F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition L_plume = cosmetic.addOrReplaceChild("L_plume", CubeListBuilder.create()
            .texOffs(45, 0).addBox(0.00F, -6.00F, -10.00F, 0.00F, 8.00F, 14.00F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-7.0F, -2.0F, -2.0F, 0.0F, -0.35F, -0.25F));
        PartDefinition R_plume = cosmetic.addOrReplaceChild("R_plume", CubeListBuilder.create()
            .texOffs(45, 0).mirror().addBox(0.00F, -6.00F, -10.00F, 0.00F, 8.00F, 14.00F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(7.0F, -2.0F, -2.0F, 0.0F, 0.35F, 0.25F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
