package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import com.nuclearcrackhead.serverboss.registry.ModBlocks;
import com.nuclearcrackhead.serverboss.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.function.Consumer;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public class Sludge extends HalfTransparentBlock {
	public static final MapCodec<Sludge> CODEC = simpleCodec(Sludge::new);

	protected static final VoxelShape SHAPE = Block.box(1.0, 0.0, 1.0, 15.0, 15.0, 15.0);
	protected static final VoxelShape LINESHAPE = Block.box(0.0, -1.0, 0.0, 16.0, 15.0, 16.0);

	public Sludge(BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	public MapCodec<Sludge> codec() {
		return CODEC;
	}

	private static boolean hasSludgeEffects(Entity entity) {
		return entity instanceof LivingEntity || entity instanceof AbstractMinecart || entity instanceof PrimedTnt || entity instanceof AbstractBoat;
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return LINESHAPE;
	}

	@Override
	protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean isPrecise) {
		if (this.isSliding(pos, entity)) {
			this.triggerAdvancement(entity, pos);
			this.updateSlidingVelocity(entity);
			this.addCollisionEffects(level, entity);
		}

		super.entityInside(state, level, pos, entity, effectApplier, isPrecise);
	}

	private static double method_65067(double d) {
		return d / 0.98 + 0.08;
	}

	private static double method_65068(double d) {
		return (d - 0.08) * 0.98;
	}

	private boolean isSliding(BlockPos pos, Entity entity) {
		if (entity.onGround()) {
			return false;
		} else if (entity.getY() > (double) pos.getY() + 0.9375 - 1.0E-7) {
			return false;
		} else if (method_65067(entity.getDeltaMovement().y) >= -0.08) {
			return false;
		} else {
			double d = Math.abs((double) pos.getX() + 0.5 - entity.getX());
			double e = Math.abs((double) pos.getZ() + 0.5 - entity.getZ());
			double f = 0.4375 + (double) (entity.getBbWidth() / 2.0F);
			return d + 1.0E-7 > f || e + 1.0E-7 > f;
		}
	}

	private void triggerAdvancement(Entity entity, BlockPos pos) {
		if (entity instanceof ServerPlayer serverPlayer && entity.level().getGameTime() % 20L == 0L) {
			CriteriaTriggers.HONEY_BLOCK_SLIDE.trigger(serverPlayer, entity.level().getBlockState(pos));
		}
	}

	private void updateSlidingVelocity(Entity entity) {
		Vec3 velocity = entity.getDeltaMovement();
		if (method_65067(entity.getDeltaMovement().y) < -0.13) {
			double d = -0.05 / method_65067(entity.getDeltaMovement().y);
			entity.setDeltaMovement(new Vec3(velocity.x * d, method_65068(-0.05), velocity.z * d));
		} else {
			entity.setDeltaMovement(new Vec3(velocity.x, method_65068(-0.05), velocity.z));
		}

		entity.resetFallDistance();
	}

	private void addCollisionEffects(Level level, Entity entity) {
		if (hasSludgeEffects(entity)) {
			if (level.getRandom().nextInt(5) == 0) {
				entity.playSound(ModSounds.BLOCK_SLUDGE_SLIDE.get(), 1.0F, 0.75F);
			}

			if (level.isClientSide() && level.getRandom().nextInt(5) == 0) {
				addRegularParticles(entity);
			}
		}
	}

	public static void addRegularParticles(Entity entity) {
		addParticles(entity, 5);
	}

	public static void addRichParticles(Entity entity) {
		addParticles(entity, 10);
	}

	private static void addParticles(Entity entity, int count) {
		if (entity.level().isClientSide()) {
			BlockState blockState = ModBlocks.SLUDGE.get().defaultBlockState();

			for (int i = 0; i < count; ++i) {
				entity.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockState), entity.getX(), entity.getY(), entity.getZ(), 0.0, 0.0, 0.0);
			}
		}
	}
}
