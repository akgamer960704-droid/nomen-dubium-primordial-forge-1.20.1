package com.primordial.nomendubium.common.event;

import com.primordial.nomendubium.NomenDubiumPrimordial;
import com.primordial.nomendubium.common.AbilityFlag;
import com.primordial.nomendubium.common.CosmeticSlot;
import com.primordial.nomendubium.common.PrimordialChimera;
import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialPartDef;
import com.primordial.nomendubium.common.item.PrimordialCosmeticItem;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = NomenDubiumPrimordial.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class PrimordialServerEvents {

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof ChimeraEntity chimera)) {
            return;
        }
        if (chimera.level().isClientSide()) {
            return;
        }

        // Stegosaurus Body: Spiked Plate Reflect (thorns chip damage to melee attackers)
        final PrimordialPartDef body = ((PrimordialChimera) chimera).ndPrimordial$getAddonBody();
        if (body != null && body.hasFlag(AbilityFlag.THORNS_REFLECT)) {
            final Entity attacker = event.getSource().getDirectEntity();
            if (attacker instanceof LivingEntity livingAttacker && livingAttacker != chimera && !chimera.isChimeraAlly(livingAttacker)) {
                livingAttacker.hurt(chimera.damageSources().thorns(chimera), 3.0F);
            }
        }
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof ChimeraEntity chimera)) {
            return;
        }
        final Player player = event.getEntity();
        final ItemStack held = event.getItemStack();

        // Allow attaching or swapping Cosmetic Fossils directly on tamed living Chimeras!
        if (held.getItem() instanceof PrimordialCosmeticItem cosmeticItem) {
            if (!chimera.isTame() || !chimera.isOwnedBy(player)) {
                return;
            }
            final PrimordialCosmeticDef newCosmetic = cosmeticItem.getCosmeticDef();
            if (newCosmetic == null) {
                return;
            }

            event.setCanceled(true);
            event.setCancellationResult(chimera.level().isClientSide() ? InteractionResult.SUCCESS : InteractionResult.CONSUME);
            if (chimera.level().isClientSide()) {
                return;
            }

            final PrimordialChimera pChimera = (PrimordialChimera) chimera;
            final PrimordialCosmeticDef old = pChimera.ndPrimordial$getCosmetic(newCosmetic.slot());
            if (old != null && !player.getAbilities().instabuild) {
                final ItemStack oldStack = new ItemStack(old.item());
                if (!player.getInventory().add(oldStack)) {
                    chimera.spawnAtLocation(oldStack);
                }
            }
            pChimera.ndPrimordial$setCosmetic(newCosmetic.slot(), newCosmetic);
            if (!player.getAbilities().instabuild) {
                held.shrink(1);
            }
            chimera.level().playSound(null, chimera.blockPosition(), SoundEvents.ARMOR_EQUIP_TURTLE, SoundSource.NEUTRAL, 0.9F, 1.1F);
            return;
        }

        // Shift + Shears on a tamed Chimera cleanly pops off all attached cosmetics back into inventory
        if (held.is(Items.SHEARS) && player.isSecondaryUseActive() && chimera.isTame() && chimera.isOwnedBy(player)) {
            final PrimordialChimera pChimera = (PrimordialChimera) chimera;
            boolean any = false;
            for (CosmeticSlot slot : CosmeticSlot.values()) {
                final PrimordialCosmeticDef existing = pChimera.ndPrimordial$getCosmetic(slot);
                if (existing != null) {
                    any = true;
                    if (!chimera.level().isClientSide()) {
                        if (!player.getAbilities().instabuild) {
                            final ItemStack drop = new ItemStack(existing.item());
                            if (!player.getInventory().add(drop)) {
                                chimera.spawnAtLocation(drop);
                            }
                        }
                        pChimera.ndPrimordial$setCosmetic(slot, null);
                    }
                }
            }
            if (any) {
                event.setCanceled(true);
                event.setCancellationResult(chimera.level().isClientSide() ? InteractionResult.SUCCESS : InteractionResult.CONSUME);
                if (!chimera.level().isClientSide()) {
                    chimera.level().playSound(null, chimera.blockPosition(), SoundEvents.SHEEP_SHEAR, SoundSource.NEUTRAL, 0.85F, 1.0F);
                }
            }
        }
    }
}
