package com.primordial.nomendubium.client;

import com.primordial.nomendubium.NomenDubiumPrimordial;
import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public final class PrimordialClientRegistry {

    public record LayerEntry(ModelLayerLocation location, Supplier<LayerDefinition> definition) {}

    private static final List<LayerEntry> LAYERS = new ArrayList<>();
    private static final Map<String, Function<EntityRendererProvider.Context, ChimeraBodyModel>> BODY_FACTORIES = new LinkedHashMap<>();
    private static final Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> HEAD_FACTORIES = new LinkedHashMap<>();
    private static final Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> TAIL_FACTORIES = new LinkedHashMap<>();
    private static final Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>>> SKELETON_FACTORIES = new LinkedHashMap<>();

    private static final Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> LIVING_COSMETIC_FACTORIES = new LinkedHashMap<>();
    private static final Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>>> SKELETON_COSMETIC_FACTORIES = new LinkedHashMap<>();

    private PrimordialClientRegistry() {}

    public static ModelLayerLocation registerLayer(String path, Supplier<LayerDefinition> definition) {
        final ModelLayerLocation loc = new ModelLayerLocation(NomenDubiumPrimordial.id(path), "main");
        LAYERS.add(new LayerEntry(loc, definition));
        return loc;
    }

    public static void registerBodyModel(String partId, Function<EntityRendererProvider.Context, ChimeraBodyModel> factory) {
        BODY_FACTORIES.put(partId, factory);
    }

    public static void registerHeadModel(String partId, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>> factory) {
        HEAD_FACTORIES.put(partId, factory);
    }

    public static void registerTailModel(String partId, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>> factory) {
        TAIL_FACTORIES.put(partId, factory);
    }

    public static void registerSkeletonModel(String partId, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>> factory) {
        SKELETON_FACTORIES.put(partId, factory);
    }

    public static void registerCosmeticModels(
        String cosmeticId,
        Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>> livingFactory,
        Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>> skeletonFactory
    ) {
        LIVING_COSMETIC_FACTORIES.put(cosmeticId, livingFactory);
        SKELETON_COSMETIC_FACTORIES.put(cosmeticId, skeletonFactory);
    }

    public static List<LayerEntry> getLayers() { return Collections.unmodifiableList(LAYERS); }
    public static Map<String, Function<EntityRendererProvider.Context, ChimeraBodyModel>> getBodyFactories() { return Collections.unmodifiableMap(BODY_FACTORIES); }
    public static Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> getHeadFactories() { return Collections.unmodifiableMap(HEAD_FACTORIES); }
    public static Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> getTailFactories() { return Collections.unmodifiableMap(TAIL_FACTORIES); }
    public static Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>>> getSkeletonFactories() { return Collections.unmodifiableMap(SKELETON_FACTORIES); }
    public static Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> getLivingCosmeticFactories() { return Collections.unmodifiableMap(LIVING_COSMETIC_FACTORIES); }
    public static Map<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>>> getSkeletonCosmeticFactories() { return Collections.unmodifiableMap(SKELETON_COSMETIC_FACTORIES); }
}
