package com.primordial.nomendubium.common;

import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class PrimordialPartDef {

    private final String id;
    private final ChimeraPartCategory category;
    private final SkeletonPartType fallbackSkeletonType;
    private final String livingTexture;
    private final String skeletonTexture;
    private final Supplier<Item> itemSupplier;
    @Nullable private final Connections connections;
    private final Bounds bounds;
    private final float attachmentScale;

    // Optional gameplay attributes (used depending on category)
    private final double bodySpeed;
    private final double bodyArmor;
    private final double bodyKbResist;
    private final double bodyJump;
    private final float bodyStepHeight;
    private final double bodyMeleeBonus;

    private final double headDamage;
    private final double headKnockback;
    private final double headReach;
    private final double headHitboxWidth;
    private final int headCooldownTicks;

    private final double tailDamageBonus;
    private final double tailKnockbackBonus;

    private final Set<AbilityFlag> flags;

    private PrimordialPartDef(Builder b) {
        this.id = b.id;
        this.category = b.category;
        this.fallbackSkeletonType = b.fallbackSkeletonType;
        this.livingTexture = b.livingTexture;
        this.skeletonTexture = b.skeletonTexture;
        this.itemSupplier = b.itemSupplier;
        this.connections = b.connections;
        this.bounds = b.bounds;
        this.attachmentScale = b.attachmentScale;
        this.bodySpeed = b.bodySpeed;
        this.bodyArmor = b.bodyArmor;
        this.bodyKbResist = b.bodyKbResist;
        this.bodyJump = b.bodyJump;
        this.bodyStepHeight = b.bodyStepHeight;
        this.bodyMeleeBonus = b.bodyMeleeBonus;
        this.headDamage = b.headDamage;
        this.headKnockback = b.headKnockback;
        this.headReach = b.headReach;
        this.headHitboxWidth = b.headHitboxWidth;
        this.headCooldownTicks = b.headCooldownTicks;
        this.tailDamageBonus = b.tailDamageBonus;
        this.tailKnockbackBonus = b.tailKnockbackBonus;
        this.flags = Collections.unmodifiableSet(b.flags);
    }

    public String id() { return this.id; }
    public ChimeraPartCategory category() { return this.category; }
    public boolean isBody() { return this.category == ChimeraPartCategory.BODY; }
    public SkeletonPartType fallbackSkeletonType() { return this.fallbackSkeletonType; }
    public String livingTexture() { return this.livingTexture; }
    public String skeletonTexture() { return this.skeletonTexture; }
    public Item item() { return this.itemSupplier.get(); }
    public float attachmentScale() { return this.attachmentScale; }

    public double bodySpeed() { return this.bodySpeed; }
    public double bodyArmor() { return this.bodyArmor; }
    public double bodyKbResist() { return this.bodyKbResist; }
    public double bodyJump() { return this.bodyJump; }
    public float bodyStepHeight() { return this.bodyStepHeight; }
    public double bodyMeleeBonus() { return this.bodyMeleeBonus; }

    public double headDamage() { return this.headDamage; }
    public double headKnockback() { return this.headKnockback; }
    public double headReach() { return this.headReach; }
    public double headHitboxWidth() { return this.headHitboxWidth; }
    public int headCooldownTicks() { return this.headCooldownTicks; }

    public double tailDamageBonus() { return this.tailDamageBonus; }
    public double tailKnockbackBonus() { return this.tailKnockbackBonus; }

    public boolean hasFlag(AbilityFlag flag) {
        return this.flags.contains(flag);
    }

    public Vec3 attachmentOffset(ChimeraPartCategory attachment, float yaw) {
        if (this.connections == null) {
            return Vec3.ZERO;
        }
        final Connection connection = this.connections.get(attachment);
        if (connection == null) {
            return Vec3.ZERO;
        }
        final double angle = Math.toRadians(yaw);
        final double distance = -connection.z / 16.0D;
        return new Vec3(-Math.sin(angle) * distance, -connection.y / 16.0D, Math.cos(angle) * distance);
    }

    public AABB interactionBox(Vec3 position, float yaw) {
        return this.bounds.at(position, yaw, this.isBody());
    }

    public EntityDimensions entityDimensions() {
        return this.bounds.dimensions(this.isBody());
    }

    public static Builder builder(
        String id,
        ChimeraPartCategory category,
        SkeletonPartType fallbackSkeletonType,
        String livingTexture,
        String skeletonTexture,
        Supplier<Item> itemSupplier
    ) {
        return new Builder(id, category, fallbackSkeletonType, livingTexture, skeletonTexture, itemSupplier);
    }

    public static final class Builder {
        private final String id;
        private final ChimeraPartCategory category;
        private final SkeletonPartType fallbackSkeletonType;
        private final String livingTexture;
        private final String skeletonTexture;
        private final Supplier<Item> itemSupplier;
        @Nullable private Connections connections;
        private Bounds bounds = new Bounds(-0.75D, 0.001D, -0.75D, 0.75D, 1.5D, 0.75D);
        private float attachmentScale = 1.0F;

        private double bodySpeed = 0.24D;
        private double bodyArmor = 6.0D;
        private double bodyKbResist = 0.5D;
        private double bodyJump = 0.50D;
        private float bodyStepHeight = 1.0F;
        private double bodyMeleeBonus = 0.0D;

        private double headDamage = 10.0D;
        private double headKnockback = 0.4D;
        private double headReach = 3.2D;
        private double headHitboxWidth = 0.9D;
        private int headCooldownTicks = 15;

        private double tailDamageBonus = 1.0D;
        private double tailKnockbackBonus = 0.0D;

        private final EnumSet<AbilityFlag> flags = EnumSet.noneOf(AbilityFlag.class);

        private Builder(
            String id,
            ChimeraPartCategory category,
            SkeletonPartType fallbackSkeletonType,
            String livingTexture,
            String skeletonTexture,
            Supplier<Item> itemSupplier
        ) {
            this.id = id;
            this.category = category;
            this.fallbackSkeletonType = fallbackSkeletonType;
            this.livingTexture = livingTexture;
            this.skeletonTexture = skeletonTexture;
            this.itemSupplier = itemSupplier;
        }

        public Builder connections(float headY, float headZ, float tailY, float tailZ, float backY, float backZ) {
            this.connections = new Connections(new Connection(headY, headZ), new Connection(tailY, tailZ), new Connection(backY, backZ));
            return this;
        }

        public Builder bounds(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
            this.bounds = new Bounds(minX, minY, minZ, maxX, maxY, maxZ);
            return this;
        }

        public Builder attachmentScale(float scale) {
            this.attachmentScale = scale;
            return this;
        }

        public Builder bodyStats(double speed, double armor, double kbResist, double jump, float stepHeight) {
            this.bodySpeed = speed;
            this.bodyArmor = armor;
            this.bodyKbResist = kbResist;
            this.bodyJump = jump;
            this.bodyStepHeight = stepHeight;
            return this;
        }

        public Builder bodyMeleeBonus(double bonus) {
            this.bodyMeleeBonus = bonus;
            return this;
        }

        public Builder headStats(double damage, double knockback, double reach, double hitboxWidth, int cooldownTicks) {
            this.headDamage = damage;
            this.headKnockback = knockback;
            this.headReach = reach;
            this.headHitboxWidth = hitboxWidth;
            this.headCooldownTicks = cooldownTicks;
            return this;
        }

        public Builder tailStats(double damageBonus, double knockbackBonus) {
            this.tailDamageBonus = damageBonus;
            this.tailKnockbackBonus = knockbackBonus;
            return this;
        }

        public Builder flags(AbilityFlag... abilityFlags) {
            for (AbilityFlag f : abilityFlags) {
                this.flags.add(f);
            }
            return this;
        }

        public PrimordialPartDef build() {
            return new PrimordialPartDef(this);
        }
    }

    private record Connections(Connection head, Connection tail, Connection back) {
        private Connection get(ChimeraPartCategory category) {
            return switch (category) {
                case HEAD -> head;
                case TAIL -> tail;
                case BACK -> back;
                case BODY -> null;
            };
        }
    }

    private record Connection(float y, float z) {}

    private record Bounds(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        private static final double PADDING = 1.0D / 16.0D;

        private AABB at(Vec3 position, float yaw, boolean body) {
            double paddedMinX = minX - PADDING;
            double paddedMaxX = maxX + PADDING;
            if (paddedMaxX - paddedMinX < 0.25D) {
                final double centerX = (paddedMinX + paddedMaxX) * 0.5D;
                paddedMinX = centerX - 0.125D;
                paddedMaxX = centerX + 0.125D;
            }
            final double paddedMinZ = minZ - PADDING;
            final double paddedMaxZ = maxZ + PADDING;

            final double radians = Math.toRadians(yaw);
            final double sin = Math.sin(radians);
            final double cos = Math.cos(radians);
            double rotatedMinX = Double.POSITIVE_INFINITY;
            double rotatedMinZ = Double.POSITIVE_INFINITY;
            double rotatedMaxX = Double.NEGATIVE_INFINITY;
            double rotatedMaxZ = Double.NEGATIVE_INFINITY;

            for (final double x : new double[] { paddedMinX, paddedMaxX }) {
                for (final double z : new double[] { paddedMinZ, paddedMaxZ }) {
                    final double rx = x * cos - z * sin;
                    final double rz = x * sin + z * cos;
                    rotatedMinX = Math.min(rotatedMinX, rx);
                    rotatedMinZ = Math.min(rotatedMinZ, rz);
                    rotatedMaxX = Math.max(rotatedMaxX, rx);
                    rotatedMaxZ = Math.max(rotatedMaxZ, rz);
                }
            }

            final double paddedMinY = body ? Math.max(0.0D, minY - PADDING) : minY - PADDING;
            return new AABB(
                position.x + rotatedMinX, position.y + paddedMinY, position.z + rotatedMinZ,
                position.x + rotatedMaxX, position.y + maxY + PADDING, position.z + rotatedMaxZ
            );
        }

        private EntityDimensions dimensions(boolean body) {
            final double width = Math.max(maxX - minX, maxZ - minZ) + PADDING * 2.0D;
            final double bottom = body ? Math.max(0.0D, minY - PADDING) : minY - PADDING;
            final double height = maxY + PADDING - bottom;
            return EntityDimensions.fixed((float) width, (float) height);
        }
    }
}
