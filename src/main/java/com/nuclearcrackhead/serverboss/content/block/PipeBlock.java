package com.nuclearcrackhead.serverboss.content.block;

import net.minecraft.util.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;
import java.util.function.Function;

public class PipeBlock extends Block implements SimpleWaterloggedBlock {

	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	public static final BooleanProperty SOUTH = BlockStateProperties.SOUTH;
	public static final BooleanProperty NORTH = BlockStateProperties.NORTH;
	public static final BooleanProperty UP = BlockStateProperties.UP;
	public static final BooleanProperty DOWN = BlockStateProperties.DOWN;
	public static final BooleanProperty EAST = BlockStateProperties.EAST;
	public static final BooleanProperty WEST = BlockStateProperties.WEST;

	public static final Map<Direction, BooleanProperty> DIRECTION_PROPERTIES = Map.of(
		Direction.NORTH, NORTH,
		Direction.SOUTH, SOUTH,
		Direction.EAST, EAST,
		Direction.WEST, WEST,
		Direction.UP, UP,
		Direction.DOWN, DOWN
	);

	public static final VoxelShape CONNECTOR_SHAPE = Block.box(5, 5, 5, 11, 11, 11);

	public static final Map<Direction, VoxelShape> DIRECTION_SHAPES = Map.of(
		Direction.NORTH, Block.box(5, 5, 0, 11, 11, 8),
		Direction.SOUTH, Block.box(5, 5, 8, 11, 11, 16),
		Direction.EAST, Block.box(8, 5, 5, 16, 11, 11),
		Direction.WEST, Block.box(0, 5, 5, 8, 11, 11),
		Direction.UP, Block.box(5, 8, 5, 11, 16, 11),
		Direction.DOWN, Block.box(5, 0, 5, 11, 8, 11)
	);

	public static final Function<BlockState, VoxelShape> SHAPE_CACHE = Util.memoize(PipeBlock::generateShape);

	public static VoxelShape generateShape(BlockState state) {
		VoxelShape shape = Shapes.empty();
		int connections = 0;

		for (Direction direction : Direction.values()) {
			BooleanProperty property = DIRECTION_PROPERTIES.get(direction);
			if (state.getValue(property)) {
				shape = Shapes.or(shape, DIRECTION_SHAPES.get(direction));
				connections++;
			}
		}
		if (connections == 0 || connections > 1) shape = Shapes.or(shape, CONNECTOR_SHAPE);

		return shape;
	}

	public PipeBlock(BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any()
			.setValue(NORTH, false)
			.setValue(SOUTH, false)
			.setValue(EAST, false)
			.setValue(WEST, false)
			.setValue(UP, false)
			.setValue(DOWN, false)
			.setValue(WATERLOGGED, false)
		);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(WATERLOGGED, NORTH, SOUTH, EAST, WEST, UP, DOWN);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.getConnectionState(context.getLevel(), context.getClickedPos());
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, net.minecraft.util.RandomSource random) {
		if (state.getValue(WATERLOGGED)) {
			ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		}
		return this.getConnectionState(level, pos);
	}

	private BlockState getConnectionState(LevelReader level, BlockPos pos) {
		BlockState state = this.defaultBlockState();

		for (Direction direction : Direction.values()) {
			BooleanProperty property = DIRECTION_PROPERTIES.get(direction);
			BlockPos offset = pos.relative(direction);
			if (this.canConnectTo(offset, level)) state = state.setValue(property, true);
		}

		state = state.setValue(WATERLOGGED, level.getFluidState(pos).is(Fluids.WATER));
		return state;
	}

	private boolean canConnectTo(BlockPos pos, BlockGetter level) {
		BlockState state = level.getBlockState(pos);
		Block block = state.getBlock();
		if (block instanceof PipeBlock) return true;
		if (!level.getFluidState(pos).isEmpty()) return false;
		return state.isSolidRender();
	}

	@Override
	protected FluidState getFluidState(BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(true) : super.getFluidState(state);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE_CACHE.apply(state);
	}

	@Override
	protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
		return 1.0F;
	}

	@Override
	protected boolean useShapeForLightOcclusion(BlockState state) {
		return true;
	}
}
