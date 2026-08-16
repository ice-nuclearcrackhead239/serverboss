package com.nuclearcrackhead.serverboss.content.item.dev;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.List;
import java.util.function.Consumer;

public class WrenchItem extends Item {
	public WrenchItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
		tooltip.accept(Component.translatable("item.svbcr.wrench.tooltip").withStyle(ChatFormatting.GRAY));
		tooltip.accept(Component.translatable("item.svbcr.wrench.tooltip2").withStyle(ChatFormatting.GRAY));
		tooltip.accept(Component.translatable("item.svbcr.wrench.tooltip3").withStyle(ChatFormatting.GRAY));
	}
}
