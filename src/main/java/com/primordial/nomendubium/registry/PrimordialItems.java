package com.primordial.nomendubium.registry;

import com.primordial.nomendubium.NomenDubiumPrimordial;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.common.item.PrimordialCosmeticItem;
import com.primordial.nomendubium.common.item.PrimordialFossilItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class PrimordialItems {

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, NomenDubiumPrimordial.MOD_ID);

    private PrimordialItems() {}

    public static RegistryObject<Item> registerFossilItem(String itemName, String partId) {
        final RegistryObject<Item> obj = ITEMS.register(
            itemName,
            () -> new PrimordialFossilItem(partId, new Item.Properties().stacksTo(1))
        );
        PrimordialRegistry.addCoreTabItem(obj);
        return obj;
    }

    public static RegistryObject<Item> registerCosmeticItem(String itemName, String cosmeticId) {
        final RegistryObject<Item> obj = ITEMS.register(
            itemName,
            () -> new PrimordialCosmeticItem(cosmeticId, new Item.Properties().stacksTo(1))
        );
        PrimordialRegistry.addCosmeticTabItem(obj);
        return obj;
    }
}
