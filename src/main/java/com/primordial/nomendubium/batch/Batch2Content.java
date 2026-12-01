package com.primordial.nomendubium.batch;

import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.model.normal.BrachiosaurusBodyModel;
import com.primordial.nomendubium.client.model.normal.BrachiosaurusHeadModel;
import com.primordial.nomendubium.client.model.normal.BrachiosaurusNeckHeadModel;
import com.primordial.nomendubium.client.model.normal.BrachiosaurusNeckedBodyModel;
import com.primordial.nomendubium.client.model.normal.BrachiosaurusTailModel;
import com.primordial.nomendubium.client.model.normal.DeinosuchusBodyModel;
import com.primordial.nomendubium.client.model.normal.DeinosuchusHeadModel;
import com.primordial.nomendubium.client.model.normal.DeinosuchusTailModel;
import com.primordial.nomendubium.client.model.normal.DiplocaulusBodyModel;
import com.primordial.nomendubium.client.model.normal.DiplocaulusHeadModel;
import com.primordial.nomendubium.client.model.normal.DiplocaulusTailModel;
import com.primordial.nomendubium.client.model.skeleton.BrachiosaurusNeckSkullModel;
import com.primordial.nomendubium.client.model.skeleton.BrachiosaurusNeckedSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.BrachiosaurusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.BrachiosaurusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.BrachiosaurusTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.DeinosuchusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.DeinosuchusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.DeinosuchusTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.DiplocaulusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.DiplocaulusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.DiplocaulusTailFossilModel;
import com.primordial.nomendubium.common.AbilityFlag;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.registry.PrimordialItems;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public final class Batch2Content {

    public static RegistryObject<Item> BRACHIOSAURUS_BODY_FOSSIL;
    public static RegistryObject<Item> BRACHIOSAURUS_NECKED_BODY_FOSSIL;
    public static RegistryObject<Item> BRACHIOSAURUS_NECK_HEAD_FOSSIL;
    public static RegistryObject<Item> BRACHIOSAURUS_HEAD_FOSSIL;
    public static RegistryObject<Item> BRACHIOSAURUS_TAIL_FOSSIL;

    public static RegistryObject<Item> DIPLOCAULUS_HEAD_FOSSIL;
    public static RegistryObject<Item> DIPLOCAULUS_BODY_FOSSIL;
    public static RegistryObject<Item> DIPLOCAULUS_TAIL_FOSSIL;

    public static RegistryObject<Item> DEINOSUCHUS_HEAD_FOSSIL;
    public static RegistryObject<Item> DEINOSUCHUS_BODY_FOSSIL;
    public static RegistryObject<Item> DEINOSUCHUS_TAIL_FOSSIL;

    public static void registerCommon() {
        // --- Brachiosaurus (Set A & Set B w/ 1.38x Dynamic Scaling + 1 Shared Tail) ---
        BRACHIOSAURUS_NECK_HEAD_FOSSIL   = PrimordialItems.registerFossilItem("brachiosaurus_neck_head_fossil", "brachiosaurus_neck_head");
        BRACHIOSAURUS_BODY_FOSSIL        = PrimordialItems.registerFossilItem("brachiosaurus_body_fossil", "brachiosaurus_body");
        BRACHIOSAURUS_HEAD_FOSSIL        = PrimordialItems.registerFossilItem("brachiosaurus_head_fossil", "brachiosaurus_head");
        BRACHIOSAURUS_NECKED_BODY_FOSSIL = PrimordialItems.registerFossilItem("brachiosaurus_necked_body_fossil", "brachiosaurus_necked_body");
        BRACHIOSAURUS_TAIL_FOSSIL        = PrimordialItems.registerFossilItem("brachiosaurus_tail_fossil", "brachiosaurus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "brachiosaurus_body", ChimeraPartCategory.BODY, SkeletonPartType.HULKING_BODY,
            "brachiosaurus_body", "brachiosaurus_skeleton", () -> BRACHIOSAURUS_BODY_FOSSIL.get()
        ).connections(-48.0F, -23.0F, -36.0F, 24.0F, -57.0F, -4.0F)
         .bounds(-1.35D, 0.001D, -1.65D, 1.35D, 3.65D, 1.65D)
         .attachmentScale(1.38F)
         .bodyStats(0.22D, 11.0D, 0.95D, 0.45D, 2.0F)
         .flags(AbilityFlag.TRAMPLE, AbilityFlag.CANOPY_CLEAR).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "brachiosaurus_necked_body", ChimeraPartCategory.BODY, SkeletonPartType.HULKING_BODY,
            "brachiosaurus_necked_body", "brachiosaurus_necked_skeleton", () -> BRACHIOSAURUS_NECKED_BODY_FOSSIL.get()
        ).connections(-89.05F, -36.20F, -36.0F, 24.0F, -57.0F, -4.0F)
         .bounds(-1.35D, 0.001D, -1.85D, 1.35D, 4.40D, 1.65D)
         .attachmentScale(1.38F)
         .bodyStats(0.22D, 11.0D, 0.95D, 0.45D, 2.0F)
         .flags(AbilityFlag.TRAMPLE, AbilityFlag.CANOPY_CLEAR).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "brachiosaurus_neck_head", ChimeraPartCategory.HEAD, SkeletonPartType.SNARLED_HEAD,
            "brachiosaurus_neck_head", "brachiosaurus_neck_skull", () -> BRACHIOSAURUS_NECK_HEAD_FOSSIL.get()
        ).bounds(-0.55D, -0.25D, 0.0D, 0.55D, 2.85D, 1.80D)
         .headStats(11.5D, 1.0D, 4.0D, 1.4D, 18)
         .flags(AbilityFlag.CANOPY_SLAM).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "brachiosaurus_head", ChimeraPartCategory.HEAD, SkeletonPartType.SNORTING_HEAD,
            "brachiosaurus_head", "brachiosaurus_skull", () -> BRACHIOSAURUS_HEAD_FOSSIL.get()
        ).bounds(-0.45D, -0.50D, 0.0D, 0.45D, 0.85D, 1.35D)
         .headStats(11.0D, 0.9D, 3.6D, 1.2D, 16)
         .flags(AbilityFlag.CANOPY_SLAM).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "brachiosaurus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.CLUBBED_TAIL,
            "brachiosaurus_tail", "brachiosaurus_tail_fossil", () -> BRACHIOSAURUS_TAIL_FOSSIL.get()
        ).bounds(-0.50D, -0.55D, -3.45D, 0.50D, 0.55D, 0.0D)
         .tailStats(2.0D, 1.0D)
         .flags(AbilityFlag.TAIL_KNOCKBACK).build());

        // --- Giant Diplocaulus (Upscaled Amphibious Swamp Leviathan) ---
        DIPLOCAULUS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("diplocaulus_head_fossil", "diplocaulus_head");
        DIPLOCAULUS_BODY_FOSSIL = PrimordialItems.registerFossilItem("diplocaulus_body_fossil", "diplocaulus_body");
        DIPLOCAULUS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("diplocaulus_tail_fossil", "diplocaulus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "diplocaulus_body", ChimeraPartCategory.BODY, SkeletonPartType.SHELLED_BODY,
            "diplocaulus_body", "diplocaulus_skeleton", () -> DIPLOCAULUS_BODY_FOSSIL.get()
        ).connections(-14.0F, -20.0F, -14.0F, 20.0F, -22.0F, 0.0F)
         .bounds(-1.25D, 0.001D, -1.35D, 1.25D, 1.55D, 1.35D)
         .bodyStats(0.24D, 7.0D, 0.55D, 0.50D, 1.0F)
         .flags(AbilityFlag.AQUATIC_BREATHER, AbilityFlag.SWIM_FAST).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "diplocaulus_head", ChimeraPartCategory.HEAD, SkeletonPartType.SHIELDED_HEAD,
            "diplocaulus_head", "diplocaulus_skull", () -> DIPLOCAULUS_HEAD_FOSSIL.get()
        ).bounds(-1.55D, -0.45D, -0.45D, 1.55D, 0.45D, 1.65D)
         .headStats(10.5D, 1.1D, 3.4D, 1.85D, 16)
         .flags(AbilityFlag.BOOMERANG_SWEEP).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "diplocaulus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.FAN_TAIL,
            "diplocaulus_tail", "diplocaulus_tail_fossil", () -> DIPLOCAULUS_TAIL_FOSSIL.get()
        ).bounds(-0.35D, -0.65D, -3.10D, 0.35D, 0.65D, 0.0D)
         .tailStats(1.0D, 0.2D)
         .flags(AbilityFlag.SWIM_BOOST).build());

        // --- Deinosuchus (Semi-Aquatic Armored Super-Crocodilian) ---
        DEINOSUCHUS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("deinosuchus_head_fossil", "deinosuchus_head");
        DEINOSUCHUS_BODY_FOSSIL = PrimordialItems.registerFossilItem("deinosuchus_body_fossil", "deinosuchus_body");
        DEINOSUCHUS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("deinosuchus_tail_fossil", "deinosuchus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "deinosuchus_body", ChimeraPartCategory.BODY, SkeletonPartType.SHELLED_BODY,
            "deinosuchus_body", "deinosuchus_skeleton", () -> DEINOSUCHUS_BODY_FOSSIL.get()
        ).connections(-14.0F, -22.0F, -14.0F, 22.0F, -23.0F, 0.0F)
         .bounds(-1.25D, 0.001D, -1.50D, 1.25D, 1.65D, 1.50D)
         .bodyStats(0.22D, 11.0D, 0.85D, 0.44D, 1.0F)
         .flags(AbilityFlag.AQUATIC_BREATHER, AbilityFlag.SWIM_FAST).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "deinosuchus_head", ChimeraPartCategory.HEAD, SkeletonPartType.CRUNCHING_HEAD,
            "deinosuchus_head", "deinosuchus_skull", () -> DEINOSUCHUS_HEAD_FOSSIL.get()
        ).bounds(-0.65D, -0.55D, 0.0D, 0.65D, 0.65D, 2.75D)
         .headStats(13.5D, 0.5D, 3.4D, 1.05D, 16)
         .flags(AbilityFlag.SLOW_CLAMP).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "deinosuchus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.SPIKED_TAIL,
            "deinosuchus_tail", "deinosuchus_tail_fossil", () -> DEINOSUCHUS_TAIL_FOSSIL.get()
        ).bounds(-0.55D, -0.55D, -3.10D, 0.55D, 0.80D, 0.0D)
         .tailStats(2.0D, 0.9D)
         .flags(AbilityFlag.SWIM_BOOST, AbilityFlag.TAIL_KNOCKBACK).build());
    }

    public static void registerClient() {
        ModelLayerLocation brBody   = PrimordialClientRegistry.registerLayer("chimera/brachiosaurus_body", BrachiosaurusBodyModel::createLayer);
        ModelLayerLocation brNBody  = PrimordialClientRegistry.registerLayer("chimera/brachiosaurus_necked_body", BrachiosaurusNeckedBodyModel::createLayer);
        ModelLayerLocation brNHead  = PrimordialClientRegistry.registerLayer("chimera/brachiosaurus_neck_head", BrachiosaurusNeckHeadModel::createLayer);
        ModelLayerLocation brHead   = PrimordialClientRegistry.registerLayer("chimera/brachiosaurus_head", BrachiosaurusHeadModel::createLayer);
        ModelLayerLocation brTail   = PrimordialClientRegistry.registerLayer("chimera/brachiosaurus_tail", BrachiosaurusTailModel::createLayer);

        ModelLayerLocation dpBody   = PrimordialClientRegistry.registerLayer("chimera/diplocaulus_body", DiplocaulusBodyModel::createLayer);
        ModelLayerLocation dpHead   = PrimordialClientRegistry.registerLayer("chimera/diplocaulus_head", DiplocaulusHeadModel::createLayer);
        ModelLayerLocation dpTail   = PrimordialClientRegistry.registerLayer("chimera/diplocaulus_tail", DiplocaulusTailModel::createLayer);

        ModelLayerLocation dnBody   = PrimordialClientRegistry.registerLayer("chimera/deinosuchus_body", DeinosuchusBodyModel::createLayer);
        ModelLayerLocation dnHead   = PrimordialClientRegistry.registerLayer("chimera/deinosuchus_head", DeinosuchusHeadModel::createLayer);
        ModelLayerLocation dnTail   = PrimordialClientRegistry.registerLayer("chimera/deinosuchus_tail", DeinosuchusTailModel::createLayer);

        ModelLayerLocation brSBody  = PrimordialClientRegistry.registerLayer("skeleton/brachiosaurus_body", BrachiosaurusSkeletonBodyModel::createLayer);
        ModelLayerLocation brSNBody = PrimordialClientRegistry.registerLayer("skeleton/brachiosaurus_necked_body", BrachiosaurusNeckedSkeletonBodyModel::createLayer);
        ModelLayerLocation brSNHead = PrimordialClientRegistry.registerLayer("skeleton/brachiosaurus_neck_head", BrachiosaurusNeckSkullModel::createLayer);
        ModelLayerLocation brSHead  = PrimordialClientRegistry.registerLayer("skeleton/brachiosaurus_head", BrachiosaurusSkullModel::createLayer);
        ModelLayerLocation brSTail  = PrimordialClientRegistry.registerLayer("skeleton/brachiosaurus_tail", BrachiosaurusTailFossilModel::createLayer);

        ModelLayerLocation dpSBody  = PrimordialClientRegistry.registerLayer("skeleton/diplocaulus_body", DiplocaulusSkeletonBodyModel::createLayer);
        ModelLayerLocation dpSHead  = PrimordialClientRegistry.registerLayer("skeleton/diplocaulus_head", DiplocaulusSkullModel::createLayer);
        ModelLayerLocation dpSTail  = PrimordialClientRegistry.registerLayer("skeleton/diplocaulus_tail", DiplocaulusTailFossilModel::createLayer);

        ModelLayerLocation dnSBody  = PrimordialClientRegistry.registerLayer("skeleton/deinosuchus_body", DeinosuchusSkeletonBodyModel::createLayer);
        ModelLayerLocation dnSHead  = PrimordialClientRegistry.registerLayer("skeleton/deinosuchus_head", DeinosuchusSkullModel::createLayer);
        ModelLayerLocation dnSTail  = PrimordialClientRegistry.registerLayer("skeleton/deinosuchus_tail", DeinosuchusTailFossilModel::createLayer);

        PrimordialClientRegistry.registerBodyModel("brachiosaurus_body", ctx -> new BrachiosaurusBodyModel(ctx.bakeLayer(brBody)));
        PrimordialClientRegistry.registerBodyModel("brachiosaurus_necked_body", ctx -> new BrachiosaurusNeckedBodyModel(ctx.bakeLayer(brNBody)));
        PrimordialClientRegistry.registerHeadModel("brachiosaurus_neck_head", ctx -> new BrachiosaurusNeckHeadModel(ctx.bakeLayer(brNHead)));
        PrimordialClientRegistry.registerHeadModel("brachiosaurus_head", ctx -> new BrachiosaurusHeadModel(ctx.bakeLayer(brHead)));
        PrimordialClientRegistry.registerTailModel("brachiosaurus_tail", ctx -> new BrachiosaurusTailModel(ctx.bakeLayer(brTail)));

        PrimordialClientRegistry.registerBodyModel("diplocaulus_body", ctx -> new DiplocaulusBodyModel(ctx.bakeLayer(dpBody)));
        PrimordialClientRegistry.registerHeadModel("diplocaulus_head", ctx -> new DiplocaulusHeadModel(ctx.bakeLayer(dpHead)));
        PrimordialClientRegistry.registerTailModel("diplocaulus_tail", ctx -> new DiplocaulusTailModel(ctx.bakeLayer(dpTail)));

        PrimordialClientRegistry.registerBodyModel("deinosuchus_body", ctx -> new DeinosuchusBodyModel(ctx.bakeLayer(dnBody)));
        PrimordialClientRegistry.registerHeadModel("deinosuchus_head", ctx -> new DeinosuchusHeadModel(ctx.bakeLayer(dnHead)));
        PrimordialClientRegistry.registerTailModel("deinosuchus_tail", ctx -> new DeinosuchusTailModel(ctx.bakeLayer(dnTail)));

        PrimordialClientRegistry.registerSkeletonModel("brachiosaurus_body", ctx -> new BrachiosaurusSkeletonBodyModel(ctx.bakeLayer(brSBody)));
        PrimordialClientRegistry.registerSkeletonModel("brachiosaurus_necked_body", ctx -> new BrachiosaurusNeckedSkeletonBodyModel(ctx.bakeLayer(brSNBody)));
        PrimordialClientRegistry.registerSkeletonModel("brachiosaurus_neck_head", ctx -> new BrachiosaurusNeckSkullModel(ctx.bakeLayer(brSNHead)));
        PrimordialClientRegistry.registerSkeletonModel("brachiosaurus_head", ctx -> new BrachiosaurusSkullModel(ctx.bakeLayer(brSHead)));
        PrimordialClientRegistry.registerSkeletonModel("brachiosaurus_tail", ctx -> new BrachiosaurusTailFossilModel(ctx.bakeLayer(brSTail)));

        PrimordialClientRegistry.registerSkeletonModel("diplocaulus_body", ctx -> new DiplocaulusSkeletonBodyModel(ctx.bakeLayer(dpSBody)));
        PrimordialClientRegistry.registerSkeletonModel("diplocaulus_head", ctx -> new DiplocaulusSkullModel(ctx.bakeLayer(dpSHead)));
        PrimordialClientRegistry.registerSkeletonModel("diplocaulus_tail", ctx -> new DiplocaulusTailFossilModel(ctx.bakeLayer(dpSTail)));

        PrimordialClientRegistry.registerSkeletonModel("deinosuchus_body", ctx -> new DeinosuchusSkeletonBodyModel(ctx.bakeLayer(dnSBody)));
        PrimordialClientRegistry.registerSkeletonModel("deinosuchus_head", ctx -> new DeinosuchusSkullModel(ctx.bakeLayer(dnSHead)));
        PrimordialClientRegistry.registerSkeletonModel("deinosuchus_tail", ctx -> new DeinosuchusTailFossilModel(ctx.bakeLayer(dnSTail)));
    }
}
