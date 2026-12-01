package com.primordial.nomendubium.common;

import org.jetbrains.annotations.Nullable;

public interface PrimordialChimera {
    @Nullable PrimordialPartDef ndPrimordial$getAddonBody();
    void ndPrimordial$setAddonBody(@Nullable PrimordialPartDef part);

    @Nullable PrimordialPartDef ndPrimordial$getAddonHead();
    void ndPrimordial$setAddonHead(@Nullable PrimordialPartDef part);

    @Nullable PrimordialPartDef ndPrimordial$getAddonTail();
    void ndPrimordial$setAddonTail(@Nullable PrimordialPartDef part);

    @Nullable PrimordialCosmeticDef ndPrimordial$getCosmetic(CosmeticSlot slot);
    void ndPrimordial$setCosmetic(CosmeticSlot slot, @Nullable PrimordialCosmeticDef cosmetic);

    boolean ndPrimordial$hasAnyCustomVisual();

    float ndPrimordial$getAttachmentScale();

    float ndPrimordial$getAddonAttackProgress(float partialTick);

    float ndPrimordial$getFlightAnimation(float partialTick);

    float ndPrimordial$getSwimAnimation(float partialTick);
}
