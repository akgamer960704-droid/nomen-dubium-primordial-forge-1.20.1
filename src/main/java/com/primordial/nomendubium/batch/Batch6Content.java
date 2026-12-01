package com.primordial.nomendubium.batch;

import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.model.cosmetic.BodyCosmeticLivingModel;
import com.primordial.nomendubium.client.model.cosmetic.BodyTailCosmeticLayers;
import com.primordial.nomendubium.client.model.cosmetic.CosmeticSkeletonModel;
import com.primordial.nomendubium.client.model.cosmetic.TailCosmeticLivingModel;
import com.primordial.nomendubium.common.CosmeticSlot;
import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.registry.PrimordialItems;
import java.util.function.Supplier;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

public final class Batch6Content {

    // 5 Body/Back Cosmetic Fossils
    public static RegistryObject<Item> COSMETIC_STEGOSAURUS_PLATES;
    public static RegistryObject<Item> COSMETIC_MEGALODON_FIN;
    public static RegistryObject<Item> COSMETIC_SPINOSAURUS_SAIL;
    public static RegistryObject<Item> COSMETIC_SHAGGY_MANE;
    public static RegistryObject<Item> COSMETIC_ANKYLOSAUR_SPIKES;

    // 1 Tail Cosmetic Fossil
    public static RegistryObject<Item> COSMETIC_THAGOMIZER_SPIKES;

    public static void registerCommon() {
        COSMETIC_STEGOSAURUS_PLATES = registerCosmetic("cosmetic_stegosaurus_plates", CosmeticSlot.BODY);
        COSMETIC_MEGALODON_FIN      = registerCosmetic("cosmetic_megalodon_fin", CosmeticSlot.BODY);
        COSMETIC_SPINOSAURUS_SAIL   = registerCosmetic("cosmetic_spinosaurus_sail", CosmeticSlot.BODY);
        COSMETIC_SHAGGY_MANE        = registerCosmetic("cosmetic_shaggy_mane", CosmeticSlot.BODY);
        COSMETIC_ANKYLOSAUR_SPIKES  = registerCosmetic("cosmetic_ankylosaur_spikes", CosmeticSlot.BODY);

        COSMETIC_THAGOMIZER_SPIKES  = registerCosmetic("cosmetic_thagomizer_spikes", CosmeticSlot.TAIL);
    }

    private static RegistryObject<Item> registerCosmetic(String id, CosmeticSlot slot) {
        final RegistryObject<Item> item = PrimordialItems.registerCosmeticItem(id, id);
        PrimordialRegistry.registerCosmetic(new PrimordialCosmeticDef(
            id, slot, id, id + "_fossil", item
        ));
        return item;
    }

    public static void registerClient() {
        registerBodyCosmeticLayer("cosmetic_stegosaurus_plates", BodyTailCosmeticLayers::createStegosaurusPlatesLayer);
        registerBodyCosmeticLayer("cosmetic_megalodon_fin", BodyTailCosmeticLayers::createMegalodonFinLayer);
        registerBodyCosmeticLayer("cosmetic_spinosaurus_sail", BodyTailCosmeticLayers::createSpinosaurusSailLayer);
        registerBodyCosmeticLayer("cosmetic_shaggy_mane", BodyTailCosmeticLayers::createShaggyManeLayer);
        registerBodyCosmeticLayer("cosmetic_ankylosaur_spikes", BodyTailCosmeticLayers::createAnkylosaurSpikesLayer);

        registerTailCosmeticLayer("cosmetic_thagomizer_spikes", BodyTailCosmeticLayers::createThagomizerSpikesLayer);
    }

    private static void registerBodyCosmeticLayer(String id, Supplier<LayerDefinition> def) {
        final ModelLayerLocation loc = PrimordialClientRegistry.registerLayer("cosmetic/" + id, def);
        PrimordialClientRegistry.registerCosmeticModels(
            id,
            ctx -> new BodyCosmeticLivingModel(ctx.bakeLayer(loc)),
            ctx -> new CosmeticSkeletonModel(ctx.bakeLayer(loc))
        );
    }

    private static void registerTailCosmeticLayer(String id, Supplier<LayerDefinition> def) {
        final ModelLayerLocation loc = PrimordialClientRegistry.registerLayer("cosmetic/" + id, def);
        PrimordialClientRegistry.registerCosmeticModels(
            id,
            ctx -> new TailCosmeticLivingModel(ctx.bakeLayer(loc)),
            ctx -> new CosmeticSkeletonModel(ctx.bakeLayer(loc))
        );
    }
}
