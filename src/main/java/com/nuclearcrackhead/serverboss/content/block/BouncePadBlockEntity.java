package com.nuclearcrackhead.serverboss.content.block;

import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import com.nuclearcrackhead.serverboss.registry.ModParticles;
import com.nuclearcrackhead.serverboss.registry.ModSounds;
import com.nuclearcrackhead.serverboss.registry.ModStatusEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class BouncePadBlockEntity extends BlockEntity {
	public BouncePadBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.BOUNCE_PAD.get(), pos, state);
	}

	public static final int BOUNCE_COOLDOWN = 15;
	protected int cooldown = 0;

	public void tryBounce(Level level, BlockPos pos, BlockState state, Entity entity) {
		if (cooldown == 0) {
			entity.setDeltaMovement(entity.getDeltaMovement().add(0, 1.5, 0));
			level.playSound(null, pos, ModSounds.BLOCK_BOUNCE_PAD.get(), SoundSource.BLOCKS, 1.0f, 1.0f);
			if (level instanceof ServerLevel serverLevel) {
				Vec3 center = Vec3.atCenterOf(pos);
				serverLevel.sendParticles(ModParticles.BOUNCE.get(), center.x, center.y + 0.5, center.z, 1, 0, 0, 0, 0);
			}
			if (entity instanceof LivingEntity livingEntity && !level.isClientSide()) {
				livingEntity.addEffect(new MobEffectInstance(ModStatusEffects.SOARING, 200, 0));
			}
			level.setBlock(pos, state.setValue(BouncePadBlock.ACTIVE, false), 3);
			cooldown = BOUNCE_COOLDOWN;
		}
	}

	public static void tick(Level level, BlockPos pos, BlockState state, BouncePadBlockEntity blockEntity) {
		if (blockEntity.cooldown > 0) {
			blockEntity.cooldown--;
			if (blockEntity.cooldown == 0) {
				level.setBlock(pos, state.setValue(BouncePadBlock.ACTIVE, true), 3);
			}
		}
	}
}
