package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import com.nuclearcrackhead.serverboss.registry.ModDamageTypes;
import com.nuclearcrackhead.serverboss.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.FrontAndTop;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;
import java.util.function.Consumer;

public class Agony extends Block {
	public static final MapCodec<Agony> CODEC = simpleCodec(Agony::new);

	private static final EnumProperty<FrontAndTop> ORIENTATION = BlockStateProperties.ORIENTATION;

	protected static final VoxelShape SHAPE = Block.box(1.0, 0.0, 1.0, 16.0, 15.0, 16.0);

	public Agony(BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	public MapCodec<Agony> codec() {
		return CODEC;
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
		if (entity instanceof LivingEntity livingEntity && level instanceof ServerLevel serverLevel) {
			livingEntity.hurtServer(serverLevel, entity.damageSources().source(ModDamageTypes.AGONY_DAMAGE, null), livingEntity.getMaxHealth() / 7);
			serverLevel.sendParticles(new DustParticleOptions(ARGB.colorFromFloat(0f, 1f, 1f, 0f), 2), livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 4, 0.2, 0, 0.2, 0);
			if (!level.isClientSide() && (livingEntity.hurtTime == 10)) {
				level.playSound(null, pos, ModSounds.BLOCK_AGONY_ACTIVATE_FANGSNAP.get(), SoundSource.BLOCKS);
				level.playSound(null, pos, ModSounds.BLOCK_AGONY_ACTIVATE_ZOMBIESTEP.get(), SoundSource.BLOCKS);
			}
		}

		super.stepOn(level, pos, state, entity);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		Direction front = context.getNearestLookingDirection().getOpposite();
		Direction top;
		switch (front) {
			case DOWN -> top = context.getHorizontalDirection().getOpposite();
			case UP -> top = context.getHorizontalDirection();
			default -> top = Direction.UP;
		}
		return this.defaultBlockState().setValue(ORIENTATION, FrontAndTop.fromFrontAndTop(front, top));
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(ORIENTATION, rotation.rotation().rotate(state.getValue(ORIENTATION)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror) {
		return state.setValue(ORIENTATION, mirror.rotation().rotate(state.getValue(ORIENTATION)));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(ORIENTATION);
	}
}
