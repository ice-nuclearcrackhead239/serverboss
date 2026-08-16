package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import com.nuclearcrackhead.serverboss.registry.ModDamageTypes;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.function.Consumer;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public class BarbedWire extends HorizontalDirectionalBlock {
	public static final MapCodec<BarbedWire> CODEC = simpleCodec(BarbedWire::new);

	public static final VoxelShape X_SHAPE = Block.box(2.0, 0.0, 0.0, 12.0, 11.3, 16.0);
	public static final VoxelShape Z_SHAPE = Block.box(0.0, 0.0, 2.0, 16.0, 11.3, 12.0);

	public BarbedWire(BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	@Override
	public MapCodec<BarbedWire> codec() {
		return CODEC;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		switch (state.getValue(FACING).getAxis()) {
			case X:
			default:
				return X_SHAPE;
			case Z:
				return Z_SHAPE;
		}
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		Direction direction = context.getHorizontalDirection();
		BlockState blockState = context.getLevel().getBlockState(context.getClickedPos().relative(direction.getOpposite()));
		return blockState.is(this) && blockState.getValue(FACING) == direction
			? this.defaultBlockState().setValue(FACING, direction.getOpposite())
			: this.defaultBlockState().setValue(FACING, direction);
	}

	@Override
	protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean isPrecise) {
		if (entity instanceof LivingEntity livingEntity) {
			entity.makeStuckInBlock(state, new Vec3(0.8F, 0.75, 0.8F));
			if (level instanceof ServerLevel serverLevel) {
				float speed = (float) new Vec3(0.0, 0.0, 0.0).distanceTo(entity.getDeltaMovement()) * 20.0f;
				livingEntity.hurtServer(serverLevel, entity.damageSources().source(ModDamageTypes.BARBED_WIRE_DAMAGE, null), (int) speed);
			}
		}
	}
}
