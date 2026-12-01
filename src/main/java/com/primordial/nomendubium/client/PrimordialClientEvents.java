package com.primordial.nomendubium.client;

import com.primordial.nomendubium.NomenDubiumPrimordial;
import com.primordial.nomendubium.batch.BatchLoader;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = NomenDubiumPrimordial.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class PrimordialClientEvents {

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        BatchLoader.initClient();
        for (PrimordialClientRegistry.LayerEntry entry : PrimordialClientRegistry.getLayers()) {
            event.registerLayerDefinition(entry.location(), entry.definition());
        }
    }
}
