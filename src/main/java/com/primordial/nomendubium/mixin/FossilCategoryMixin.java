package com.primordial.nomendubium.mixin;

import com.primordial.nomendubium.common.PrimordialRegistry;
import dev.xylonity.nomendubium.common.item.fossil.util.FossilCategory;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FossilCategory.class)
public abstract class FossilCategoryMixin {

    @Inject(method = "randomResult", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndPrimordial$injectFossilRewards(RandomSource random, CallbackInfoReturnable<ItemStack> cir) {
        final FossilCategory self = (FossilCategory) (Object) this;
        final Item reward = PrimordialRegistry.rollPaleontologyReward(self, random);
        if (reward != null) {
            cir.setReturnValue(new ItemStack(reward));
        }
    }
}
