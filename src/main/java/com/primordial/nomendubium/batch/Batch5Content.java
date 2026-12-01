package com.primordial.nomendubium.batch;

import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.model.cosmetic.CosmeticSkeletonModel;
import com.primordial.nomendubium.client.model.cosmetic.HeadCosmeticLayers;
import com.primordial.nomendubium.client.model.cosmetic.HeadCosmeticLivingModel;
import com.primordial.nomendubium.client.model.normal.HaastsEagleBodyModel;
import com.primordial.nomendubium.client.model.normal.HaastsEagleHeadModel;
import com.primordial.nomendubium.client.model.normal.HaastsEagleTailModel;
import com.primordial.nomendubium.client.model.normal.TapejaraBodyModel;
import com.primordial.nomendubium.client.model.normal.TapejaraHeadModel;
import com.primordial.nomendubium.client.model.normal.TapejaraTailModel;
import com.primordial.nomendubium.client.model.skeleton.HaastsEagleSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.HaastsEagleSkullModel;
import com.primordial.nomendubium.client.model.skeleton.HaastsEagleTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.TapejaraSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.TapejaraSkullModel;
import com.primordial.nomendubium.client.model.skeleton.TapejaraTailFossilModel;
import com.primordial.nomendubium.common.AbilityFlag;
import com.primordial.nomendubium.common.CosmeticSlot;
import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.registry.PrimordialItems;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public final class Batch5Content {

    // Sky Rulers (6 Core Fossils)
    public static RegistryObject<Item> HAASTS_EAGLE_HEAD_FOSSIL;
    public static RegistryObject<Item> HAASTS_EAGLE_BODY_FOSSIL;
    public static RegistryObject<Item> HAASTS_EAGLE_TAIL_FOSSIL;

    public static RegistryObject<Item> TAPEJARA_HEAD_FOSSIL;
    public static RegistryObject<Item> TAPEJARA_BODY_FOSSIL;
    public static RegistryObject<Item> TAPEJARA_TAIL_FOSSIL;

    // 7 Head Cosmetic Fossils
    public static RegistryObject<Item> COSMETIC_TAPEJARA_CREST;
    public static RegistryObject<Item> COSMETIC_SABERTOOTH_FANGS;
    public static RegistryObject<Item> COSMETIC_WOOLLY_RHINO_HORN;
    public static RegistryObject<Item> COSMETIC_TRICERATOPS_FRILL;
    public static RegistryObject<Item> COSMETIC_MAMMOTH_TUSKS;
    public static RegistryObject<Item> COSMETIC_PRIMAL_BROW_HORNS;
    public static RegistryObject<Item> COSMETIC_RAPTOR_PLUME;

    public static void registerCommon() {
        // --- Haast's Eagle (Apex Raptor — Unrestricted Cooldown-Free High Flight!) ---
        HAASTS_EAGLE_HEAD_FOSSIL = PrimordialItems.registerFossilItem("haasts_eagle_head_fossil", "haasts_eagle_head");
        HAASTS_EAGLE_BODY_FOSSIL = PrimordialItems.registerFossilItem("haasts_eagle_body_fossil", "haasts_eagle_body");
        HAASTS_EAGLE_TAIL_FOSSIL = PrimordialItems.registerFossilItem("haasts_eagle_tail_fossil", "haasts_eagle_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "haasts_eagle_body", ChimeraPartCategory.BODY, SkeletonPartType.AVIAN_BODY,
            "haasts_eagle_body", "haasts_eagle_skeleton", () -> HAASTS_EAGLE_BODY_FOSSIL.get()
        ).connections(-34.0F, -15.0F, -29.0F, 15.0F, -39.0F, -2.0F)
         .bounds(-1.05D, 0.001D, -1.10D, 1.05D, 2.55D, 1.10D)
         .bodyStats(0.32D, 5.5D, 0.30D, 0.90D, 1.25F)
         .flags(AbilityFlag.FREE_FLIGHT, AbilityFlag.FALL_IMMUNE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "haasts_eagle_head", ChimeraPartCategory.HEAD, SkeletonPartType.BEAKED_HEAD,
            "haasts_eagle_head", "haasts_eagle_skull", () -> HAASTS_EAGLE_HEAD_FOSSIL.get()
        ).bounds(-0.45D, -0.35D, 0.0D, 0.45D, 1.15D, 1.65D)
         .headStats(12.0D, 0.6D, 3.4D, 0.95D, 12)
         .flags(AbilityFlag.AERIAL_REND).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "haasts_eagle_tail", ChimeraPartCategory.TAIL, SkeletonPartType.FAN_TAIL,
            "haasts_eagle_tail", "haasts_eagle_tail_fossil", () -> HAASTS_EAGLE_TAIL_FOSSIL.get()
        ).bounds(-0.85D, -0.25D, -1.95D, 0.85D, 0.25D, 0.0D)
         .tailStats(1.0D, 0.2D)
         .flags(AbilityFlag.GLIDE_TAIL, AbilityFlag.FALL_IMMUNE_TAIL).build());

        // --- Tapejara (Agile Crested Pterosaur — Cooldown-Free High Flight!) ---
        TAPEJARA_HEAD_FOSSIL = PrimordialItems.registerFossilItem("tapejara_head_fossil", "tapejara_head");
        TAPEJARA_BODY_FOSSIL = PrimordialItems.registerFossilItem("tapejara_body_fossil", "tapejara_body");
        TAPEJARA_TAIL_FOSSIL = PrimordialItems.registerFossilItem("tapejara_tail_fossil", "tapejara_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "tapejara_body", ChimeraPartCategory.BODY, SkeletonPartType.AVIAN_BODY,
            "tapejara_body", "tapejara_skeleton", () -> TAPEJARA_BODY_FOSSIL.get()
        ).connections(-30.0F, -12.0F, -27.0F, 12.0F, -35.0F, -2.0F)
         .bounds(-0.85D, 0.001D, -0.95D, 0.85D, 2.30D, 0.95D)
         .bodyStats(0.34D, 4.0D, 0.20D, 0.92D, 1.25F)
         .flags(AbilityFlag.FREE_FLIGHT, AbilityFlag.FALL_IMMUNE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "tapejara_head", ChimeraPartCategory.HEAD, SkeletonPartType.BEAKED_HEAD,
            "tapejara_head", "tapejara_skull", () -> TAPEJARA_HEAD_FOSSIL.get()
        ).bounds(-0.40D, -0.25D, 0.0D, 0.40D, 2.35D, 1.65D)
         .headStats(9.5D, 0.5D, 3.2D, 0.85D, 12)
         .flags(AbilityFlag.SPEED_PECK).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "tapejara_tail", ChimeraPartCategory.TAIL, SkeletonPartType.FAN_TAIL,
            "tapejara_tail", "tapejara_tail_fossil", () -> TAPEJARA_TAIL_FOSSIL.get()
        ).bounds(-0.35D, -0.25D, -1.20D, 0.35D, 0.25D, 0.0D)
         .tailStats(0.5D, 0.0D)
         .flags(AbilityFlag.GLIDE_TAIL, AbilityFlag.FALL_IMMUNE_TAIL).build());

        // --- 7 Optional Head Cosmetics (Purely visual — zero impact on revival or stats!) ---
        COSMETIC_TAPEJARA_CREST    = registerHeadCosmetic("cosmetic_tapejara_crest");
        COSMETIC_SABERTOOTH_FANGS  = registerHeadCosmetic("cosmetic_sabertooth_fangs");
        COSMETIC_WOOLLY_RHINO_HORN = registerHeadCosmetic("cosmetic_woolly_rhino_horn");
        COSMETIC_TRICERATOPS_FRILL = registerHeadCosmetic("cosmetic_triceratops_frill");
        COSMETIC_MAMMOTH_TUSKS     = registerHeadCosmetic("cosmetic_mammoth_tusks");
        COSMETIC_PRIMAL_BROW_HORNS = registerHeadCosmetic("cosmetic_primal_brow_horns");
        COSMETIC_RAPTOR_PLUME      = registerHeadCosmetic("cosmetic_raptor_plume");
    }

    private static RegistryObject<Item> registerHeadCosmetic(String id) {
        final RegistryObject<Item> item = PrimordialItems.registerCosmeticItem(id, id);
        PrimordialRegistry.registerCosmetic(new PrimordialCosmeticDef(
            id, CosmeticSlot.HEAD, id, id + "_fossil", item
        ));
        return item;
    }

    public static void registerClient() {
        ModelLayerLocation heBody  = PrimordialClientRegistry.registerLayer("chimera/haasts_eagle_body", HaastsEagleBodyModel::createLayer);
        ModelLayerLocation heHead  = PrimordialClientRegistry.registerLayer("chimera/haasts_eagle_head", HaastsEagleHeadModel::createLayer);
        ModelLayerLocation heTail  = PrimordialClientRegistry.registerLayer("chimera/haasts_eagle_tail", HaastsEagleTailModel::createLayer);

        ModelLayerLocation tpBody  = PrimordialClientRegistry.registerLayer("chimera/tapejara_body", TapejaraBodyModel::createLayer);
        ModelLayerLocation tpHead  = PrimordialClientRegistry.registerLayer("chimera/tapejara_head", TapejaraHeadModel::createLayer);
        ModelLayerLocation tpTail  = PrimordialClientRegistry.registerLayer("chimera/tapejara_tail", TapejaraTailModel::createLayer);

        ModelLayerLocation heSBody = PrimordialClientRegistry.registerLayer("skeleton/haasts_eagle_body", HaastsEagleSkeletonBodyModel::createLayer);
        ModelLayerLocation heSHead = PrimordialClientRegistry.registerLayer("skeleton/haasts_eagle_head", HaastsEagleSkullModel::createLayer);
        ModelLayerLocation heSTail = PrimordialClientRegistry.registerLayer("skeleton/haasts_eagle_tail", HaastsEagleTailFossilModel::createLayer);

        ModelLayerLocation tpSBody = PrimordialClientRegistry.registerLayer("skeleton/tapejara_body", TapejaraSkeletonBodyModel::createLayer);
        ModelLayerLocation tpSHead = PrimordialClientRegistry.registerLayer("skeleton/tapejara_head", TapejaraSkullModel::createLayer);
        ModelLayerLocation tpSTail = PrimordialClientRegistry.registerLayer("skeleton/tapejara_tail", TapejaraTailFossilModel::createLayer);

        PrimordialClientRegistry.registerBodyModel("haasts_eagle_body", ctx -> new HaastsEagleBodyModel(ctx.bakeLayer(heBody)));
        PrimordialClientRegistry.registerHeadModel("haasts_eagle_head", ctx -> new HaastsEagleHeadModel(ctx.bakeLayer(heHead)));
        PrimordialClientRegistry.registerTailModel("haasts_eagle_tail", ctx -> new HaastsEagleTailModel(ctx.bakeLayer(heTail)));

        PrimordialClientRegistry.registerBodyModel("tapejara_body", ctx -> new TapejaraBodyModel(ctx.bakeLayer(tpBody)));
        PrimordialClientRegistry.registerHeadModel("tapejara_head", ctx -> new TapejaraHeadModel(ctx.bakeLayer(tpHead)));
        PrimordialClientRegistry.registerTailModel("tapejara_tail", ctx -> new TapejaraTailModel(ctx.bakeLayer(tpTail)));

        PrimordialClientRegistry.registerSkeletonModel("haasts_eagle_body", ctx -> new HaastsEagleSkeletonBodyModel(ctx.bakeLayer(heSBody)));
        PrimordialClientRegistry.registerSkeletonModel("haasts_eagle_head", ctx -> new HaastsEagleSkullModel(ctx.bakeLayer(heSHead)));
        PrimordialClientRegistry.registerSkeletonModel("haasts_eagle_tail", ctx -> new HaastsEagleTailFossilModel(ctx.bakeLayer(heSTail)));

        PrimordialClientRegistry.registerSkeletonModel("tapejara_body", ctx -> new TapejaraSkeletonBodyModel(ctx.bakeLayer(tpSBody)));
        PrimordialClientRegistry.registerSkeletonModel("tapejara_head", ctx -> new TapejaraSkullModel(ctx.bakeLayer(tpSHead)));
        PrimordialClientRegistry.registerSkeletonModel("tapejara_tail", ctx -> new TapejaraTailFossilModel(ctx.bakeLayer(tpSTail)));

        // Register all 7 Head Cosmetic layers & living/skeleton model factories
        registerHeadCosmeticLayer("cosmetic_tapejara_crest", HeadCosmeticLayers::createTapejaraCrestLayer);
        registerHeadCosmeticLayer("cosmetic_sabertooth_fangs", HeadCosmeticLayers::createSabertoothFangsLayer);
        registerHeadCosmeticLayer("cosmetic_woolly_rhino_horn", HeadCosmeticLayers::createWoollyRhinoHornLayer);
        registerHeadCosmeticLayer("cosmetic_triceratops_frill", HeadCosmeticLayers::createTriceratopsFrillLayer);
        registerHeadCosmeticLayer("cosmetic_mammoth_tusks", HeadCosmeticLayers::createMammothTusksLayer);
        registerHeadCosmeticLayer("cosmetic_primal_brow_horns", HeadCosmeticLayers::createPrimalBrowHornsLayer);
        registerHeadCosmeticLayer("cosmetic_raptor_plume", HeadCosmeticLayers::createRaptorPlumeLayer);
    }

    private static void registerHeadCosmeticLayer(String id, java.util.function.Supplier<net.minecraft.client.model.geom.builders.LayerDefinition> def) {
        final ModelLayerLocation loc = PrimordialClientRegistry.registerLayer("cosmetic/" + id, def);
        PrimordialClientRegistry.registerCosmeticModels(
            id,
            ctx -> new HeadCosmeticLivingModel(ctx.bakeLayer(loc)),
            ctx -> new CosmeticSkeletonModel(ctx.bakeLayer(loc))
        );
    }
}
