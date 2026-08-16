package com.nuclearcrackhead.serverboss.content.block;

import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class RdTree extends BlockEntity {
	public RdTree(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.RD_TREE.get(), pos, state);
	}
}
