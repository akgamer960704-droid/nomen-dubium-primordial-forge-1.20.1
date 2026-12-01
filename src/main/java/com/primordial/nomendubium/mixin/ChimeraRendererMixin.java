package com.primordial.nomendubium.mixin;

import com.primordial.nomendubium.batch.BatchLoader;
import com.primordial.nomendubium.client.PrimordialClientRegistry;
import com.primordial.nomendubium.client.PrimordialRenderHelpers;
import com.primordial.nomendubium.client.PrimordialRenderHelpers.RenderedBody;
import com.primordial.nomendubium.client.PrimordialRenderHelpers.RenderedPart;
import com.primordial.nomendubium.common.CosmeticSlot;
import com.primordial.nomendubium.common.PrimordialChimera;
import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.client.entity.render.chimera.ChimeraRenderer;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraBackVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraBodyVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraHeadVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraTailVariant;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChimeraRenderer.class)
public abstract class ChimeraRendererMixin extends EntityRenderer<ChimeraEntity> {

    @Shadow(remap = false) @Final private Map<ChimeraBodyVariant, ?> bodies;
    @Shadow(remap = false) @Final private Map<ChimeraHeadVariant, ?> heads;
    @Shadow(remap = false) @Final private Map<ChimeraTailVariant, ?> tails;
    @Shadow(remap = false) @Final private Map<ChimeraBackVariant, ?> backs;

    @Shadow(remap = false)
    private void renderRider(ChimeraEntity chimera, ChimeraBodyModel body, float partialTicks, PoseStack poseStack, MultiBufferSource buffers, int packedLight) {
        throw new AssertionError();
    }

    @Unique private final Map<String, RenderedBody> ndPrimordial$addonBodies = new HashMap<>();
    @Unique private final Map<String, RenderedPart> ndPrimordial$addonHeads = new HashMap<>();
    @Unique private final Map<String, RenderedPart> ndPrimordial$addonTails = new HashMap<>();
    @Unique private final Map<String, RenderedPart> ndPrimordial$cosmetics = new HashMap<>();

    @Unique private final Map<ChimeraBodyVariant, RenderedBody> ndPrimordial$baseBodies = new EnumMap<>(ChimeraBodyVariant.class);
    @Unique private final Map<ChimeraHeadVariant, RenderedPart> ndPrimordial$baseHeads = new EnumMap<>(ChimeraHeadVariant.class);
    @Unique private final Map<ChimeraTailVariant, RenderedPart> ndPrimordial$baseTails = new EnumMap<>(ChimeraTailVariant.class);
    @Unique private final Map<ChimeraBackVariant, RenderedPart> ndPrimordial$baseBacks = new EnumMap<>(ChimeraBackVariant.class);

    protected ChimeraRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    private void ndPrimordial$initModels(EntityRendererProvider.Context context, CallbackInfo ci) {
        BatchLoader.initClient();

        for (Map.Entry<String, Function<EntityRendererProvider.Context, ChimeraBodyModel>> entry : PrimordialClientRegistry.getBodyFactories().entrySet()) {
            final PrimordialPartDef def = PrimordialRegistry.getPart(entry.getKey());
            if (def != null) {
                this.ndPrimordial$addonBodies.put(entry.getKey(), PrimordialRenderHelpers.createAddonBody(entry.getValue().apply(context), def.livingTexture()));
            }
        }
        for (Map.Entry<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> entry : PrimordialClientRegistry.getHeadFactories().entrySet()) {
            final PrimordialPartDef def = PrimordialRegistry.getPart(entry.getKey());
            if (def != null) {
                this.ndPrimordial$addonHeads.put(entry.getKey(), PrimordialRenderHelpers.createAddonPart(entry.getValue().apply(context), def.livingTexture()));
            }
        }
        for (Map.Entry<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> entry : PrimordialClientRegistry.getTailFactories().entrySet()) {
            final PrimordialPartDef def = PrimordialRegistry.getPart(entry.getKey());
            if (def != null) {
                this.ndPrimordial$addonTails.put(entry.getKey(), PrimordialRenderHelpers.createAddonPart(entry.getValue().apply(context), def.livingTexture()));
            }
        }
        for (Map.Entry<String, Function<EntityRendererProvider.Context, NomenDubiumEntityModel<ChimeraEntity>>> entry : PrimordialClientRegistry.getLivingCosmeticFactories().entrySet()) {
            final PrimordialCosmeticDef def = PrimordialRegistry.getCosmetic(entry.getKey());
            if (def != null) {
                this.ndPrimordial$cosmetics.put(entry.getKey(), PrimordialRenderHelpers.createAddonPart(entry.getValue().apply(context), def.livingTexture()));
            }
        }

        PrimordialRenderHelpers.extractBaseBodies(this.bodies, this.ndPrimordial$baseBodies);
        PrimordialRenderHelpers.extractBaseParts(this.heads, this.ndPrimordial$baseHeads);
        PrimordialRenderHelpers.extractBaseParts(this.tails, this.ndPrimordial$baseTails);
        PrimordialRenderHelpers.extractBaseParts(this.backs, this.ndPrimordial$baseBacks);
    }

    @Inject(
        method = "render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndPrimordial$render(Entity rawEntity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffers, int packedLight, CallbackInfo ci) {
        if (!(rawEntity instanceof ChimeraEntity entity)) {
            return;
        }
        final PrimordialChimera addon = (PrimordialChimera) entity;
        if (!addon.ndPrimordial$hasAnyCustomVisual()) {
            return;
        }

        final PrimordialPartDef addonBodyDef = addon.ndPrimordial$getAddonBody();
        final RenderedBody body = addonBodyDef != null
            ? this.ndPrimordial$addonBodies.get(addonBodyDef.id())
            : this.ndPrimordial$baseBodies.get(entity.getBodyVariant());
        if (body == null) {
            return;
        }

        final PrimordialPartDef addonHeadDef = addon.ndPrimordial$getAddonHead();
        final RenderedPart head = addonHeadDef != null
            ? this.ndPrimordial$addonHeads.get(addonHeadDef.id())
            : this.ndPrimordial$baseHeads.get(entity.getHeadVariant());

        final PrimordialPartDef addonTailDef = addon.ndPrimordial$getAddonTail();
        final RenderedPart tail = addonTailDef != null
            ? this.ndPrimordial$addonTails.get(addonTailDef.id())
            : this.ndPrimordial$baseTails.get(entity.getTailVariant());

        final RenderedPart back = this.ndPrimordial$baseBacks.get(entity.getBackVariant());

        final PrimordialCosmeticDef headCosmDef = addon.ndPrimordial$getCosmetic(CosmeticSlot.HEAD);
        final PrimordialCosmeticDef bodyCosmDef = addon.ndPrimordial$getCosmetic(CosmeticSlot.BODY);
        final PrimordialCosmeticDef tailCosmDef = addon.ndPrimordial$getCosmetic(CosmeticSlot.TAIL);
        final RenderedPart headCosm = headCosmDef != null ? this.ndPrimordial$cosmetics.get(headCosmDef.id()) : null;
        final RenderedPart bodyCosm = bodyCosmDef != null ? this.ndPrimordial$cosmetics.get(bodyCosmDef.id()) : null;
        final RenderedPart tailCosm = tailCosmDef != null ? this.ndPrimordial$cosmetics.get(tailCosmDef.id()) : null;

        final float attachScale = addon.ndPrimordial$getAttachmentScale();
        final float age = entity.tickCount + partialTicks;
        final float limbSwing = entity.walkAnimation.position(partialTicks);
        final float limbAmount = entity.walkAnimation.speed(partialTicks);
        final float bodyYaw = Mth.rotLerp(partialTicks, entity.yBodyRotO, entity.yBodyRot);
        final float headYaw = Mth.wrapDegrees(Mth.rotLerp(partialTicks, entity.yHeadRotO, entity.yHeadRot) - bodyYaw);
        final float headPitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());

        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - bodyYaw));
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        PrimordialRenderHelpers.renderChimeraPart(body.part(), entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);

        if (head != null || headCosm != null) {
            poseStack.pushPose();
            body.model().moveToHead(poseStack);
            if (attachScale != 1.0F) {
                poseStack.scale(attachScale, attachScale, attachScale);
            }
            if (head != null) {
                PrimordialRenderHelpers.renderChimeraPart(head, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            }
            if (headCosm != null) {
                PrimordialRenderHelpers.renderChimeraPart(headCosm, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            }
            poseStack.popPose();
        }

        if (tail != null || tailCosm != null) {
            poseStack.pushPose();
            body.model().moveToTail(poseStack);
            if (attachScale != 1.0F) {
                poseStack.scale(attachScale, attachScale, attachScale);
            }
            if (tail != null) {
                PrimordialRenderHelpers.renderChimeraPart(tail, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            }
            if (tailCosm != null) {
                PrimordialRenderHelpers.renderChimeraPart(tailCosm, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            }
            poseStack.popPose();
        }

        if (back != null || bodyCosm != null) {
            poseStack.pushPose();
            body.model().moveToBack(poseStack);
            if (attachScale != 1.0F) {
                poseStack.scale(attachScale, attachScale, attachScale);
            }
            if (back != null) {
                PrimordialRenderHelpers.renderChimeraPart(back, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            }
            if (bodyCosm != null) {
                PrimordialRenderHelpers.renderChimeraPart(bodyCosm, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            }
            poseStack.popPose();
        }

        this.renderRider(entity, body.model(), partialTicks, poseStack, buffers, packedLight);
        poseStack.popPose();

        super.render(entity, entityYaw, partialTicks, poseStack, buffers, packedLight);
        ci.cancel();
    }

    @Inject(
        method = "getTextureLocation(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/resources/ResourceLocation;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndPrimordial$getTextureLocation(Entity rawEntity, CallbackInfoReturnable<ResourceLocation> cir) {
        if (!(rawEntity instanceof ChimeraEntity entity)) {
            return;
        }
        final PrimordialPartDef addonBodyDef = ((PrimordialChimera) entity).ndPrimordial$getAddonBody();
        if (addonBodyDef != null) {
            final RenderedBody body = this.ndPrimordial$addonBodies.get(addonBodyDef.id());
            if (body != null) {
                cir.setReturnValue(body.part().baseTexture());
            }
        }
    }
}
