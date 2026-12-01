package com.primordial.nomendubium.batch;

import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.model.normal.MegalodonBodyModel;
import com.primordial.nomendubium.client.model.normal.MegalodonHeadModel;
import com.primordial.nomendubium.client.model.normal.MegalodonTailModel;
import com.primordial.nomendubium.client.model.normal.MosasaurusBodyModel;
import com.primordial.nomendubium.client.model.normal.MosasaurusHeadModel;
import com.primordial.nomendubium.client.model.normal.MosasaurusTailModel;
import com.primordial.nomendubium.client.model.normal.QuetzalcoatlusBodyModel;
import com.primordial.nomendubium.client.model.normal.QuetzalcoatlusHeadModel;
import com.primordial.nomendubium.client.model.normal.QuetzalcoatlusTailModel;
import com.primordial.nomendubium.client.model.skeleton.MegalodonSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.MegalodonSkullModel;
import com.primordial.nomendubium.client.model.skeleton.MegalodonTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.MosasaurusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.MosasaurusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.MosasaurusTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.QuetzalcoatlusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.QuetzalcoatlusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.QuetzalcoatlusTailFossilModel;
import com.primordial.nomendubium.common.AbilityFlag;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.registry.PrimordialItems;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public final class Batch1Content {

    public static RegistryObject<Item> MOSASAURUS_HEAD_FOSSIL;
    public static RegistryObject<Item> MOSASAURUS_BODY_FOSSIL;
    public static RegistryObject<Item> MOSASAURUS_TAIL_FOSSIL;

    public static RegistryObject<Item> MEGALODON_HEAD_FOSSIL;
    public static RegistryObject<Item> MEGALODON_BODY_FOSSIL;
    public static RegistryObject<Item> MEGALODON_TAIL_FOSSIL;

    public static RegistryObject<Item> QUETZALCOATLUS_HEAD_FOSSIL;
    public static RegistryObject<Item> QUETZALCOATLUS_BODY_FOSSIL;
    public static RegistryObject<Item> QUETZALCOATLUS_TAIL_FOSSIL;

    public static void registerCommon() {
        // --- Mosasaurus (Aquatic Marine Reptile) ---
        MOSASAURUS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("mosasaurus_head_fossil", "mosasaurus_head");
        MOSASAURUS_BODY_FOSSIL = PrimordialItems.registerFossilItem("mosasaurus_body_fossil", "mosasaurus_body");
        MOSASAURUS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("mosasaurus_tail_fossil", "mosasaurus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "mosasaurus_body", ChimeraPartCategory.BODY, SkeletonPartType.SHELLED_BODY,
            "mosasaurus_body", "mosasaurus_skeleton", () -> MOSASAURUS_BODY_FOSSIL.get()
        ).connections(-18.0F, -22.0F, -18.0F, 22.0F, -26.0F, 0.0F)
         .bounds(-1.15D, 0.001D, -1.45D, 1.15D, 1.85D, 1.45D)
         .bodyStats(0.24D, 8.0D, 0.65D, 0.50D, 1.0F)
         .flags(AbilityFlag.AQUATIC_BREATHER, AbilityFlag.SWIM_FAST).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "mosasaurus_head", ChimeraPartCategory.HEAD, SkeletonPartType.CRUNCHING_HEAD,
            "mosasaurus_head", "mosasaurus_skull", () -> MOSASAURUS_HEAD_FOSSIL.get()
        ).bounds(-0.55D, -0.55D, 0.0D, 0.55D, 0.55D, 2.50D)
         .headStats(11.0D, 0.4D, 3.2D, 0.85D, 14)
         .flags(AbilityFlag.LUNGE_SNAP).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "mosasaurus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.SPIKED_TAIL,
            "mosasaurus_tail", "mosasaurus_tail_fossil", () -> MOSASAURUS_TAIL_FOSSIL.get()
        ).bounds(-0.45D, -0.55D, -3.10D, 0.45D, 0.85D, 0.0D)
         .tailStats(1.5D, 0.2D)
         .flags(AbilityFlag.SWIM_BOOST, AbilityFlag.WATER_SPLASH_SWEEP).build());

        // --- Megalodon (Aquatic Apex Shark) ---
        MEGALODON_HEAD_FOSSIL = PrimordialItems.registerFossilItem("megalodon_head_fossil", "megalodon_head");
        MEGALODON_BODY_FOSSIL = PrimordialItems.registerFossilItem("megalodon_body_fossil", "megalodon_body");
        MEGALODON_TAIL_FOSSIL = PrimordialItems.registerFossilItem("megalodon_tail_fossil", "megalodon_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "megalodon_body", ChimeraPartCategory.BODY, SkeletonPartType.HULKING_BODY,
            "megalodon_body", "megalodon_skeleton", () -> MEGALODON_BODY_FOSSIL.get()
        ).connections(-22.0F, -23.0F, -22.0F, 23.0F, -34.0F, 0.0F)
         .bounds(-1.40D, 0.001D, -1.55D, 1.40D, 2.35D, 1.55D)
         .bodyStats(0.19D, 10.0D, 0.85D, 0.42D, 1.0F)
         .flags(AbilityFlag.AQUATIC_BREATHER, AbilityFlag.SWIM_APEX).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "megalodon_head", ChimeraPartCategory.HEAD, SkeletonPartType.CRUNCHING_HEAD,
            "megalodon_head", "megalodon_skull", () -> MEGALODON_HEAD_FOSSIL.get()
        ).bounds(-0.85D, -0.75D, 0.0D, 0.85D, 0.75D, 2.10D)
         .headStats(14.0D, 0.6D, 3.0D, 1.25D, 18)
         .flags(AbilityFlag.BLEED_BITE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "megalodon_tail", ChimeraPartCategory.TAIL, SkeletonPartType.SPIKED_TAIL,
            "megalodon_tail", "megalodon_tail_fossil", () -> MEGALODON_TAIL_FOSSIL.get()
        ).bounds(-0.50D, -0.95D, -2.85D, 0.50D, 1.45D, 0.0D)
         .tailStats(2.5D, 0.4D)
         .flags(AbilityFlag.SWIM_BOOST_APEX).build());

        // --- Quetzalcoatlus (Avian Giant Pterosaur) ---
        QUETZALCOATLUS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("quetzalcoatlus_head_fossil", "quetzalcoatlus_head");
        QUETZALCOATLUS_BODY_FOSSIL = PrimordialItems.registerFossilItem("quetzalcoatlus_body_fossil", "quetzalcoatlus_body");
        QUETZALCOATLUS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("quetzalcoatlus_tail_fossil", "quetzalcoatlus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "quetzalcoatlus_body", ChimeraPartCategory.BODY, SkeletonPartType.AVIAN_BODY,
            "quetzalcoatlus_body", "quetzalcoatlus_skeleton", () -> QUETZALCOATLUS_BODY_FOSSIL.get()
        ).connections(-38.0F, -14.0F, -34.0F, 15.0F, -44.0F, -2.0F)
         .bounds(-1.05D, 0.001D, -1.10D, 1.05D, 2.85D, 1.15D)
         .bodyStats(0.32D, 4.0D, 0.25D, 0.85D, 1.25F)
         .flags(AbilityFlag.GLIDE_FLIGHT, AbilityFlag.FALL_IMMUNE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "quetzalcoatlus_head", ChimeraPartCategory.HEAD, SkeletonPartType.BEAKED_HEAD,
            "quetzalcoatlus_head", "quetzalcoatlus_skull", () -> QUETZALCOATLUS_HEAD_FOSSIL.get()
        ).bounds(-0.45D, -0.25D, 0.0D, 0.45D, 2.65D, 3.10D)
         .headStats(10.5D, 0.8D, 4.2D, 0.85D, 14)
         .flags(AbilityFlag.LONG_REACH).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "quetzalcoatlus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.FAN_TAIL,
            "quetzalcoatlus_tail", "quetzalcoatlus_tail_fossil", () -> QUETZALCOATLUS_TAIL_FOSSIL.get()
        ).bounds(-0.35D, -0.25D, -1.45D, 0.35D, 0.35D, 0.0D)
         .tailStats(1.0D, 0.0D)
         .flags(AbilityFlag.GLIDE_TAIL, AbilityFlag.FALL_IMMUNE_TAIL).build());
    }

    public static void registerClient() {
        ModelLayerLocation mBody = PrimordialClientRegistry.registerLayer("chimera/mosasaurus_body", MosasaurusBodyModel::createLayer);
        ModelLayerLocation mHead = PrimordialClientRegistry.registerLayer("chimera/mosasaurus_head", MosasaurusHeadModel::createLayer);
        ModelLayerLocation mTail = PrimordialClientRegistry.registerLayer("chimera/mosasaurus_tail", MosasaurusTailModel::createLayer);

        ModelLayerLocation mgBody = PrimordialClientRegistry.registerLayer("chimera/megalodon_body", MegalodonBodyModel::createLayer);
        ModelLayerLocation mgHead = PrimordialClientRegistry.registerLayer("chimera/megalodon_head", MegalodonHeadModel::createLayer);
        ModelLayerLocation mgTail = PrimordialClientRegistry.registerLayer("chimera/megalodon_tail", MegalodonTailModel::createLayer);

        ModelLayerLocation qBody = PrimordialClientRegistry.registerLayer("chimera/quetzalcoatlus_body", QuetzalcoatlusBodyModel::createLayer);
        ModelLayerLocation qHead = PrimordialClientRegistry.registerLayer("chimera/quetzalcoatlus_head", QuetzalcoatlusHeadModel::createLayer);
        ModelLayerLocation qTail = PrimordialClientRegistry.registerLayer("chimera/quetzalcoatlus_tail", QuetzalcoatlusTailModel::createLayer);

        ModelLayerLocation msBody = PrimordialClientRegistry.registerLayer("skeleton/mosasaurus_body", MosasaurusSkeletonBodyModel::createLayer);
        ModelLayerLocation msHead = PrimordialClientRegistry.registerLayer("skeleton/mosasaurus_head", MosasaurusSkullModel::createLayer);
        ModelLayerLocation msTail = PrimordialClientRegistry.registerLayer("skeleton/mosasaurus_tail", MosasaurusTailFossilModel::createLayer);

        ModelLayerLocation mgsBody = PrimordialClientRegistry.registerLayer("skeleton/megalodon_body", MegalodonSkeletonBodyModel::createLayer);
        ModelLayerLocation mgsHead = PrimordialClientRegistry.registerLayer("skeleton/megalodon_head", MegalodonSkullModel::createLayer);
        ModelLayerLocation mgsTail = PrimordialClientRegistry.registerLayer("skeleton/megalodon_tail", MegalodonTailFossilModel::createLayer);

        ModelLayerLocation qsBody = PrimordialClientRegistry.registerLayer("skeleton/quetzalcoatlus_body", QuetzalcoatlusSkeletonBodyModel::createLayer);
        ModelLayerLocation qsHead = PrimordialClientRegistry.registerLayer("skeleton/quetzalcoatlus_head", QuetzalcoatlusSkullModel::createLayer);
        ModelLayerLocation qsTail = PrimordialClientRegistry.registerLayer("skeleton/quetzalcoatlus_tail", QuetzalcoatlusTailFossilModel::createLayer);

        PrimordialClientRegistry.registerBodyModel("mosasaurus_body", ctx -> new MosasaurusBodyModel(ctx.bakeLayer(mBody)));
        PrimordialClientRegistry.registerHeadModel("mosasaurus_head", ctx -> new MosasaurusHeadModel(ctx.bakeLayer(mHead)));
        PrimordialClientRegistry.registerTailModel("mosasaurus_tail", ctx -> new MosasaurusTailModel(ctx.bakeLayer(mTail)));

        PrimordialClientRegistry.registerBodyModel("megalodon_body", ctx -> new MegalodonBodyModel(ctx.bakeLayer(mgBody)));
        PrimordialClientRegistry.registerHeadModel("megalodon_head", ctx -> new MegalodonHeadModel(ctx.bakeLayer(mgHead)));
        PrimordialClientRegistry.registerTailModel("megalodon_tail", ctx -> new MegalodonTailModel(ctx.bakeLayer(mgTail)));

        PrimordialClientRegistry.registerBodyModel("quetzalcoatlus_body", ctx -> new QuetzalcoatlusBodyModel(ctx.bakeLayer(qBody)));
        PrimordialClientRegistry.registerHeadModel("quetzalcoatlus_head", ctx -> new QuetzalcoatlusHeadModel(ctx.bakeLayer(qHead)));
        PrimordialClientRegistry.registerTailModel("quetzalcoatlus_tail", ctx -> new QuetzalcoatlusTailModel(ctx.bakeLayer(qTail)));

        PrimordialClientRegistry.registerSkeletonModel("mosasaurus_body", ctx -> new MosasaurusSkeletonBodyModel(ctx.bakeLayer(msBody)));
        PrimordialClientRegistry.registerSkeletonModel("mosasaurus_head", ctx -> new MosasaurusSkullModel(ctx.bakeLayer(msHead)));
        PrimordialClientRegistry.registerSkeletonModel("mosasaurus_tail", ctx -> new MosasaurusTailFossilModel(ctx.bakeLayer(msTail)));

        PrimordialClientRegistry.registerSkeletonModel("megalodon_body", ctx -> new MegalodonSkeletonBodyModel(ctx.bakeLayer(mgsBody)));
        PrimordialClientRegistry.registerSkeletonModel("megalodon_head", ctx -> new MegalodonSkullModel(ctx.bakeLayer(mgsHead)));
        PrimordialClientRegistry.registerSkeletonModel("megalodon_tail", ctx -> new MegalodonTailFossilModel(ctx.bakeLayer(mgsTail)));

        PrimordialClientRegistry.registerSkeletonModel("quetzalcoatlus_body", ctx -> new QuetzalcoatlusSkeletonBodyModel(ctx.bakeLayer(qsBody)));
        PrimordialClientRegistry.registerSkeletonModel("quetzalcoatlus_head", ctx -> new QuetzalcoatlusSkullModel(ctx.bakeLayer(qsHead)));
        PrimordialClientRegistry.registerSkeletonModel("quetzalcoatlus_tail", ctx -> new QuetzalcoatlusTailFossilModel(ctx.bakeLayer(qsTail)));
    }
}
