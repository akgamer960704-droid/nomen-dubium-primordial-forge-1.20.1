package com.primordial.nomendubium.common;

import java.util.function.Supplier;
import net.minecraft.world.item.Item;

public record PrimordialCosmeticDef(
    String id,
    CosmeticSlot slot,
    String livingTexture,
    String skeletonTexture,
    Supplier<Item> itemSupplier
) {
    public Item item() {
        return this.itemSupplier.get();
    }
}
