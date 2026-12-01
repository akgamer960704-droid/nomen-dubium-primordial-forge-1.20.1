package com.primordial.nomendubium;

import com.primordial.nomendubium.batch.BatchLoader;
import com.primordial.nomendubium.registry.PrimordialCreativeTabs;
import com.primordial.nomendubium.registry.PrimordialItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(NomenDubiumPrimordial.MOD_ID)
public final class NomenDubiumPrimordial {

    public static final String MOD_ID = "nd_primordial";
    public static final Logger LOGGER = LoggerFactory.getLogger("Nomen Dubium: Primordial");

    public NomenDubiumPrimordial() {
        // Discover and register all installed content batches (Parts 1..6) before DeferredRegister binds
        BatchLoader.initCommon();

        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        PrimordialItems.ITEMS.register(modEventBus);
        PrimordialCreativeTabs.CREATIVE_TABS.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
