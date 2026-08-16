package com.nuclearcrackhead.serverboss.content.item.dev;

import com.nuclearcrackhead.serverboss.content.block.ForcefieldBlock;
import com.nuclearcrackhead.serverboss.registry.ModBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.function.Consumer;

public class ForcefieldBellItem extends Item {
	public ForcefieldBellItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
		tooltip.accept(Component.translatable("item.svbcr.forcefield_bell.tooltip").withStyle(ChatFormatting.GRAY));
		tooltip.accept(Component.translatable("item.svbcr.forcefield_bell.tooltip2").withStyle(ChatFormatting.GRAY));
	}

	@Override
	public InteractionResult use(Level level, Player user, InteractionHand hand) {
		level.playSound(user, user.blockPosition(), SoundEvents.BELL_BLOCK, SoundSource.PLAYERS, 1.0F, 1.0F);
		level.playSound(user, user.blockPosition(), SoundEvents.BELL_RESONATE, SoundSource.PLAYERS, 1.0F, 1.0F);

		if (level instanceof ServerLevel serverLevel) {
			for (BlockPos blockPos : BlockPos.withinManhattan(user.blockPosition(), 15, 15, 15)) {
				BlockState blockState = serverLevel.getBlockState(blockPos);
				if (blockState.getBlock() == ModBlocks.FORCEFIELD.get()) {
					serverLevel.setBlock(blockPos, blockState.setValue(ForcefieldBlock.OPEN, false), 3);
				}
			}
		}

		user.awardStat(Stats.ITEM_USED.get(this));
		return InteractionResult.SUCCESS;
	}
}
