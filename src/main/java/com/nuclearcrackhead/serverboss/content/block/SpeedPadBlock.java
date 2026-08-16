package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.function.Consumer;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

import java.util.List;

public class SpeedPadBlock extends BaseEntityBlock {
	public static final BooleanProperty ACTIVE = BooleanProperty.create("active");
	public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;

	public static final MapCodec<SpeedPadBlock> CODEC = simpleCodec(SpeedPadBlock::new);

	@Override
	public MapCodec<SpeedPadBlock> codec() {
		return CODEC;
	}

	public SpeedPadBlock(BlockBehaviour.Properties properties) {
		super(properties);
		registerDefaultState(getStateDefinition().any().setValue(ACTIVE, true).setValue(FACING, Direction.NORTH));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(ACTIVE, FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(FACING, context.getNearestLookingDirection().getOpposite().getOpposite()).setValue(ACTIVE, true);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new SpeedPadBlockEntity(pos, state);
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return createTickerHelper(type, ModBlockEntityTypes.SPEED_PAD.get(), SpeedPadBlockEntity::tick);
	}

	public static boolean isHorizontal(BlockState state) {
		Direction dir = state.getValue(FACING);
		return switch (dir) {
			case UP, DOWN -> false;
			case NORTH, EAST, SOUTH, WEST -> true;
		};
	}

	@Override
	public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
		if (level.getBlockEntity(pos) instanceof SpeedPadBlockEntity speedPadEntity && state.getValue(ACTIVE) && isHorizontal(state)) {
			speedPadEntity.tryBounce(level, pos, state, entity);
		}
	}

	@Override
	public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
		if (isHorizontal(state)) {
			entity.causeFallDamage(fallDistance, 0.2F, level.damageSources().fall());
		} else {
			super.fallOn(level, state, pos, entity, fallDistance);
		}
	}
}
