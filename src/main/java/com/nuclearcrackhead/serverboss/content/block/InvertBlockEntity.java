package com.nuclearcrackhead.serverboss.content.block;

import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class InvertBlockEntity extends BlockEntity {
	public InvertBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.INVERT_BLOCK_ENTITY.get(), pos, state);
	}
}
