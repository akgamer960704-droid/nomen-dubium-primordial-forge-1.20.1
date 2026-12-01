package com.primordial.nomendubium.mixin;

import com.primordial.nomendubium.NomenDubiumPrimordial;
import com.primordial.nomendubium.batch.BatchLoader;
import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.PrimordialRenderHelpers.SkeletonEntry;
import com.primordial.nomendubium.common.CosmeticSlot;
import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.primordial.nomendubium.common.PrimordialSkeletonPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.projectile.renderer.SkeletonPartRenderer;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SkeletonPartRenderer.class)
public abstract class SkeletonPartRendererMixin extends EntityRenderer<SkeletonPartEntity> {

    @Shadow(remap = false)
    private static void applyRevivalAnimation(SkeletonPartEntity entity, float partialTicks, PoseStack poses) {
        throw new AssertionError();
    }

    @Unique private final Map<String, SkeletonEntry> ndPrimordial$skeletonParts = new HashMap<>();
    @Unique private final Map<String, SkeletonEntry> ndPrimordial$skeletonCosmetics = new HashMap<>();

    protected SkeletonPartRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    private void ndPrimordial$initSkeletonModels(EntityRendererProvider.Context context, CallbackInfo ci) {
        BatchLoader.initClient();

        for (Map.Entry<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>>> entry : PrimordialClientRegistry.getSkeletonFactories().entrySet()) {
            final PrimordialPartDef def = PrimordialRegistry.getPart(entry.getKey());
            if (def != null) {
                this.ndPrimordial$skeletonParts.put(
                    entry.getKey(),
                    new SkeletonEntry(entry.getValue().apply(context), NomenDubiumPrimordial.id("textures/entity/skeleton/" + def.skeletonTexture() + ".png"))
                );
            }
        }
        for (Map.Entry<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<SkeletonPartEntity>>> entry : PrimordialClientRegistry.getSkeletonCosmeticFactories().entrySet()) {
            final PrimordialCosmeticDef def = PrimordialRegistry.getCosmetic(entry.getKey());
            if (def != null) {
                this.ndPrimordial$skeletonCosmetics.put(
                    entry.getKey(),
                    new SkeletonEntry(entry.getValue().apply(context), NomenDubiumPrimordial.id("textures/entity/skeleton/" + def.skeletonTexture() + ".png"))
                );
            }
        }
    }

    // Scale vanilla Nomen Dubium skeleton parts automatically when attached to a large Primordial body (e.g. Brachiosaurus)
    @Inject(method = "applyRevivalAnimation", at = @At("TAIL"), remap = false)
    private static void ndPrimordial$scaleVanillaAttachedSkeleton(SkeletonPartEntity entity, float partialTicks, PoseStack poses, CallbackInfo ci) {
        final PrimordialSkeletonPart pPart = (PrimordialSkeletonPart) entity;
        if (pPart.ndPrimordial$hasAddonPart() || entity.getPartType().isBody()) {
            return;
        }
        final float scale = ndPrimordial$resolveParentScale(entity);
        if (scale != 1.0F) {
            poses.scale(scale, scale, scale);
        }
    }

    @Inject(
        method = "render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndPrimordial$renderSkeleton(Entity rawEntity, float entityYaw, float partialTicks, PoseStack poses, MultiBufferSource buffers, int packedLight, CallbackInfo ci) {
        if (!(rawEntity instanceof SkeletonPartEntity entity)) {
            return;
        }
        final PrimordialSkeletonPart pPart = (PrimordialSkeletonPart) entity;
        final PrimordialPartDef addonPart = pPart.ndPrimordial$getAddonPart();
        if (addonPart == null) {
            return;
        }

        final SkeletonEntry entry = this.ndPrimordial$skeletonParts.get(addonPart.id());
        if (entry == null) {
            return;
        }

        poses.pushPose();
        applyRevivalAnimation(entity, partialTicks, poses);

        final float scale = addonPart.isBody() ? 1.0F : ndPrimordial$resolveParentScale(entity);
        if (scale != 1.0F) {
            poses.scale(scale, scale, scale);
        }

        poses.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.lerp(partialTicks, entity.yRotO, entity.getYRot())));
        poses.scale(-1.0F, -1.0F, 1.0F);
        if (addonPart.isBody()) {
            poses.translate(0.0F, -1.501F, 0.0F);
        }

        entry.model().resetPose();
        entry.model().setupAnim(entity, 0.0F, 0.0F, entity.tickCount + partialTicks, 0.0F, 0.0F);

        final VertexConsumer consumer = buffers.getBuffer(entry.model().renderType(entry.texture()));
        entry.model().renderToBuffer(poses, consumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poses.popPose();

        // Also render any attached cosmetic fossils on this body skeleton
        if (addonPart.isBody() && pPart.ndPrimordial$hasAnyCosmetic()) {
            this.ndPrimordial$renderBodyCosmetics(entity, partialTicks, poses, buffers, packedLight);
        }

        super.render(entity, entityYaw, partialTicks, poses, buffers, packedLight);
        ci.cancel();
    }

    // Render attached cosmetic fossils on vanilla Nomen Dubium body skeletons as well
    @Inject(
        method = "render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At("TAIL")
    )
    private void ndPrimordial$renderVanillaBodyCosmetics(Entity rawEntity, float entityYaw, float partialTicks, PoseStack poses, MultiBufferSource buffers, int packedLight, CallbackInfo ci) {
        if (!(rawEntity instanceof SkeletonPartEntity entity)) {
            return;
        }
        final PrimordialSkeletonPart pPart = (PrimordialSkeletonPart) entity;
        if (!pPart.ndPrimordial$hasAddonPart() && entity.getPartType().isBody() && pPart.ndPrimordial$hasAnyCosmetic()) {
            this.ndPrimordial$renderBodyCosmetics(entity, partialTicks, poses, buffers, packedLight);
        }
    }

    @Unique
    private void ndPrimordial$renderBodyCosmetics(SkeletonPartEntity body, float partialTicks, PoseStack poses, MultiBufferSource buffers, int packedLight) {
        final PrimordialSkeletonPart pBody = (PrimordialSkeletonPart) body;
        final PrimordialPartDef bodyDef = pBody.ndPrimordial$getAddonPart();
        final float attachScale = bodyDef == null ? 1.0F : bodyDef.attachmentScale();
        final float yaw = Mth.lerp(partialTicks, body.yRotO, body.getYRot());

        for (CosmeticSlot slot : CosmeticSlot.values()) {
            final PrimordialCosmeticDef cosmetic = pBody.ndPrimordial$getCosmetic(slot);
            if (cosmetic == null) continue;
            final SkeletonEntry entry = this.ndPrimordial$skeletonCosmetics.get(cosmetic.id());
            if (entry == null) continue;

            final ChimeraPartCategory anchorCategory = switch (slot) {
                case HEAD -> ChimeraPartCategory.HEAD;
                case BODY -> ChimeraPartCategory.BACK;
                case TAIL -> ChimeraPartCategory.TAIL;
            };
            final Vec3 offset = bodyDef != null
                ? bodyDef.attachmentOffset(anchorCategory, yaw)
                : body.getPartType().attachmentOffset(anchorCategory, yaw);

            poses.pushPose();
            applyRevivalAnimation(body, partialTicks, poses);
            poses.translate(offset.x, offset.y, offset.z);
            if (attachScale != 1.0F) {
                poses.scale(attachScale, attachScale, attachScale);
            }
            poses.mulPose(Axis.YP.rotationDegrees(180.0F - yaw));
            poses.scale(-1.0F, -1.0F, 1.0F);

            entry.model().resetPose();
            entry.model().setupAnim(body, 0.0F, 0.0F, body.tickCount + partialTicks, 0.0F, 0.0F);
            final VertexConsumer consumer = buffers.getBuffer(entry.model().renderType(entry.texture()));
            entry.model().renderToBuffer(poses, consumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            poses.popPose();
        }
    }

    @Inject(
        method = "getTextureLocation(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/resources/ResourceLocation;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndPrimordial$getTextureLocation(Entity rawEntity, CallbackInfoReturnable<ResourceLocation> cir) {
        if (!(rawEntity instanceof SkeletonPartEntity entity)) {
            return;
        }
        final PrimordialPartDef addonPart = ((PrimordialSkeletonPart) entity).ndPrimordial$getAddonPart();
        if (addonPart != null) {
            final SkeletonEntry entry = this.ndPrimordial$skeletonParts.get(addonPart.id());
            if (entry != null) {
                cir.setReturnValue(entry.texture());
            }
        }
    }

    @Unique
    private static float ndPrimordial$resolveParentScale(SkeletonPartEntity part) {
        final SkeletonPartEntity parent = ((PrimordialSkeletonPart) part).ndPrimordial$getParentBody();
        if (parent == null) {
            return 1.0F;
        }
        final PrimordialPartDef parentDef = ((PrimordialSkeletonPart) parent).ndPrimordial$getAddonPart();
        return parentDef == null ? 1.0F : parentDef.attachmentScale();
    }
}
