package com.primordial.nomendubium.mixin;

import com.primordial.nomendubium.common.CosmeticSlot;
import com.primordial.nomendubium.common.PrimordialChimera;
import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.common.PrimordialSkeletonPart;
import com.primordial.nomendubium.common.item.PrimordialCosmeticItem;
import com.primordial.nomendubium.common.item.PrimordialFossilItem;
import dev.xylonity.nomendubium.common.advancement.NomenDubiumAdvancements;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPaletteVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import dev.xylonity.nomendubium.registry.NomenDubiumEntities;
import java.util.Map;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SkeletonPartEntity.class)
public abstract class SkeletonPartEntityMixin extends Entity implements PrimordialSkeletonPart {

    @Unique private static final EntityDataAccessor<String> ND_PART = SynchedEntityData.defineId(SkeletonPartEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_COSM_HEAD = SynchedEntityData.defineId(SkeletonPartEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_COSM_BODY = SynchedEntityData.defineId(SkeletonPartEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_COSM_TAIL = SynchedEntityData.defineId(SkeletonPartEntity.class, EntityDataSerializers.STRING);

    @Shadow(remap = false) @Final private Map<ChimeraPartCategory, UUID> attachments;
    @Shadow(remap = false) public abstract SkeletonPartType getPartType();
    @Shadow(remap = false) public abstract void setPartType(@Nullable SkeletonPartType partType);
    @Shadow(remap = false) public abstract void setParentBody(SkeletonPartEntity parent);
    @Shadow(remap = false) private boolean isReviving() { throw new AssertionError(); }
    @Shadow(remap = false) private void refreshBoundingBox() { throw new AssertionError(); }
    @Shadow(remap = false) private void returnFossil(@Nullable Player player) { throw new AssertionError(); }
    @Shadow(remap = false) private SkeletonPartEntity getAttachedPart(ChimeraPartCategory category) { throw new AssertionError(); }
    @Shadow(remap = false) private SkeletonPartEntity getParentBody() { throw new AssertionError(); }
    @Shadow(remap = false) private void playPlaceSound() { throw new AssertionError(); }

    protected SkeletonPartEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void ndPrimordial$defineSynchedData(CallbackInfo ci) {
        this.entityData.define(ND_PART, "");
        this.entityData.define(ND_COSM_HEAD, "");
        this.entityData.define(ND_COSM_BODY, "");
        this.entityData.define(ND_COSM_TAIL, "");
    }

    @Inject(method = "onSyncedDataUpdated", at = @At("TAIL"))
    private void ndPrimordial$onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor, CallbackInfo ci) {
        if (ND_PART.equals(dataAccessor)) {
            this.refreshBoundingBox();
        }
    }

    @Inject(method = "setPartType", at = @At("HEAD"), remap = false)
    private void ndPrimordial$clearAddonPartOnVanillaSet(@Nullable SkeletonPartType partType, CallbackInfo ci) {
        this.entityData.set(ND_PART, "");
    }

    @Inject(method = "makeBoundingBox", at = @At("HEAD"), cancellable = true)
    private void ndPrimordial$makeBoundingBox(CallbackInfoReturnable<AABB> cir) {
        final PrimordialPartDef addonPart = this.ndPrimordial$getAddonPart();
        if (addonPart != null) {
            cir.setReturnValue(addonPart.interactionBox(this.position(), this.getYRot()));
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void ndPrimordial$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        final String part = this.entityData.get(ND_PART);
        if (!part.isEmpty()) tag.putString("nd_p_part", part);
        if (!this.entityData.get(ND_COSM_HEAD).isEmpty()) tag.putString("nd_p_cosm_head", this.entityData.get(ND_COSM_HEAD));
        if (!this.entityData.get(ND_COSM_BODY).isEmpty()) tag.putString("nd_p_cosm_body", this.entityData.get(ND_COSM_BODY));
        if (!this.entityData.get(ND_COSM_TAIL).isEmpty()) tag.putString("nd_p_cosm_tail", this.entityData.get(ND_COSM_TAIL));
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void ndPrimordial$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("nd_p_part")) {
            this.entityData.set(ND_PART, tag.getString("nd_p_part"));
            this.refreshBoundingBox();
        }
        if (tag.contains("nd_p_cosm_head")) this.entityData.set(ND_COSM_HEAD, tag.getString("nd_p_cosm_head"));
        if (tag.contains("nd_p_cosm_body")) this.entityData.set(ND_COSM_BODY, tag.getString("nd_p_cosm_body"));
        if (tag.contains("nd_p_cosm_tail")) this.entityData.set(ND_COSM_TAIL, tag.getString("nd_p_cosm_tail"));
    }

    @Inject(method = "fossilStack", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndPrimordial$fossilStack(CallbackInfoReturnable<ItemStack> cir) {
        final PrimordialPartDef addonPart = this.ndPrimordial$getAddonPart();
        if (addonPart != null) {
            cir.setReturnValue(new ItemStack(addonPart.item()));
        }
    }

    @Inject(method = "removeAttachedParts", at = @At("HEAD"), remap = false)
    private void ndPrimordial$returnCosmeticsOnDismantle(@Nullable Player player, CallbackInfo ci) {
        for (CosmeticSlot slot : CosmeticSlot.values()) {
            final PrimordialCosmeticDef cosmetic = this.ndPrimordial$getCosmetic(slot);
            if (cosmetic != null) {
                this.ndPrimordial$setCosmetic(slot, null);
                if (player == null || !player.isCreative()) {
                    final ItemStack stack = new ItemStack(cosmetic.item());
                    if (player != null && player.getInventory().add(stack)) {
                        continue;
                    }
                    if (this.level() instanceof ServerLevel) {
                        this.spawnAtLocation(stack);
                    }
                }
            }
        }
    }

    @Inject(method = "moveTo(Ldev/xylonity/nomendubium/common/entity/SkeletonPartEntity;)V", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndPrimordial$moveToAddonParent(SkeletonPartEntity parent, CallbackInfo ci) {
        final PrimordialPartDef parentAddon = ((PrimordialSkeletonPart) parent).ndPrimordial$getAddonPart();
        if (parentAddon == null) {
            return;
        }
        final PrimordialPartDef selfAddon = this.ndPrimordial$getAddonPart();
        final ChimeraPartCategory myCategory = selfAddon != null ? selfAddon.category() : this.getPartType().category();
        final Vec3 targetPos = parent.position().add(parentAddon.attachmentOffset(myCategory, parent.getYRot()));
        if (targetPos.distanceToSqr(this.position()) > 1.0E-8D) {
            this.setPos(targetPos);
        }
        if (Float.compare(this.getYRot(), parent.getYRot()) != 0) {
            this.setYRot(parent.getYRot());
        }
        if (this.getXRot() != 0.0F) {
            this.setXRot(0.0F);
        }
        ci.cancel();
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void ndPrimordial$interactWithAddonItems(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        final ItemStack heldItem = player.getItemInHand(hand);

        // 1. Core Addon Fossil Item
        if (heldItem.getItem() instanceof PrimordialFossilItem addonFossil) {
            final PrimordialPartDef heldPart = addonFossil.getPartDef();
            if (heldPart == null || heldPart.isBody()) {
                return;
            }
            final SkeletonPartEntity body = this.getPartType().isBody() ? (SkeletonPartEntity) (Object) this : this.getParentBody();
            if (body == null) {
                return;
            }
            final PrimordialSkeletonPart bodyAddon = (PrimordialSkeletonPart) body;
            if (bodyAddon.ndPrimordial$isReviving()) {
                cir.setReturnValue(this.level().isClientSide() ? InteractionResult.SUCCESS : InteractionResult.CONSUME);
                return;
            }
            if (this.level().isClientSide()) {
                cir.setReturnValue(InteractionResult.SUCCESS);
                return;
            }
            final boolean attached = bodyAddon.ndPrimordial$attachOrReplaceAddon(player, heldItem, heldPart);
            cir.setReturnValue(attached ? InteractionResult.CONSUME : InteractionResult.FAIL);
            return;
        }

        // 2. Optional Cosmetic Fossil Item (never affects revival!)
        if (heldItem.getItem() instanceof PrimordialCosmeticItem cosmeticItem) {
            final PrimordialCosmeticDef cosmetic = cosmeticItem.getCosmeticDef();
            if (cosmetic == null) {
                return;
            }
            final SkeletonPartEntity body = this.getPartType().isBody() ? (SkeletonPartEntity) (Object) this : this.getParentBody();
            if (body == null) {
                return;
            }
            final PrimordialSkeletonPart bodyAddon = (PrimordialSkeletonPart) body;
            if (bodyAddon.ndPrimordial$isReviving()) {
                cir.setReturnValue(this.level().isClientSide() ? InteractionResult.SUCCESS : InteractionResult.CONSUME);
                return;
            }
            if (this.level().isClientSide()) {
                cir.setReturnValue(InteractionResult.SUCCESS);
                return;
            }
            final boolean attached = bodyAddon.ndPrimordial$attachOrReplaceCosmetic(player, heldItem, cosmetic);
            cir.setReturnValue(attached ? InteractionResult.CONSUME : InteractionResult.FAIL);
        }
    }

    @Override @Nullable public SkeletonPartEntity ndPrimordial$getParentBody() { return this.getParentBody(); }
    @Override public boolean ndPrimordial$isReviving() { return this.isReviving(); }
    @Override public void ndPrimordial$returnFossilToPlayer(@Nullable Player player) { this.returnFossil(player); }
    @Override public void ndPrimordial$playPlaceSound() { this.playPlaceSound(); }

    @Override
    public boolean ndPrimordial$attachOrReplaceAddon(Player player, ItemStack heldItem, PrimordialPartDef newPart) {
        if (!this.getPartType().isBody() || newPart.isBody() || this.isReviving()) {
            return false;
        }
        final SkeletonPartEntity self = (SkeletonPartEntity) (Object) this;
        final ChimeraPartCategory category = newPart.category();
        final SkeletonPartEntity existing = this.getAttachedPart(category);

        if (existing != null) {
            final PrimordialSkeletonPart existingAddon = (PrimordialSkeletonPart) existing;
            existingAddon.ndPrimordial$returnFossilToPlayer(player);
            existing.setPartType(newPart.fallbackSkeletonType());
            existingAddon.ndPrimordial$setAddonPart(newPart);
            existing.setParentBody(self);
            existingAddon.ndPrimordial$playPlaceSound();
        } else {
            final SkeletonPartEntity attachment = new SkeletonPartEntity(NomenDubiumEntities.SKELETON_PART.get(), this.level());
            attachment.setPartType(newPart.fallbackSkeletonType());
            final PrimordialSkeletonPart attachmentAddon = (PrimordialSkeletonPart) attachment;
            attachmentAddon.ndPrimordial$setAddonPart(newPart);
            attachment.setYRot(this.getYRot());
            attachment.setParentBody(self);

            this.attachments.put(category, attachment.getUUID());
            this.level().addFreshEntity(attachment);
            attachmentAddon.ndPrimordial$playPlaceSound();
        }

        if (!player.getAbilities().instabuild) {
            heldItem.shrink(1);
        }
        if (this.getAttachedPart(ChimeraPartCategory.HEAD) != null && this.getAttachedPart(ChimeraPartCategory.TAIL) != null) {
            NomenDubiumAdvancements.award(player, NomenDubiumAdvancements.ASSEMBLE_SKELETON);
        }
        return true;
    }

    @Override
    public boolean ndPrimordial$attachOrReplaceCosmetic(Player player, ItemStack heldItem, PrimordialCosmeticDef cosmetic) {
        if (!this.getPartType().isBody() || this.isReviving()) {
            return false;
        }
        final PrimordialCosmeticDef existing = this.ndPrimordial$getCosmetic(cosmetic.slot());
        if (existing != null && !player.getAbilities().instabuild) {
            final ItemStack oldStack = new ItemStack(existing.item());
            if (!player.getInventory().add(oldStack) && this.level() instanceof ServerLevel) {
                this.spawnAtLocation(oldStack);
            }
        }
        this.ndPrimordial$setCosmetic(cosmetic.slot(), cosmetic);
        this.playPlaceSound();
        if (!player.getAbilities().instabuild) {
            heldItem.shrink(1);
        }
        return true;
    }

    @Redirect(
        method = "transformIntoChimera",
        at = @At(
            value = "INVOKE",
            target = "Ldev/xylonity/nomendubium/common/entity/ChimeraEntity;setPaletteVariant(Ldev/xylonity/nomendubium/common/entity/variant/ChimeraPaletteVariant;)V"
        ),
        remap = false
    )
    private void ndPrimordial$copyAddonAndCosmeticsOnRevive(ChimeraEntity chimera, ChimeraPaletteVariant palette) {
        chimera.setPaletteVariant(palette);

        final PrimordialChimera pChimera = (PrimordialChimera) chimera;
        pChimera.ndPrimordial$setAddonBody(this.ndPrimordial$getAddonPart());

        final SkeletonPartEntity head = this.getAttachedPart(ChimeraPartCategory.HEAD);
        if (head != null) {
            pChimera.ndPrimordial$setAddonHead(((PrimordialSkeletonPart) head).ndPrimordial$getAddonPart());
        }

        final SkeletonPartEntity tail = this.getAttachedPart(ChimeraPartCategory.TAIL);
        if (tail != null) {
            pChimera.ndPrimordial$setAddonTail(((PrimordialSkeletonPart) tail).ndPrimordial$getAddonPart());
        }

        // Carry over all optional cosmetic fossils onto the newly revived living Chimera!
        for (CosmeticSlot slot : CosmeticSlot.values()) {
            pChimera.ndPrimordial$setCosmetic(slot, this.ndPrimordial$getCosmetic(slot));
        }
    }

    @Override @Nullable public PrimordialPartDef ndPrimordial$getAddonPart() { return PrimordialRegistry.getPart(this.entityData.get(ND_PART)); }
    @Override public void ndPrimordial$setAddonPart(@Nullable PrimordialPartDef part) {
        this.entityData.set(ND_PART, part == null ? "" : part.id());
        this.refreshBoundingBox();
    }
    @Override public boolean ndPrimordial$hasAddonPart() { return !this.entityData.get(ND_PART).isEmpty(); }

    @Override @Nullable
    public PrimordialCosmeticDef ndPrimordial$getCosmetic(CosmeticSlot slot) {
        return switch (slot) {
            case HEAD -> PrimordialRegistry.getCosmetic(this.entityData.get(ND_COSM_HEAD));
            case BODY -> PrimordialRegistry.getCosmetic(this.entityData.get(ND_COSM_BODY));
            case TAIL -> PrimordialRegistry.getCosmetic(this.entityData.get(ND_COSM_TAIL));
        };
    }

    @Override
    public void ndPrimordial$setCosmetic(CosmeticSlot slot, @Nullable PrimordialCosmeticDef cosmetic) {
        final String id = cosmetic == null ? "" : cosmetic.id();
        switch (slot) {
            case HEAD -> this.entityData.set(ND_COSM_HEAD, id);
            case BODY -> this.entityData.set(ND_COSM_BODY, id);
            case TAIL -> this.entityData.set(ND_COSM_TAIL, id);
        }
    }

    @Override
    public boolean ndPrimordial$hasAnyCosmetic() {
        return !this.entityData.get(ND_COSM_HEAD).isEmpty()
            || !this.entityData.get(ND_COSM_BODY).isEmpty()
            || !this.entityData.get(ND_COSM_TAIL).isEmpty();
    }
}
