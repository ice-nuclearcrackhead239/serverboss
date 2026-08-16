package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ThinDoorBlock extends DoorBlock {
	public static final MapCodec<ThinDoorBlock> CODEC = RecordCodecBuilder.mapCodec(
		instance -> instance.group(BlockSetType.CODEC.fieldOf("block_set_type").forGetter(ThinDoorBlock::type), propertiesCodec())
			.apply(instance, ThinDoorBlock::new)
	);

	protected static final VoxelShape NORTH_SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 0.5);
	protected static final VoxelShape SOUTH_SHAPE = Block.box(0.0, 0.0, 15.5, 16.0, 16.0, 16.0);
	protected static final VoxelShape EAST_SHAPE = Block.box(15.5, 0.0, 0.0, 16.0, 16.0, 16.0);
	protected static final VoxelShape WEST_SHAPE = Block.box(0.0, 0.0, 0.0, 0.5, 16.0, 16.0);

	public ThinDoorBlock(BlockSetType type, BlockBehaviour.Properties properties) {
		super(type, properties);
	}

	@Override
	public MapCodec<? extends ThinDoorBlock> codec() {
		return CODEC;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		Direction direction = state.getValue(FACING);
		boolean closed = !state.getValue(OPEN);
		boolean rightHinge = state.getValue(HINGE) == DoorHingeSide.RIGHT;

		return switch (direction) {
			case SOUTH -> closed ? NORTH_SHAPE : (rightHinge ? WEST_SHAPE : EAST_SHAPE);
			case WEST -> closed ? EAST_SHAPE : (rightHinge ? NORTH_SHAPE : SOUTH_SHAPE);
			case NORTH -> closed ? SOUTH_SHAPE : (rightHinge ? EAST_SHAPE : WEST_SHAPE);
			default -> closed ? WEST_SHAPE : (rightHinge ? SOUTH_SHAPE : NORTH_SHAPE);
		};
	}
}
