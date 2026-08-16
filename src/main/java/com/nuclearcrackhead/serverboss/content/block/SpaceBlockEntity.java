package com.nuclearcrackhead.serverboss.content.block;

import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SpaceBlockEntity extends BlockEntity {
	public SpaceBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.SPACE_BLOCK_ENTITY.get(), pos, state);
	}
}
