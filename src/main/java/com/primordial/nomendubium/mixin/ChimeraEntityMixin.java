package com.primordial.nomendubium.mixin;

import com.primordial.nomendubium.common.AbilityFlag;
import com.primordial.nomendubium.common.CosmeticSlot;
import com.primordial.nomendubium.common.PrimordialChimera;
import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChimeraEntity.class)
public abstract class ChimeraEntityMixin extends TamableAnimal implements PrimordialChimera {

    @Unique private static final EntityDataAccessor<String> ND_BODY = SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_HEAD = SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_TAIL = SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_COSM_HEAD = SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_COSM_BODY = SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<String> ND_COSM_TAIL = SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<Boolean> ND_ATTACKING = SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.BOOLEAN);

    @Unique private static final int ND_ATTACK_DURATION = 10;

    @Unique private float ndPrimordial$attackAnim;
    @Unique private float ndPrimordial$attackAnimO;
    @Unique private int ndPrimordial$attackStartTick;
    @Unique private int ndPrimordial$attackEndTick;
    @Unique private int ndPrimordial$nextAttackTick;
    @Unique private boolean ndPrimordial$attackDamageApplied;

    @Unique private float ndPrimordial$flightAnim;
    @Unique private float ndPrimordial$flightAnimO;
    @Unique private float ndPrimordial$swimAnim;
    @Unique private float ndPrimordial$swimAnimO;

    @Shadow(remap = false)
    private float playerJumpPendingScale;

    @Shadow(remap = false)
    private void applyBodyAttributes() { throw new AssertionError(); }

    @Shadow(remap = false)
    private void applyCombatAttributes() { throw new AssertionError(); }

    @Shadow(remap = false)
    private void setAttributeBase(Attribute attribute, double value) { throw new AssertionError(); }

    @Shadow(remap = false)
    public abstract boolean isChimeraAlly(Entity entity);

    protected ChimeraEntityMixin(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void ndPrimordial$defineSynchedData(CallbackInfo ci) {
        this.entityData.define(ND_BODY, "");
        this.entityData.define(ND_HEAD, "");
        this.entityData.define(ND_TAIL, "");
        this.entityData.define(ND_COSM_HEAD, "");
        this.entityData.define(ND_COSM_BODY, "");
        this.entityData.define(ND_COSM_TAIL, "");
        this.entityData.define(ND_ATTACKING, false);
    }

    @Inject(method = "onSyncedDataUpdated", at = @At("TAIL"))
    private void ndPrimordial$onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor, CallbackInfo ci) {
        if (ND_BODY.equals(dataAccessor)) {
            this.applyBodyAttributes();
            this.refreshDimensions();
        } else if (ND_HEAD.equals(dataAccessor) || ND_TAIL.equals(dataAccessor)) {
            this.applyCombatAttributes();
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void ndPrimordial$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        ndPrimordial$putNonEmpty(tag, "nd_p_body", this.entityData.get(ND_BODY));
        ndPrimordial$putNonEmpty(tag, "nd_p_head", this.entityData.get(ND_HEAD));
        ndPrimordial$putNonEmpty(tag, "nd_p_tail", this.entityData.get(ND_TAIL));
        ndPrimordial$putNonEmpty(tag, "nd_p_cosm_head", this.entityData.get(ND_COSM_HEAD));
        ndPrimordial$putNonEmpty(tag, "nd_p_cosm_body", this.entityData.get(ND_COSM_BODY));
        ndPrimordial$putNonEmpty(tag, "nd_p_cosm_tail", this.entityData.get(ND_COSM_TAIL));
    }

    @Unique
    private static void ndPrimordial$putNonEmpty(CompoundTag tag, String key, String value) {
        if (value != null && !value.isEmpty()) {
            tag.putString(key, value);
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void ndPrimordial$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("nd_p_body")) this.entityData.set(ND_BODY, tag.getString("nd_p_body"));
        if (tag.contains("nd_p_head")) this.entityData.set(ND_HEAD, tag.getString("nd_p_head"));
        if (tag.contains("nd_p_tail")) this.entityData.set(ND_TAIL, tag.getString("nd_p_tail"));
        if (tag.contains("nd_p_cosm_head")) this.entityData.set(ND_COSM_HEAD, tag.getString("nd_p_cosm_head"));
        if (tag.contains("nd_p_cosm_body")) this.entityData.set(ND_COSM_BODY, tag.getString("nd_p_cosm_body"));
        if (tag.contains("nd_p_cosm_tail")) this.entityData.set(ND_COSM_TAIL, tag.getString("nd_p_cosm_tail"));

        if (this.ndPrimordial$hasAnyCustomVisual()) {
            this.applyBodyAttributes();
            this.applyCombatAttributes();
            this.refreshDimensions();
        }
    }

    @Inject(method = "getDimensions", at = @At("HEAD"), cancellable = true)
    private void ndPrimordial$getDimensions(Pose pose, CallbackInfoReturnable<EntityDimensions> cir) {
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        if (body != null) {
            cir.setReturnValue(body.entityDimensions());
        }
    }

    @Inject(method = "applyBodyAttributes", at = @At("TAIL"), remap = false)
    private void ndPrimordial$applyBodyAttributes(CallbackInfo ci) {
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();
        if (body == null && tail == null) {
            return;
        }
        if (body != null) {
            double speed = body.bodySpeed();
            double armor = body.bodyArmor();
            double kbRes = body.bodyKbResist();
            if (tail != null) {
                if (tail.hasFlag(AbilityFlag.SPEED_TAIL)) speed += 0.03D;
                if (tail.hasFlag(AbilityFlag.ARMOR_TAIL)) armor += 2.0D;
                if (tail.hasFlag(AbilityFlag.TAIL_KNOCKBACK)) kbRes = Math.min(1.0D, kbRes + 0.15D);
            }
            this.setAttributeBase(Attributes.MOVEMENT_SPEED, speed);
            this.setAttributeBase(Attributes.ARMOR, armor);
            this.setAttributeBase(Attributes.KNOCKBACK_RESISTANCE, kbRes);
            this.setAttributeBase(Attributes.JUMP_STRENGTH, body.bodyJump());
            this.setMaxUpStep(body.bodyStepHeight());
        } else if (tail != null) {
            if (tail.hasFlag(AbilityFlag.SPEED_TAIL)) {
                this.setAttributeBase(Attributes.MOVEMENT_SPEED, this.getAttributeBaseValue(Attributes.MOVEMENT_SPEED) + 0.03D);
            }
            if (tail.hasFlag(AbilityFlag.ARMOR_TAIL)) {
                this.setAttributeBase(Attributes.ARMOR, this.getAttributeBaseValue(Attributes.ARMOR) + 2.0D);
            }
        }
        this.applyCombatAttributes();
    }

    @Inject(method = "applyCombatAttributes", at = @At("TAIL"), remap = false)
    private void ndPrimordial$applyCombatAttributes(CallbackInfo ci) {
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef head = this.ndPrimordial$getAddonHead();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();
        if (body == null && head == null && tail == null) {
            return;
        }

        double damage = this.getAttributeBaseValue(Attributes.ATTACK_DAMAGE);
        double knockback = this.getAttributeBaseValue(Attributes.ATTACK_KNOCKBACK);

        if (head != null) {
            damage = head.headDamage();
            knockback += head.headKnockback();
        }
        if (body != null && body.bodyMeleeBonus() > 0.0D) {
            damage += body.bodyMeleeBonus();
        }
        if (tail != null) {
            damage += tail.tailDamageBonus();
            knockback += tail.tailKnockbackBonus();
        }

        this.setAttributeBase(Attributes.ATTACK_DAMAGE, damage);
        this.setAttributeBase(Attributes.ATTACK_KNOCKBACK, knockback);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void ndPrimordial$tick(CallbackInfo ci) {
        this.ndPrimordial$tickAnimations();

        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();

        // Aquatic breathing & rider underwater buffs
        if (body != null && body.hasFlag(AbilityFlag.AQUATIC_BREATHER)) {
            this.setAirSupply(this.getMaxAirSupply());
            if (!this.level().isClientSide() && this.isInWater() && this.getControllingPassenger() instanceof Player rider) {
                rider.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false, false));
                rider.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false, false));
            }
        }

        // Ice Age freeze immunity
        if ((body != null && body.hasFlag(AbilityFlag.FREEZE_IMMUNE)) || (tail != null && tail.hasFlag(AbilityFlag.FREEZE_IMMUNE_TAIL))) {
            this.setTicksFrozen(0);
        }

        if (!this.level().isClientSide()) {
            this.ndPrimordial$tickAddonAttack();
            if (body != null && body.hasFlag(AbilityFlag.TRAMPLE) && this.getDeltaMovement().horizontalDistanceSqr() > 0.015D) {
                this.ndPrimordial$tickTrample();
            }
            if (body != null && body.hasFlag(AbilityFlag.CANOPY_CLEAR) && this.getControllingPassenger() instanceof Player && this.tickCount % 6 == 0) {
                this.ndPrimordial$clearNearbyLeaves();
            }
        }
    }

    @Unique
    private void ndPrimordial$tickTrample() {
        final AABB box = this.getBoundingBox().inflate(0.45D, 0.1D, 0.45D);
        for (LivingEntity other : this.level().getEntitiesOfClass(LivingEntity.class, box, e -> e != this && !this.isChimeraAlly(e) && !this.hasPassenger(e))) {
            final Vec3 away = other.position().subtract(this.position()).multiply(1.0D, 0.0D, 1.0D);
            if (away.lengthSqr() > 1.0E-4D) {
                final Vec3 push = away.normalize().scale(0.32D);
                other.push(push.x, 0.12D, push.z);
            }
        }
    }

    @Unique
    private void ndPrimordial$clearNearbyLeaves() {
        final AABB area = this.getBoundingBox().inflate(0.6D, 0.5D, 0.6D);
        final BlockPos min = BlockPos.containing(area.minX, area.minY, area.minZ);
        final BlockPos max = BlockPos.containing(area.maxX, area.maxY, area.maxZ);
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            if (this.level().getBlockState(pos).is(BlockTags.LEAVES)) {
                this.level().destroyBlock(pos, true, this);
            }
        }
    }

    @Unique
    private void ndPrimordial$tickAnimations() {
        this.ndPrimordial$flightAnimO = this.ndPrimordial$flightAnim;
        final float flightTarget = (!this.onGround() && !this.isInWater()) ? 1.0F : 0.0F;
        this.ndPrimordial$flightAnim += Mth.clamp(flightTarget - this.ndPrimordial$flightAnim, -0.15F, 0.22F);

        this.ndPrimordial$swimAnimO = this.ndPrimordial$swimAnim;
        final float swimTarget = this.isInWater() ? 1.0F : 0.0F;
        this.ndPrimordial$swimAnim += Mth.clamp(swimTarget - this.ndPrimordial$swimAnim, -0.12F, 0.16F);

        if (!this.entityData.get(ND_ATTACKING)) {
            this.ndPrimordial$attackAnim = 0.0F;
            this.ndPrimordial$attackAnimO = 0.0F;
        } else {
            this.ndPrimordial$attackAnimO = this.ndPrimordial$attackAnim;
            this.ndPrimordial$attackAnim = Math.min(this.ndPrimordial$attackAnim + 1.0F, ND_ATTACK_DURATION);
        }
    }

    @Inject(method = "tickRidden", at = @At("TAIL"))
    private void ndPrimordial$tickRidden(Player player, Vec3 travelVector, CallbackInfo ci) {
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef head = this.ndPrimordial$getAddonHead();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();

        // 1. COOLDOWN-FREE HIGH-ALTITUDE FLIGHT (Haast's Eagle & Tapejara)
        if (body != null && body.hasFlag(AbilityFlag.FREE_FLIGHT)) {
            if (!this.onGround() && !this.isInWater()) {
                Vec3 motion = this.getDeltaMovement();
                final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
                final float pitchRad = player.getXRot() * Mth.DEG_TO_RAD;

                double nextX = motion.x;
                double nextY = motion.y;
                double nextZ = motion.z;

                if (travelVector.z > 0.0D) {
                    // Pitch-controlled 3D soaring flight: look up to climb endlessly, level to cruise, down to dive
                    final double cruiseSpeed = 0.44D;
                    final double horiz = Math.cos(pitchRad) * cruiseSpeed;
                    final double targetX = -Mth.sin(yawRad) * horiz;
                    final double targetZ = Mth.cos(yawRad) * horiz;
                    final double targetY = -Mth.sin(pitchRad) * 0.48D;
                    nextX = Mth.lerp(0.28D, motion.x, targetX);
                    nextZ = Mth.lerp(0.28D, motion.z, targetZ);
                    nextY = Mth.lerp(0.28D, motion.y, targetY);
                } else {
                    // Gentle aerial hover when idle in midair
                    nextX = motion.x * 0.86D;
                    nextZ = motion.z * 0.86D;
                    nextY = Math.max(motion.y * 0.80D, -0.05D);
                }

                // Instant zero-cooldown Spacebar vertical climb surge anytime in the sky!
                if (this.isControlledByLocalInstance() && this.playerJumpPendingScale > 0.0F) {
                    nextY = Math.max(nextY, 0.56D + 0.24D * this.playerJumpPendingScale);
                    nextX -= Mth.sin(yawRad) * 0.20D;
                    nextZ += Mth.cos(yawRad) * 0.20D;
                    this.playerJumpPendingScale = 0.0F;
                    this.hasImpulse = true;
                    this.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.75F, 1.25F);
                }

                this.setDeltaMovement(nextX, nextY, nextZ);
                this.fallDistance = 0.0F;
            }
        }
        // 2. GLIDE + WING-FLAP FLIGHT (Quetzalcoatlus)
        else if (body != null && body.hasFlag(AbilityFlag.GLIDE_FLIGHT)) {
            if (!this.onGround() && !this.isInWater()) {
                Vec3 motion = this.getDeltaMovement();
                if (motion.y < -0.13D) {
                    final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
                    final double glideBoost = travelVector.z > 0.0D ? 0.045D : 0.015D;
                    motion = new Vec3(motion.x - Mth.sin(yawRad) * glideBoost, -0.13D, motion.z + Mth.cos(yawRad) * glideBoost);
                    this.setDeltaMovement(motion);
                }
                if (this.isControlledByLocalInstance() && this.playerJumpPendingScale > 0.0F) {
                    final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
                    final double lift = 0.44D + 0.36D * this.playerJumpPendingScale;
                    final double forward = 0.28D + 0.22D * this.playerJumpPendingScale;
                    this.setDeltaMovement(motion.x - Mth.sin(yawRad) * forward, lift, motion.z + Mth.cos(yawRad) * forward);
                    this.hasImpulse = true;
                    this.playerJumpPendingScale = 0.0F;
                    this.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.85F, 1.15F);
                }
            }
        }
        // 3. GLIDE TAIL BONUS ON NON-FLYING BODIES
        else if (tail != null && tail.hasFlag(AbilityFlag.GLIDE_TAIL) && !this.onGround() && !this.isInWater()) {
            final Vec3 motion = this.getDeltaMovement();
            if (motion.y < -0.22D) {
                this.setDeltaMovement(motion.x, -0.22D, motion.z);
            }
        }

        // 4. 3D UNDERWATER PITCH STEERING & BREACH LEAP
        if (body != null && body.hasFlag(AbilityFlag.AQUATIC_BREATHER) && this.isInWater()) {
            final Vec3 motion = this.getDeltaMovement();
            double targetY = motion.y;
            if (travelVector.z > 0.0D) {
                final float pitchRad = player.getXRot() * Mth.DEG_TO_RAD;
                final double verticalSpeed = body.hasFlag(AbilityFlag.SWIM_APEX) ? 0.34D : 0.28D;
                targetY = Mth.lerp(0.35D, motion.y, -Mth.sin(pitchRad) * verticalSpeed);
            } else {
                targetY = motion.y * 0.82D;
            }
            if (this.isControlledByLocalInstance() && this.playerJumpPendingScale > 0.0F) {
                targetY = Math.max(targetY, 0.55D + 0.25D * this.playerJumpPendingScale);
                this.playerJumpPendingScale = 0.0F;
                this.hasImpulse = true;
            }
            this.setDeltaMovement(motion.x, targetY, motion.z);
        }

        // 5. FORWARD LUNGE IMPULSE DURING MOUNTED LUNGE HEAD ATTACKS
        if (this.entityData.get(ND_ATTACKING) && head != null && head.hasFlag(AbilityFlag.LUNGE_SNAP)) {
            final float progress = Mth.clamp(this.ndPrimordial$attackAnim / (float) ND_ATTACK_DURATION, 0.0F, 1.0F);
            final double lunge = (this.isInWater() ? 0.65D : 0.38D) * Mth.sin(progress * Mth.PI);
            final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
            final Vec3 motion = this.getDeltaMovement();
            this.setDeltaMovement(-Mth.sin(yawRad) * lunge, motion.y, Mth.cos(yawRad) * lunge);
            this.hasImpulse = true;
        }
    }

    @Inject(method = "travel", at = @At("TAIL"))
    private void ndPrimordial$travel(Vec3 travelVector, CallbackInfo ci) {
        if (!this.isInWater()) {
            return;
        }
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();

        double boost = 1.0D;
        if (body != null) {
            if (body.hasFlag(AbilityFlag.SWIM_APEX)) boost = 1.32D;
            else if (body.hasFlag(AbilityFlag.SWIM_FAST)) boost = 1.24D;
        }
        if (tail != null) {
            if (tail.hasFlag(AbilityFlag.SWIM_BOOST_APEX)) boost += 0.12D;
            else if (tail.hasFlag(AbilityFlag.SWIM_BOOST)) boost += 0.08D;
        }

        if (boost > 1.0D) {
            final Vec3 motion = this.getDeltaMovement();
            final double maxH = (body != null && body.hasFlag(AbilityFlag.SWIM_APEX)) ? 0.68D : 0.58D;
            this.setDeltaMovement(Mth.clamp(motion.x * boost, -maxH, maxH), motion.y, Mth.clamp(motion.z * boost, -maxH, maxH));
        }
    }

    @Inject(method = "getWaterSlowDown", at = @At("HEAD"), cancellable = true)
    private void ndPrimordial$getWaterSlowDown(CallbackInfoReturnable<Float> cir) {
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();
        if (body != null && body.hasFlag(AbilityFlag.SWIM_APEX)) {
            cir.setReturnValue(0.975F);
        } else if (body != null && body.hasFlag(AbilityFlag.SWIM_FAST)) {
            cir.setReturnValue(0.965F);
        } else if (tail != null && (tail.hasFlag(AbilityFlag.SWIM_BOOST_APEX) || tail.hasFlag(AbilityFlag.SWIM_BOOST))) {
            cir.setReturnValue(0.935F);
        }
    }

    @Inject(method = "calculateFallDamage", at = @At("HEAD"), cancellable = true)
    private void ndPrimordial$calculateFallDamage(float fallDistance, float damageMultiplier, CallbackInfoReturnable<Integer> cir) {
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();
        if ((body != null && (body.hasFlag(AbilityFlag.FALL_IMMUNE) || body.hasFlag(AbilityFlag.FREE_FLIGHT) || body.hasFlag(AbilityFlag.GLIDE_FLIGHT)))
            || (tail != null && (tail.hasFlag(AbilityFlag.FALL_IMMUNE_TAIL) || tail.hasFlag(AbilityFlag.GLIDE_TAIL)))) {
            cir.setReturnValue(0);
        }
    }

    @Inject(method = "tryUseMountedHeadAbility", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndPrimordial$tryUseMountedHeadAbility(CallbackInfo ci) {
        final PrimordialPartDef head = this.ndPrimordial$getAddonHead();
        if (head == null) {
            return;
        }
        ci.cancel();
        if (this.tickCount < this.ndPrimordial$nextAttackTick || this.entityData.get(ND_ATTACKING)) {
            return;
        }
        this.entityData.set(ND_ATTACKING, true);
        this.ndPrimordial$attackStartTick = this.tickCount;
        this.ndPrimordial$attackEndTick = this.tickCount + ND_ATTACK_DURATION;
        this.ndPrimordial$nextAttackTick = this.tickCount + head.headCooldownTicks();
        this.ndPrimordial$attackDamageApplied = false;
    }

    @Unique
    private void ndPrimordial$tickAddonAttack() {
        if (!this.entityData.get(ND_ATTACKING)) {
            return;
        }
        final PrimordialPartDef head = this.ndPrimordial$getAddonHead();
        if (!(this.getControllingPassenger() instanceof Player) || head == null || this.tickCount >= this.ndPrimordial$attackEndTick) {
            this.entityData.set(ND_ATTACKING, false);
            this.ndPrimordial$attackDamageApplied = false;
            return;
        }
        if (!this.ndPrimordial$attackDamageApplied && this.tickCount >= this.ndPrimordial$attackStartTick + 5) {
            this.ndPrimordial$attackDamageApplied = true;
            this.ndPrimordial$performAddonHeadAttack(head);
        }
    }

    @Unique
    private void ndPrimordial$performAddonHeadAttack(PrimordialPartDef head) {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
        final Vec3 forward = new Vec3(-Mth.sin(yawRad), 0.0D, Mth.cos(yawRad));
        final float scale = this.ndPrimordial$getAttachmentScale();
        final double reach = head.headReach() * scale;
        final double width = head.headHitboxWidth() * scale;
        final AABB hitbox = this.getBoundingBox().expandTowards(forward.scale(reach)).inflate(width, 0.9D * scale, width);

        final boolean wideArc = head.hasFlag(AbilityFlag.BOOMERANG_SWEEP) || head.hasFlag(AbilityFlag.CANOPY_SLAM) || head.hasFlag(AbilityFlag.SCYTHE_FLURRY);
        for (final LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, hitbox, entity ->
            !this.isChimeraAlly(entity) && !this.hasPassenger(entity)
                && (wideArc || forward.dot(entity.position().subtract(this.position()).multiply(1.0D, 0.0D, 1.0D)) > 0.0D)
        )) {
            ((ChimeraEntity) (Object) this).doHurtTarget(target);
        }

        if (head.hasFlag(AbilityFlag.DEFENSIVE_BASH)) {
            this.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 0));
        }
        if (head.hasFlag(AbilityFlag.SPEED_PECK)) {
            this.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 50, 0));
        }

        if (head.hasFlag(AbilityFlag.HEAVY_KNOCKBACK) || head.hasFlag(AbilityFlag.AIR_LAUNCH) || head.hasFlag(AbilityFlag.CANOPY_SLAM)) {
            this.playSound(SoundEvents.RAVAGER_ATTACK, 1.15F, 0.72F);
        } else if (head.hasFlag(AbilityFlag.LONG_REACH) || head.hasFlag(AbilityFlag.AERIAL_REND) || head.hasFlag(AbilityFlag.SPEED_PECK)) {
            this.playSound(SoundEvents.TRIDENT_THROW, 1.0F, 1.25F);
        } else {
            this.playSound(SoundEvents.PHANTOM_BITE, 1.1F, 0.75F);
        }
    }

    @Inject(method = "doHurtTarget", at = @At("RETURN"))
    private void ndPrimordial$doHurtTarget(Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() || !(target instanceof LivingEntity living)) {
            return;
        }
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        final PrimordialPartDef head = this.ndPrimordial$getAddonHead();
        final PrimordialPartDef tail = this.ndPrimordial$getAddonTail();

        if (head != null) {
            if (head.hasFlag(AbilityFlag.BLEED_BITE)) {
                living.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), this);
                this.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 0), this);
            }
            if (head.hasFlag(AbilityFlag.SLOW_CLAMP)) {
                living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 70, 1), this);
            }
            if (head.hasFlag(AbilityFlag.HEAVY_KNOCKBACK)) {
                // Woolly Rhinoceros signature heavy launch knockback on every hit!
                living.knockback(2.6D, this.getX() - living.getX(), this.getZ() - living.getZ());
                living.setDeltaMovement(living.getDeltaMovement().add(0.0D, 0.35D, 0.0D));
            }
            if (head.hasFlag(AbilityFlag.AIR_LAUNCH)) {
                living.knockback(1.8D, this.getX() - living.getX(), this.getZ() - living.getZ());
                living.setDeltaMovement(living.getDeltaMovement().add(0.0D, 0.55D, 0.0D));
            }
            if (head.hasFlag(AbilityFlag.BOOMERANG_SWEEP) || head.hasFlag(AbilityFlag.CANOPY_SLAM) || head.hasFlag(AbilityFlag.LONG_REACH)) {
                living.knockback(1.3D, this.getX() - living.getX(), this.getZ() - living.getZ());
            }
            if (head.hasFlag(AbilityFlag.AERIAL_REND) && !this.onGround()) {
                living.hurt(this.damageSources().mobAttack(this), 4.0F);
            }
        }

        if (body != null && body.hasFlag(AbilityFlag.CLAW_CLEAVE) && this.level() instanceof ServerLevel serverLevel) {
            final AABB cleaveArea = living.getBoundingBox().inflate(2.8D, 1.2D, 2.8D);
            final float cleaveDmg = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.45F;
            for (LivingEntity nearby : serverLevel.getEntitiesOfClass(LivingEntity.class, cleaveArea, e ->
                e != this && e != living && !this.isChimeraAlly(e))) {
                nearby.hurt(serverLevel.damageSources().mobAttack(this), cleaveDmg);
            }
        }

        if (tail != null) {
            if (tail.hasFlag(AbilityFlag.BLEED_TAIL)) {
                living.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), this);
            }
            if (tail.hasFlag(AbilityFlag.TAIL_KNOCKBACK)) {
                living.knockback(1.1D, this.getX() - living.getX(), this.getZ() - living.getZ());
            }
            if (tail.hasFlag(AbilityFlag.WATER_SPLASH_SWEEP) && this.isInWater() && this.level() instanceof ServerLevel serverLevel) {
                final AABB splashArea = living.getBoundingBox().inflate(3.5D, 1.5D, 3.5D);
                final float sweepDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.4F;
                for (LivingEntity nearby : serverLevel.getEntitiesOfClass(LivingEntity.class, splashArea, e ->
                    e != this && e != living && !this.isChimeraAlly(e))) {
                    nearby.hurt(serverLevel.damageSources().mobAttack(this), sweepDamage);
                }
            }
        }
    }

    @Override @Nullable public PrimordialPartDef ndPrimordial$getAddonBody() { return PrimordialRegistry.getPart(this.entityData.get(ND_BODY)); }
    @Override public void ndPrimordial$setAddonBody(@Nullable PrimordialPartDef part) {
        this.entityData.set(ND_BODY, part == null ? "" : part.id());
        this.applyBodyAttributes();
        this.refreshDimensions();
    }

    @Override @Nullable public PrimordialPartDef ndPrimordial$getAddonHead() { return PrimordialRegistry.getPart(this.entityData.get(ND_HEAD)); }
    @Override public void ndPrimordial$setAddonHead(@Nullable PrimordialPartDef part) {
        this.entityData.set(ND_HEAD, part == null ? "" : part.id());
        this.applyCombatAttributes();
    }

    @Override @Nullable public PrimordialPartDef ndPrimordial$getAddonTail() { return PrimordialRegistry.getPart(this.entityData.get(ND_TAIL)); }
    @Override public void ndPrimordial$setAddonTail(@Nullable PrimordialPartDef part) {
        this.entityData.set(ND_TAIL, part == null ? "" : part.id());
        this.applyCombatAttributes();
    }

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
    public boolean ndPrimordial$hasAnyCustomVisual() {
        return !this.entityData.get(ND_BODY).isEmpty()
            || !this.entityData.get(ND_HEAD).isEmpty()
            || !this.entityData.get(ND_TAIL).isEmpty()
            || !this.entityData.get(ND_COSM_HEAD).isEmpty()
            || !this.entityData.get(ND_COSM_BODY).isEmpty()
            || !this.entityData.get(ND_COSM_TAIL).isEmpty();
    }

    @Override
    public float ndPrimordial$getAttachmentScale() {
        final PrimordialPartDef body = this.ndPrimordial$getAddonBody();
        return body == null ? 1.0F : body.attachmentScale();
    }

    @Override public float ndPrimordial$getAddonAttackProgress(float partialTick) {
        return Mth.lerp(partialTick, this.ndPrimordial$attackAnimO, this.ndPrimordial$attackAnim) / (float) ND_ATTACK_DURATION;
    }
    @Override public float ndPrimordial$getFlightAnimation(float partialTick) {
        return Mth.lerp(partialTick, this.ndPrimordial$flightAnimO, this.ndPrimordial$flightAnim);
    }
    @Override public float ndPrimordial$getSwimAnimation(float partialTick) {
        return Mth.lerp(partialTick, this.ndPrimordial$swimAnimO, this.ndPrimordial$swimAnim);
    }
}
