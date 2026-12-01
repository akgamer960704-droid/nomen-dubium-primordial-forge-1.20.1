package com.primordial.nomendubium.common;

import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public interface PrimordialSkeletonPart {
    @Nullable PrimordialPartDef ndPrimordial$getAddonPart();
    void ndPrimordial$setAddonPart(@Nullable PrimordialPartDef part);
    boolean ndPrimordial$hasAddonPart();

    @Nullable PrimordialCosmeticDef ndPrimordial$getCosmetic(CosmeticSlot slot);
    void ndPrimordial$setCosmetic(CosmeticSlot slot, @Nullable PrimordialCosmeticDef cosmetic);
    boolean ndPrimordial$hasAnyCosmetic();

    @Nullable SkeletonPartEntity ndPrimordial$getParentBody();
    boolean ndPrimordial$isReviving();
    boolean ndPrimordial$attachOrReplaceAddon(Player player, ItemStack heldItem, PrimordialPartDef newPart);
    boolean ndPrimordial$attachOrReplaceCosmetic(Player player, ItemStack heldItem, PrimordialCosmeticDef cosmetic);
    void ndPrimordial$returnFossilToPlayer(@Nullable Player player);
    void ndPrimordial$playPlaceSound();
}
