package com.primordial.nomendubium.registry;

import com.primordial.nomendubium.NomenDubiumPrimordial;
import com.primordial.nomendubium.common.PrimordialRegistry;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class PrimordialCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NomenDubiumPrimordial.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CORE_FOSSILS_TAB = CREATIVE_TABS.register("primordial_fossils", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("creativetab.nd_primordial.fossils"))
            .icon(() -> {
                final List<Supplier<Item>> items = PrimordialRegistry.getCoreTabItems();
                return items.isEmpty() ? new ItemStack(Items.BONE) : new ItemStack(items.get(0).get());
            })
            .displayItems((parameters, output) -> {
                for (Supplier<Item> entry : PrimordialRegistry.getCoreTabItems()) {
                    output.accept(entry.get());
                }
            })
            .build()
    );

    public static final RegistryObject<CreativeModeTab> COSMETICS_TAB = CREATIVE_TABS.register("primordial_cosmetics", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("creativetab.nd_primordial.cosmetics"))
            .icon(() -> {
                final List<Supplier<Item>> cosmetics = PrimordialRegistry.getCosmeticTabItems();
                if (!cosmetics.isEmpty()) {
                    return new ItemStack(cosmetics.get(0).get());
                }
                final List<Supplier<Item>> core = PrimordialRegistry.getCoreTabItems();
                return core.isEmpty() ? new ItemStack(Items.BONE) : new ItemStack(core.get(core.size() - 1).get());
            })
            .displayItems((parameters, output) -> {
                for (Supplier<Item> entry : PrimordialRegistry.getCosmeticTabItems()) {
                    output.accept(entry.get());
                }
            })
            .build()
    );
}
