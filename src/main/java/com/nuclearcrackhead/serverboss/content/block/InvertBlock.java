package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class InvertBlock extends BaseEntityBlock {
	public static final MapCodec<InvertBlock> CODEC = simpleCodec(InvertBlock::new);

	public InvertBlock(BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	public MapCodec<InvertBlock> codec() {
		return CODEC;
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.INVISIBLE;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new InvertBlockEntity(pos, state);
	}
}
