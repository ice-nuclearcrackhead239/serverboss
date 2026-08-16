package com.nuclearcrackhead.serverboss.content.block;

import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import com.nuclearcrackhead.serverboss.registry.ModParticles;
import com.nuclearcrackhead.serverboss.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class SpeedPadBlockEntity extends BlockEntity {
	public SpeedPadBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.SPEED_PAD.get(), pos, state);
	}

	public static final int SPEED_COOLDOWN = 15;
	protected int cooldown = 0;

	public void tryBounce(Level level, BlockPos pos, BlockState state, Entity entity) {
		if (cooldown == 0 && SpeedPadBlock.isHorizontal(state)) {
			Vec3 dirForce = new Vec3(0, 0, 0);
			Direction dir = state.getValue(SpeedPadBlock.FACING);
			switch (dir) {
				case NORTH -> dirForce = new Vec3(0, 0, -3);
				case EAST -> dirForce = new Vec3(3, 0, 0);
				case SOUTH -> dirForce = new Vec3(0, 0, 3);
				case WEST -> dirForce = new Vec3(-3, 0, 0);
			}
			entity.setDeltaMovement(entity.getDeltaMovement().add(dirForce).add(0, 0.4, 0));
			level.playSound(null, pos, ModSounds.BLOCK_SPEED_PAD.get(), SoundSource.BLOCKS, 1.0f, 1.0f);
			if (level instanceof ServerLevel serverLevel) {
				Vec3 center = Vec3.atCenterOf(pos);
				serverLevel.sendParticles(ModParticles.SPEED_BLAST.get(), center.x, center.y + 0.5, center.z, 1, 0, 0, 0, 0);
			}
			level.setBlock(pos, state.setValue(SpeedPadBlock.ACTIVE, false), 3);
			cooldown = SPEED_COOLDOWN;
		}
	}

	public static void tick(Level level, BlockPos pos, BlockState state, SpeedPadBlockEntity blockEntity) {
		if (blockEntity.cooldown > 0) {
			blockEntity.cooldown--;
			if (blockEntity.cooldown == 0) {
				level.setBlock(pos, state.setValue(SpeedPadBlock.ACTIVE, true), 3);
			}
		}
	}
}
