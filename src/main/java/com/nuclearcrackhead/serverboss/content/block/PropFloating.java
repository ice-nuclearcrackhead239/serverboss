package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.Fluids;

public class PropFloating extends Prop {
	public static final MapCodec<PropFloating> CODEC = simpleCodec(PropFloating::new);

	public static final BooleanProperty FLOATING = BooleanProperty.create("floating");

	public PropFloating(BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	public MapCodec<PropFloating> codec() {
		return CODEC;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FLOATING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockPos pos = context.getClickedPos();
		Level level = context.getLevel();
		boolean floating = level.getFluidState(pos.offset(0, -1, 0)).is(Fluids.WATER);
		return this.defaultBlockState().setValue(FLOATING, floating);
	}
}
