package com.primordial.nomendubium.batch;

import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.model.normal.ElasmosaurusBodyModel;
import com.primordial.nomendubium.client.model.normal.ElasmosaurusHeadModel;
import com.primordial.nomendubium.client.model.normal.ElasmosaurusTailModel;
import com.primordial.nomendubium.client.model.normal.StegosaurusBodyModel;
import com.primordial.nomendubium.client.model.normal.StegosaurusHeadModel;
import com.primordial.nomendubium.client.model.normal.StegosaurusTailModel;
import com.primordial.nomendubium.client.model.normal.TherizinosaurusBodyModel;
import com.primordial.nomendubium.client.model.normal.TherizinosaurusHeadModel;
import com.primordial.nomendubium.client.model.normal.TherizinosaurusTailModel;
import com.primordial.nomendubium.client.model.normal.TriceratopsBodyModel;
import com.primordial.nomendubium.client.model.normal.TriceratopsHeadModel;
import com.primordial.nomendubium.client.model.normal.TriceratopsTailModel;
import com.primordial.nomendubium.client.model.skeleton.ElasmosaurusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.ElasmosaurusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.ElasmosaurusTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.StegosaurusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.StegosaurusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.StegosaurusTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.TherizinosaurusSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.TherizinosaurusSkullModel;
import com.primordial.nomendubium.client.model.skeleton.TherizinosaurusTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.TriceratopsSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.TriceratopsSkullModel;
import com.primordial.nomendubium.client.model.skeleton.TriceratopsTailFossilModel;
import com.primordial.nomendubium.common.AbilityFlag;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.registry.PrimordialItems;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public final class Batch4Content {

    public static RegistryObject<Item> TRICERATOPS_HEAD_FOSSIL;
    public static RegistryObject<Item> TRICERATOPS_BODY_FOSSIL;
    public static RegistryObject<Item> TRICERATOPS_TAIL_FOSSIL;

    public static RegistryObject<Item> STEGOSAURUS_HEAD_FOSSIL;
    public static RegistryObject<Item> STEGOSAURUS_BODY_FOSSIL;
    public static RegistryObject<Item> STEGOSAURUS_TAIL_FOSSIL;

    public static RegistryObject<Item> THERIZINOSAURUS_HEAD_FOSSIL;
    public static RegistryObject<Item> THERIZINOSAURUS_BODY_FOSSIL;
    public static RegistryObject<Item> THERIZINOSAURUS_TAIL_FOSSIL;

    public static RegistryObject<Item> ELASMOSAURUS_HEAD_FOSSIL;
    public static RegistryObject<Item> ELASMOSAURUS_BODY_FOSSIL;
    public static RegistryObject<Item> ELASMOSAURUS_TAIL_FOSSIL;

    public static void registerCommon() {
        // --- Triceratops (Armored Ceratopsian) ---
        TRICERATOPS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("triceratops_head_fossil", "triceratops_head");
        TRICERATOPS_BODY_FOSSIL = PrimordialItems.registerFossilItem("triceratops_body_fossil", "triceratops_body");
        TRICERATOPS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("triceratops_tail_fossil", "triceratops_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "triceratops_body", ChimeraPartCategory.BODY, SkeletonPartType.HULKING_BODY,
            "triceratops_body", "triceratops_skeleton", () -> TRICERATOPS_BODY_FOSSIL.get()
        ).connections(-26.0F, -20.0F, -25.0F, 20.0F, -36.0F, -2.0F)
         .bounds(-1.15D, 0.001D, -1.35D, 1.15D, 2.35D, 1.35D)
         .bodyStats(0.24D, 11.0D, 0.90D, 0.45D, 1.25F)
         .flags(AbilityFlag.TRAMPLE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "triceratops_head", ChimeraPartCategory.HEAD, SkeletonPartType.SHIELDED_HEAD,
            "triceratops_head", "triceratops_skull", () -> TRICERATOPS_HEAD_FOSSIL.get()
        ).bounds(-0.95D, -0.60D, 0.0D, 0.95D, 1.35D, 2.15D)
         .headStats(13.0D, 1.4D, 3.6D, 1.25D, 16)
         .flags(AbilityFlag.LUNGE_SNAP, AbilityFlag.LONG_REACH).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "triceratops_tail", ChimeraPartCategory.TAIL, SkeletonPartType.CLUBBED_TAIL,
            "triceratops_tail", "triceratops_tail_fossil", () -> TRICERATOPS_TAIL_FOSSIL.get()
        ).bounds(-0.45D, -0.55D, -2.35D, 0.45D, 0.45D, 0.0D)
         .tailStats(1.0D, 0.4D)
         .flags(AbilityFlag.ARMOR_TAIL).build());

        // --- Stegosaurus (Armored Plated Herbivore + Thagomizer Tail) ---
        STEGOSAURUS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("stegosaurus_head_fossil", "stegosaurus_head");
        STEGOSAURUS_BODY_FOSSIL = PrimordialItems.registerFossilItem("stegosaurus_body_fossil", "stegosaurus_body");
        STEGOSAURUS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("stegosaurus_tail_fossil", "stegosaurus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "stegosaurus_body", ChimeraPartCategory.BODY, SkeletonPartType.HULKING_BODY,
            "stegosaurus_body", "stegosaurus_skeleton", () -> STEGOSAURUS_BODY_FOSSIL.get()
        ).connections(-24.0F, -19.0F, -28.0F, 19.0F, -40.0F, 0.0F)
         .bounds(-1.05D, 0.001D, -1.30D, 1.05D, 3.15D, 1.30D)
         .bodyStats(0.22D, 11.5D, 0.85D, 0.44D, 1.25F)
         .flags(AbilityFlag.THORNS_REFLECT).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "stegosaurus_head", ChimeraPartCategory.HEAD, SkeletonPartType.SNORTING_HEAD,
            "stegosaurus_head", "stegosaurus_skull", () -> STEGOSAURUS_HEAD_FOSSIL.get()
        ).bounds(-0.35D, -0.35D, 0.0D, 0.35D, 0.65D, 1.60D)
         .headStats(9.5D, 0.7D, 2.8D, 0.90D, 16)
         .flags(AbilityFlag.DEFENSIVE_BASH).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "stegosaurus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.SPIKED_TAIL,
            "stegosaurus_tail", "stegosaurus_tail_fossil", () -> STEGOSAURUS_TAIL_FOSSIL.get()
        ).bounds(-1.05D, -0.45D, -2.85D, 1.05D, 0.85D, 0.0D)
         .tailStats(3.5D, 1.2D)
         .flags(AbilityFlag.BLEED_TAIL, AbilityFlag.TAIL_KNOCKBACK).build());

        // --- Therizinosaurus (Feathered Scythe-Clawed Giant) ---
        THERIZINOSAURUS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("therizinosaurus_head_fossil", "therizinosaurus_head");
        THERIZINOSAURUS_BODY_FOSSIL = PrimordialItems.registerFossilItem("therizinosaurus_body_fossil", "therizinosaurus_body");
        THERIZINOSAURUS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("therizinosaurus_tail_fossil", "therizinosaurus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "therizinosaurus_body", ChimeraPartCategory.BODY, SkeletonPartType.AVIAN_BODY,
            "therizinosaurus_body", "therizinosaurus_skeleton", () -> THERIZINOSAURUS_BODY_FOSSIL.get()
        ).connections(-45.0F, -13.0F, -33.0F, 14.0F, -47.0F, -4.0F)
         .bounds(-1.05D, 0.001D, -1.25D, 1.05D, 3.10D, 1.25D)
         .bodyStats(0.28D, 7.0D, 0.55D, 0.58D, 1.25F)
         .bodyMeleeBonus(3.0D)
         .flags(AbilityFlag.CLAW_CLEAVE, AbilityFlag.CANOPY_CLEAR).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "therizinosaurus_head", ChimeraPartCategory.HEAD, SkeletonPartType.BEAKED_HEAD,
            "therizinosaurus_head", "therizinosaurus_skull", () -> THERIZINOSAURUS_HEAD_FOSSIL.get()
        ).bounds(-0.45D, -0.25D, 0.0D, 0.45D, 2.25D, 1.65D)
         .headStats(11.5D, 0.7D, 3.8D, 1.45D, 14)
         .flags(AbilityFlag.SCYTHE_FLURRY).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "therizinosaurus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.FAN_TAIL,
            "therizinosaurus_tail", "therizinosaurus_tail_fossil", () -> THERIZINOSAURUS_TAIL_FOSSIL.get()
        ).bounds(-0.65D, -0.35D, -2.05D, 0.65D, 0.35D, 0.0D)
         .tailStats(1.0D, 0.6D)
         .flags(AbilityFlag.SPEED_TAIL, AbilityFlag.TAIL_KNOCKBACK).build());

        // --- Elasmosaurus (Long-Necked Aquatic Plesiosaur) ---
        ELASMOSAURUS_HEAD_FOSSIL = PrimordialItems.registerFossilItem("elasmosaurus_head_fossil", "elasmosaurus_head");
        ELASMOSAURUS_BODY_FOSSIL = PrimordialItems.registerFossilItem("elasmosaurus_body_fossil", "elasmosaurus_body");
        ELASMOSAURUS_TAIL_FOSSIL = PrimordialItems.registerFossilItem("elasmosaurus_tail_fossil", "elasmosaurus_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "elasmosaurus_body", ChimeraPartCategory.BODY, SkeletonPartType.SHELLED_BODY,
            "elasmosaurus_body", "elasmosaurus_skeleton", () -> ELASMOSAURUS_BODY_FOSSIL.get()
        ).connections(-16.0F, -18.0F, -16.0F, 18.0F, -25.0F, 0.0F)
         .bounds(-1.35D, 0.001D, -1.25D, 1.35D, 1.65D, 1.25D)
         .bodyStats(0.24D, 7.5D, 0.55D, 0.48D, 1.0F)
         .flags(AbilityFlag.AQUATIC_BREATHER, AbilityFlag.SWIM_FAST).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "elasmosaurus_head", ChimeraPartCategory.HEAD, SkeletonPartType.SNARLED_HEAD,
            "elasmosaurus_head", "elasmosaurus_skull", () -> ELASMOSAURUS_HEAD_FOSSIL.get()
        ).bounds(-0.45D, -0.45D, 0.0D, 0.45D, 1.35D, 4.10D)
         .headStats(11.0D, 0.5D, 4.5D, 1.00D, 14)
         .flags(AbilityFlag.LONG_REACH, AbilityFlag.LUNGE_SNAP).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "elasmosaurus_tail", ChimeraPartCategory.TAIL, SkeletonPartType.STUBBY_TAIL,
            "elasmosaurus_tail", "elasmosaurus_tail_fossil", () -> ELASMOSAURUS_TAIL_FOSSIL.get()
        ).bounds(-0.35D, -0.45D, -1.95D, 0.35D, 0.45D, 0.0D)
         .tailStats(1.0D, 0.2D)
         .flags(AbilityFlag.SWIM_BOOST).build());
    }

    public static void registerClient() {
        ModelLayerLocation trBody  = PrimordialClientRegistry.registerLayer("chimera/triceratops_body", TriceratopsBodyModel::createLayer);
        ModelLayerLocation trHead  = PrimordialClientRegistry.registerLayer("chimera/triceratops_head", TriceratopsHeadModel::createLayer);
        ModelLayerLocation trTail  = PrimordialClientRegistry.registerLayer("chimera/triceratops_tail", TriceratopsTailModel::createLayer);

        ModelLayerLocation sgBody  = PrimordialClientRegistry.registerLayer("chimera/stegosaurus_body", StegosaurusBodyModel::createLayer);
        ModelLayerLocation sgHead  = PrimordialClientRegistry.registerLayer("chimera/stegosaurus_head", StegosaurusHeadModel::createLayer);
        ModelLayerLocation sgTail  = PrimordialClientRegistry.registerLayer("chimera/stegosaurus_tail", StegosaurusTailModel::createLayer);

        ModelLayerLocation thBody  = PrimordialClientRegistry.registerLayer("chimera/therizinosaurus_body", TherizinosaurusBodyModel::createLayer);
        ModelLayerLocation thHead  = PrimordialClientRegistry.registerLayer("chimera/therizinosaurus_head", TherizinosaurusHeadModel::createLayer);
        ModelLayerLocation thTail  = PrimordialClientRegistry.registerLayer("chimera/therizinosaurus_tail", TherizinosaurusTailModel::createLayer);

        ModelLayerLocation elBody  = PrimordialClientRegistry.registerLayer("chimera/elasmosaurus_body", ElasmosaurusBodyModel::createLayer);
        ModelLayerLocation elHead  = PrimordialClientRegistry.registerLayer("chimera/elasmosaurus_head", ElasmosaurusHeadModel::createLayer);
        ModelLayerLocation elTail  = PrimordialClientRegistry.registerLayer("chimera/elasmosaurus_tail", ElasmosaurusTailModel::createLayer);

        ModelLayerLocation trSBody = PrimordialClientRegistry.registerLayer("skeleton/triceratops_body", TriceratopsSkeletonBodyModel::createLayer);
        ModelLayerLocation trSHead = PrimordialClientRegistry.registerLayer("skeleton/triceratops_head", TriceratopsSkullModel::createLayer);
        ModelLayerLocation trSTail = PrimordialClientRegistry.registerLayer("skeleton/triceratops_tail", TriceratopsTailFossilModel::createLayer);

        ModelLayerLocation sgSBody = PrimordialClientRegistry.registerLayer("skeleton/stegosaurus_body", StegosaurusSkeletonBodyModel::createLayer);
        ModelLayerLocation sgSHead = PrimordialClientRegistry.registerLayer("skeleton/stegosaurus_head", StegosaurusSkullModel::createLayer);
        ModelLayerLocation sgSTail = PrimordialClientRegistry.registerLayer("skeleton/stegosaurus_tail", StegosaurusTailFossilModel::createLayer);

        ModelLayerLocation thSBody = PrimordialClientRegistry.registerLayer("skeleton/therizinosaurus_body", TherizinosaurusSkeletonBodyModel::createLayer);
        ModelLayerLocation thSHead = PrimordialClientRegistry.registerLayer("skeleton/therizinosaurus_head", TherizinosaurusSkullModel::createLayer);
        ModelLayerLocation thSTail = PrimordialClientRegistry.registerLayer("skeleton/therizinosaurus_tail", TherizinosaurusTailFossilModel::createLayer);

        ModelLayerLocation elSBody = PrimordialClientRegistry.registerLayer("skeleton/elasmosaurus_body", ElasmosaurusSkeletonBodyModel::createLayer);
        ModelLayerLocation elSHead = PrimordialClientRegistry.registerLayer("skeleton/elasmosaurus_head", ElasmosaurusSkullModel::createLayer);
        ModelLayerLocation elSTail = PrimordialClientRegistry.registerLayer("skeleton/elasmosaurus_tail", ElasmosaurusTailFossilModel::createLayer);

        PrimordialClientRegistry.registerBodyModel("triceratops_body", ctx -> new TriceratopsBodyModel(ctx.bakeLayer(trBody)));
        PrimordialClientRegistry.registerHeadModel("triceratops_head", ctx -> new TriceratopsHeadModel(ctx.bakeLayer(trHead)));
        PrimordialClientRegistry.registerTailModel("triceratops_tail", ctx -> new TriceratopsTailModel(ctx.bakeLayer(trTail)));

        PrimordialClientRegistry.registerBodyModel("stegosaurus_body", ctx -> new StegosaurusBodyModel(ctx.bakeLayer(sgBody)));
        PrimordialClientRegistry.registerHeadModel("stegosaurus_head", ctx -> new StegosaurusHeadModel(ctx.bakeLayer(sgHead)));
        PrimordialClientRegistry.registerTailModel("stegosaurus_tail", ctx -> new StegosaurusTailModel(ctx.bakeLayer(sgTail)));

        PrimordialClientRegistry.registerBodyModel("therizinosaurus_body", ctx -> new TherizinosaurusBodyModel(ctx.bakeLayer(thBody)));
        PrimordialClientRegistry.registerHeadModel("therizinosaurus_head", ctx -> new TherizinosaurusHeadModel(ctx.bakeLayer(thHead)));
        PrimordialClientRegistry.registerTailModel("therizinosaurus_tail", ctx -> new TherizinosaurusTailModel(ctx.bakeLayer(thTail)));

        PrimordialClientRegistry.registerBodyModel("elasmosaurus_body", ctx -> new ElasmosaurusBodyModel(ctx.bakeLayer(elBody)));
        PrimordialClientRegistry.registerHeadModel("elasmosaurus_head", ctx -> new ElasmosaurusHeadModel(ctx.bakeLayer(elHead)));
        PrimordialClientRegistry.registerTailModel("elasmosaurus_tail", ctx -> new ElasmosaurusTailModel(ctx.bakeLayer(elTail)));

        PrimordialClientRegistry.registerSkeletonModel("triceratops_body", ctx -> new TriceratopsSkeletonBodyModel(ctx.bakeLayer(trSBody)));
        PrimordialClientRegistry.registerSkeletonModel("triceratops_head", ctx -> new TriceratopsSkullModel(ctx.bakeLayer(trSHead)));
        PrimordialClientRegistry.registerSkeletonModel("triceratops_tail", ctx -> new TriceratopsTailFossilModel(ctx.bakeLayer(trSTail)));

        PrimordialClientRegistry.registerSkeletonModel("stegosaurus_body", ctx -> new StegosaurusSkeletonBodyModel(ctx.bakeLayer(sgSBody)));
        PrimordialClientRegistry.registerSkeletonModel("stegosaurus_head", ctx -> new StegosaurusSkullModel(ctx.bakeLayer(sgSHead)));
        PrimordialClientRegistry.registerSkeletonModel("stegosaurus_tail", ctx -> new StegosaurusTailFossilModel(ctx.bakeLayer(sgSTail)));

        PrimordialClientRegistry.registerSkeletonModel("therizinosaurus_body", ctx -> new TherizinosaurusSkeletonBodyModel(ctx.bakeLayer(thSBody)));
        PrimordialClientRegistry.registerSkeletonModel("therizinosaurus_head", ctx -> new TherizinosaurusSkullModel(ctx.bakeLayer(thSHead)));
        PrimordialClientRegistry.registerSkeletonModel("therizinosaurus_tail", ctx -> new TherizinosaurusTailFossilModel(ctx.bakeLayer(thSTail)));

        PrimordialClientRegistry.registerSkeletonModel("elasmosaurus_body", ctx -> new ElasmosaurusSkeletonBodyModel(ctx.bakeLayer(elSBody)));
        PrimordialClientRegistry.registerSkeletonModel("elasmosaurus_head", ctx -> new ElasmosaurusSkullModel(ctx.bakeLayer(elSHead)));
        PrimordialClientRegistry.registerSkeletonModel("elasmosaurus_tail", ctx -> new ElasmosaurusTailFossilModel(ctx.bakeLayer(elSTail)));
    }
}
