package com.primordial.nomendubium.common.item;

import com.primordial.nomendubium.common.PrimordialCosmeticDef;
import com.primordial.nomendubium.common.PrimordialRegistry;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class PrimordialCosmeticItem extends Item {

    private final String cosmeticId;

    public PrimordialCosmeticItem(String cosmeticId, Properties properties) {
        super(properties);
        this.cosmeticId = cosmeticId;
    }

    @Nullable
    public PrimordialCosmeticDef getCosmeticDef() {
        return PrimordialRegistry.getCosmetic(this.cosmeticId);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(this.getDescriptionId() + ".tooltip").withStyle(ChatFormatting.GRAY));
        final PrimordialCosmeticDef def = this.getCosmeticDef();
        if (def != null) {
            tooltip.add(Component.translatable("tooltip.nd_primordial.cosmetic." + def.slot().serializedName()).withStyle(ChatFormatting.GOLD));
        }
        tooltip.add(Component.translatable("tooltip.nd_primordial.cosmetic.note").withStyle(ChatFormatting.DARK_GRAY));
        super.appendHoverText(stack, level, tooltip, flag);
    }
}
