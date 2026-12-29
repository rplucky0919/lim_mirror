package com.lim_mirror.Lim_Mirror;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import javax.annotation.Nullable;
import java.util.List;

public class DetainedAnthem extends Item implements ICurioItem {

    public DetainedAnthem(Properties properties) {
        super(properties);
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        LivingEntity living = slotContext.entity();
        if (living instanceof Player player && !player.level().isClientSide()) {
            player.getPersistentData().putBoolean("hasDetainedAnthem", true);
        }
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        LivingEntity living = slotContext.entity();
        if (living instanceof Player player) {
            player.getPersistentData().putBoolean("hasDetainedAnthem", false);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatableWithFallback("tooltip.lim_mirror.detained_anthem.1", "§7攻击带有流血的敌方（流血等级大于 5 级）时："));
        tooltip.add(Component.translatableWithFallback("tooltip.lim_mirror.detained_anthem.2", "§7  自身迅捷等级 §b+2"));
        tooltip.add(Component.translatableWithFallback("tooltip.lim_mirror.detained_anthem.3", "§7  造成伤害 §c+2"));
        tooltip.add(Component.translatableWithFallback("tooltip.lim_mirror.detained_anthem.4", "§7  造成全部伤害再提高 §c10%"));
    }
}