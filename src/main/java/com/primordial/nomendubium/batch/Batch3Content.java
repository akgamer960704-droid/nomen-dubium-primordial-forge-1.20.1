package com.primordial.nomendubium.batch;

import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.model.normal.MammothBodyModel;
import com.primordial.nomendubium.client.model.normal.MammothHeadModel;
import com.primordial.nomendubium.client.model.normal.MammothTailModel;
import com.primordial.nomendubium.client.model.normal.SabertoothBodyModel;
import com.primordial.nomendubium.client.model.normal.SabertoothHeadModel;
import com.primordial.nomendubium.client.model.normal.SabertoothTailModel;
import com.primordial.nomendubium.client.model.normal.WoollyRhinoBodyModel;
import com.primordial.nomendubium.client.model.normal.WoollyRhinoHeadModel;
import com.primordial.nomendubium.client.model.normal.WoollyRhinoTailModel;
import com.primordial.nomendubium.client.model.skeleton.MammothSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.MammothSkullModel;
import com.primordial.nomendubium.client.model.skeleton.MammothTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.SabertoothSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.SabertoothSkullModel;
import com.primordial.nomendubium.client.model.skeleton.SabertoothTailFossilModel;
import com.primordial.nomendubium.client.model.skeleton.WoollyRhinoSkeletonBodyModel;
import com.primordial.nomendubium.client.model.skeleton.WoollyRhinoSkullModel;
import com.primordial.nomendubium.client.model.skeleton.WoollyRhinoTailFossilModel;
import com.primordial.nomendubium.common.AbilityFlag;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.registry.PrimordialItems;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public final class Batch3Content {

    public static RegistryObject<Item> MAMMOTH_HEAD_FOSSIL;
    public static RegistryObject<Item> MAMMOTH_BODY_FOSSIL;
    public static RegistryObject<Item> MAMMOTH_TAIL_FOSSIL;

    public static RegistryObject<Item> SABERTOOTH_HEAD_FOSSIL;
    public static RegistryObject<Item> SABERTOOTH_BODY_FOSSIL;
    public static RegistryObject<Item> SABERTOOTH_TAIL_FOSSIL;

    public static RegistryObject<Item> WOOLLY_RHINO_HEAD_FOSSIL;
    public static RegistryObject<Item> WOOLLY_RHINO_BODY_FOSSIL;
    public static RegistryObject<Item> WOOLLY_RHINO_TAIL_FOSSIL;

    public static void registerCommon() {
        // --- Woolly Mammoth (Ice Age Heavy Tank) ---
        MAMMOTH_HEAD_FOSSIL = PrimordialItems.registerFossilItem("mammoth_head_fossil", "mammoth_head");
        MAMMOTH_BODY_FOSSIL = PrimordialItems.registerFossilItem("mammoth_body_fossil", "mammoth_body");
        MAMMOTH_TAIL_FOSSIL = PrimordialItems.registerFossilItem("mammoth_tail_fossil", "mammoth_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "mammoth_body", ChimeraPartCategory.BODY, SkeletonPartType.HULKING_BODY,
            "mammoth_body", "mammoth_skeleton", () -> MAMMOTH_BODY_FOSSIL.get()
        ).connections(-34.0F, -21.0F, -30.0F, 21.0F, -49.0F, -4.0F)
         .bounds(-1.25D, 0.001D, -1.45D, 1.25D, 3.15D, 1.45D)
         .bodyStats(0.22D, 10.0D, 0.90D, 0.45D, 1.5F)
         .flags(AbilityFlag.FREEZE_IMMUNE, AbilityFlag.TRAMPLE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "mammoth_head", ChimeraPartCategory.HEAD, SkeletonPartType.SHIELDED_HEAD,
            "mammoth_head", "mammoth_skull", () -> MAMMOTH_HEAD_FOSSIL.get()
        ).bounds(-0.85D, -1.10D, 0.0D, 0.85D, 1.20D, 2.35D)
         .headStats(13.0D, 1.4D, 3.6D, 1.30D, 18)
         .flags(AbilityFlag.AIR_LAUNCH).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "mammoth_tail", ChimeraPartCategory.TAIL, SkeletonPartType.STUBBY_TAIL,
            "mammoth_tail", "mammoth_tail_fossil", () -> MAMMOTH_TAIL_FOSSIL.get()
        ).bounds(-0.30D, -0.75D, -1.25D, 0.30D, 0.30D, 0.0D)
         .tailStats(0.5D, 0.5D)
         .flags(AbilityFlag.TAIL_KNOCKBACK, AbilityFlag.FREEZE_IMMUNE_TAIL).build());

        // --- Saber-Tooth Tiger (Agile Ice Age Predator) ---
        SABERTOOTH_HEAD_FOSSIL = PrimordialItems.registerFossilItem("sabertooth_head_fossil", "sabertooth_head");
        SABERTOOTH_BODY_FOSSIL = PrimordialItems.registerFossilItem("sabertooth_body_fossil", "sabertooth_body");
        SABERTOOTH_TAIL_FOSSIL = PrimordialItems.registerFossilItem("sabertooth_tail_fossil", "sabertooth_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "sabertooth_body", ChimeraPartCategory.BODY, SkeletonPartType.AVIAN_BODY,
            "sabertooth_body", "sabertooth_skeleton", () -> SABERTOOTH_BODY_FOSSIL.get()
        ).connections(-25.0F, -18.0F, -24.0F, 18.0F, -32.0F, -2.0F)
         .bounds(-0.85D, 0.001D, -1.20D, 0.85D, 2.05D, 1.20D)
         .bodyStats(0.33D, 5.5D, 0.35D, 0.74D, 1.25F)
         .flags(AbilityFlag.FALL_IMMUNE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "sabertooth_head", ChimeraPartCategory.HEAD, SkeletonPartType.CRUNCHING_HEAD,
            "sabertooth_head", "sabertooth_skull", () -> SABERTOOTH_HEAD_FOSSIL.get()
        ).bounds(-0.55D, -0.65D, 0.0D, 0.55D, 0.65D, 1.55D)
         .headStats(13.0D, 0.5D, 3.3D, 0.95D, 14)
         .flags(AbilityFlag.LUNGE_SNAP, AbilityFlag.BLEED_BITE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "sabertooth_tail", ChimeraPartCategory.TAIL, SkeletonPartType.STUBBY_TAIL,
            "sabertooth_tail", "sabertooth_tail_fossil", () -> SABERTOOTH_TAIL_FOSSIL.get()
        ).bounds(-0.25D, -0.35D, -1.10D, 0.25D, 0.30D, 0.0D)
         .tailStats(1.0D, 0.0D)
         .flags(AbilityFlag.SPEED_TAIL).build());

        // --- Woolly Rhinoceros (Heavy Knockback Charger) ---
        WOOLLY_RHINO_HEAD_FOSSIL = PrimordialItems.registerFossilItem("woolly_rhino_head_fossil", "woolly_rhino_head");
        WOOLLY_RHINO_BODY_FOSSIL = PrimordialItems.registerFossilItem("woolly_rhino_body_fossil", "woolly_rhino_body");
        WOOLLY_RHINO_TAIL_FOSSIL = PrimordialItems.registerFossilItem("woolly_rhino_tail_fossil", "woolly_rhino_tail");

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "woolly_rhino_body", ChimeraPartCategory.BODY, SkeletonPartType.HULKING_BODY,
            "woolly_rhino_body", "woolly_rhino_skeleton", () -> WOOLLY_RHINO_BODY_FOSSIL.get()
        ).connections(-28.0F, -20.0F, -27.0F, 20.0F, -42.0F, -4.0F)
         .bounds(-1.15D, 0.001D, -1.35D, 1.15D, 2.70D, 1.35D)
         .bodyStats(0.23D, 10.5D, 0.90D, 0.45D, 1.25F)
         .flags(AbilityFlag.FREEZE_IMMUNE, AbilityFlag.TRAMPLE).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "woolly_rhino_head", ChimeraPartCategory.HEAD, SkeletonPartType.SHIELDED_HEAD,
            "woolly_rhino_head", "woolly_rhino_skull", () -> WOOLLY_RHINO_HEAD_FOSSIL.get()
        ).bounds(-0.65D, -0.65D, 0.0D, 0.65D, 1.45D, 2.20D)
         .headStats(13.5D, 2.0D, 3.6D, 1.25D, 16)
         .flags(AbilityFlag.HEAVY_KNOCKBACK, AbilityFlag.LUNGE_SNAP).build());

        PrimordialRegistry.registerPart(PrimordialPartDef.builder(
            "woolly_rhino_tail", ChimeraPartCategory.TAIL, SkeletonPartType.STUBBY_TAIL,
            "woolly_rhino_tail", "woolly_rhino_tail_fossil", () -> WOOLLY_RHINO_TAIL_FOSSIL.get()
        ).bounds(-0.25D, -0.65D, -1.15D, 0.25D, 0.25D, 0.0D)
         .tailStats(0.5D, 0.6D)
         .flags(AbilityFlag.TAIL_KNOCKBACK, AbilityFlag.FREEZE_IMMUNE_TAIL).build());
    }

    public static void registerClient() {
        ModelLayerLocation mmBody  = PrimordialClientRegistry.registerLayer("chimera/mammoth_body", MammothBodyModel::createLayer);
        ModelLayerLocation mmHead  = PrimordialClientRegistry.registerLayer("chimera/mammoth_head", MammothHeadModel::createLayer);
        ModelLayerLocation mmTail  = PrimordialClientRegistry.registerLayer("chimera/mammoth_tail", MammothTailModel::createLayer);

        ModelLayerLocation stBody  = PrimordialClientRegistry.registerLayer("chimera/sabertooth_body", SabertoothBodyModel::createLayer);
        ModelLayerLocation stHead  = PrimordialClientRegistry.registerLayer("chimera/sabertooth_head", SabertoothHeadModel::createLayer);
        ModelLayerLocation stTail  = PrimordialClientRegistry.registerLayer("chimera/sabertooth_tail", SabertoothTailModel::createLayer);

        ModelLayerLocation wrBody  = PrimordialClientRegistry.registerLayer("chimera/woolly_rhino_body", WoollyRhinoBodyModel::createLayer);
        ModelLayerLocation wrHead  = PrimordialClientRegistry.registerLayer("chimera/woolly_rhino_head", WoollyRhinoHeadModel::createLayer);
        ModelLayerLocation wrTail  = PrimordialClientRegistry.registerLayer("chimera/woolly_rhino_tail", WoollyRhinoTailModel::createLayer);

        ModelLayerLocation mmSBody = PrimordialClientRegistry.registerLayer("skeleton/mammoth_body", MammothSkeletonBodyModel::createLayer);
        ModelLayerLocation mmSHead = PrimordialClientRegistry.registerLayer("skeleton/mammoth_head", MammothSkullModel::createLayer);
        ModelLayerLocation mmSTail = PrimordialClientRegistry.registerLayer("skeleton/mammoth_tail", MammothTailFossilModel::createLayer);

        ModelLayerLocation stSBody = PrimordialClientRegistry.registerLayer("skeleton/sabertooth_body", SabertoothSkeletonBodyModel::createLayer);
        ModelLayerLocation stSHead = PrimordialClientRegistry.registerLayer("skeleton/sabertooth_head", SabertoothSkullModel::createLayer);
        ModelLayerLocation stSTail = PrimordialClientRegistry.registerLayer("skeleton/sabertooth_tail", SabertoothTailFossilModel::createLayer);

        ModelLayerLocation wrSBody = PrimordialClientRegistry.registerLayer("skeleton/woolly_rhino_body", WoollyRhinoSkeletonBodyModel::createLayer);
        ModelLayerLocation wrSHead = PrimordialClientRegistry.registerLayer("skeleton/woolly_rhino_head", WoollyRhinoSkullModel::createLayer);
        ModelLayerLocation wrSTail = PrimordialClientRegistry.registerLayer("skeleton/woolly_rhino_tail", WoollyRhinoTailFossilModel::createLayer);

        PrimordialClientRegistry.registerBodyModel("mammoth_body", ctx -> new MammothBodyModel(ctx.bakeLayer(mmBody)));
        PrimordialClientRegistry.registerHeadModel("mammoth_head", ctx -> new MammothHeadModel(ctx.bakeLayer(mmHead)));
        PrimordialClientRegistry.registerTailModel("mammoth_tail", ctx -> new MammothTailModel(ctx.bakeLayer(mmTail)));

        PrimordialClientRegistry.registerBodyModel("sabertooth_body", ctx -> new SabertoothBodyModel(ctx.bakeLayer(stBody)));
        PrimordialClientRegistry.registerHeadModel("sabertooth_head", ctx -> new SabertoothHeadModel(ctx.bakeLayer(stHead)));
        PrimordialClientRegistry.registerTailModel("sabertooth_tail", ctx -> new SabertoothTailModel(ctx.bakeLayer(stTail)));

        PrimordialClientRegistry.registerBodyModel("woolly_rhino_body", ctx -> new WoollyRhinoBodyModel(ctx.bakeLayer(wrBody)));
        PrimordialClientRegistry.registerHeadModel("woolly_rhino_head", ctx -> new WoollyRhinoHeadModel(ctx.bakeLayer(wrHead)));
        PrimordialClientRegistry.registerTailModel("woolly_rhino_tail", ctx -> new WoollyRhinoTailModel(ctx.bakeLayer(wrTail)));

        PrimordialClientRegistry.registerSkeletonModel("mammoth_body", ctx -> new MammothSkeletonBodyModel(ctx.bakeLayer(mmSBody)));
        PrimordialClientRegistry.registerSkeletonModel("mammoth_head", ctx -> new MammothSkullModel(ctx.bakeLayer(mmSHead)));
        PrimordialClientRegistry.registerSkeletonModel("mammoth_tail", ctx -> new MammothTailFossilModel(ctx.bakeLayer(mmSTail)));

        PrimordialClientRegistry.registerSkeletonModel("sabertooth_body", ctx -> new SabertoothSkeletonBodyModel(ctx.bakeLayer(stSBody)));
        PrimordialClientRegistry.registerSkeletonModel("sabertooth_head", ctx -> new SabertoothSkullModel(ctx.bakeLayer(stSHead)));
        PrimordialClientRegistry.registerSkeletonModel("sabertooth_tail", ctx -> new SabertoothTailFossilModel(ctx.bakeLayer(stSTail)));

        PrimordialClientRegistry.registerSkeletonModel("woolly_rhino_body", ctx -> new WoollyRhinoSkeletonBodyModel(ctx.bakeLayer(wrSBody)));
        PrimordialClientRegistry.registerSkeletonModel("woolly_rhino_head", ctx -> new WoollyRhinoSkullModel(ctx.bakeLayer(wrSHead)));
        PrimordialClientRegistry.registerSkeletonModel("woolly_rhino_tail", ctx -> new WoollyRhinoTailFossilModel(ctx.bakeLayer(wrSTail)));
    }
}
