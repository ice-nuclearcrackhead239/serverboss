package com.nuclearcrackhead.serverboss.content.block;

import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import com.nuclearcrackhead.serverboss.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SpikeBlockEntity extends BlockEntity {
	public SpikeBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.SPIKE_BLOCK.get(), pos, state);
	}

	public static final int SPIKE_DELAY = 10;
	public static final int SPIKE_DURATION = 80;
	protected int spikeTimer = 0;

	public void spawnSpike(Level level, BlockPos pos, BlockState state, Entity entity) {
		if (spikeTimer == 0) {
			level.playSound(null, pos, ModSounds.BLOCK_SPIKE_BLOCK_TRIGGER.get(), SoundSource.BLOCKS);
			spikeTimer = SPIKE_DELAY + SPIKE_DURATION;
		}
	}

	public static void tick(Level level, BlockPos pos, BlockState state, SpikeBlockEntity blockEntity) {
		if (blockEntity.spikeTimer > 0) {
			blockEntity.spikeTimer--;
			if (blockEntity.spikeTimer == SPIKE_DURATION) {
				level.playSound(null, pos, ModSounds.BLOCK_SPIKE_BLOCK_UP.get(), SoundSource.BLOCKS);
				level.setBlock(pos, state.setValue(SpikeBlock.ACTIVE, true), 3);
			}
			if (blockEntity.spikeTimer == 0) {
				level.playSound(null, pos, ModSounds.BLOCK_SPIKE_BLOCK_DOWN.get(), SoundSource.BLOCKS);
				level.setBlock(pos, state.setValue(SpikeBlock.ACTIVE, false), 3);
			}
		}
	}
}
