package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.redstone.ExperimentalRedstoneUtils;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class BlackstonePedestal extends BaseEntityBlock {
	public static final MapCodec<BlackstonePedestal> CODEC = simpleCodec(BlackstonePedestal::new);

	public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
	public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
	public static final BooleanProperty HAS_BOOK = BlockStateProperties.HAS_BOOK;

	public static final VoxelShape BOTTOM_SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 2.0, 16.0);
	public static final VoxelShape MIDDLE_SHAPE = Block.box(4.0, 2.0, 4.0, 12.0, 14.0, 12.0);
	public static final VoxelShape BASE_SHAPE = Shapes.or(BOTTOM_SHAPE, MIDDLE_SHAPE);
	public static final VoxelShape COLLISION_SHAPE_TOP = Block.box(0.0, 15.0, 0.0, 16.0, 15.0, 16.0);
	public static final VoxelShape COLLISION_SHAPE = Shapes.or(BASE_SHAPE, COLLISION_SHAPE_TOP);
	public static final VoxelShape WEST_SHAPE = Shapes.or(
		Block.box(1.0, 10.0, 0.0, 5.333333, 14.0, 16.0),
		Block.box(5.333333, 12.0, 0.0, 9.666667, 16.0, 16.0),
		Block.box(9.666667, 14.0, 0.0, 14.0, 18.0, 16.0),
		BASE_SHAPE
	);
	public static final VoxelShape NORTH_SHAPE = Shapes.or(
		Block.box(0.0, 10.0, 1.0, 16.0, 14.0, 5.333333),
		Block.box(0.0, 12.0, 5.333333, 16.0, 16.0, 9.666667),
		Block.box(0.0, 14.0, 9.666667, 16.0, 18.0, 14.0),
		BASE_SHAPE
	);
	public static final VoxelShape EAST_SHAPE = Shapes.or(
		Block.box(10.666667, 10.0, 0.0, 15.0, 14.0, 16.0),
		Block.box(6.333333, 12.0, 0.0, 10.666667, 16.0, 16.0),
		Block.box(2.0, 14.0, 0.0, 6.333333, 18.0, 16.0),
		BASE_SHAPE
	);
	public static final VoxelShape SOUTH_SHAPE = Shapes.or(
		Block.box(0.0, 10.0, 10.666667, 16.0, 14.0, 15.0),
		Block.box(0.0, 12.0, 6.333333, 16.0, 16.0, 10.666667),
		Block.box(0.0, 14.0, 2.0, 16.0, 18.0, 6.333333),
		BASE_SHAPE
	);

	public BlackstonePedestal(BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(POWERED, false).setValue(HAS_BOOK, false));
	}

	@Override
	public MapCodec<BlackstonePedestal> codec() {
		return CODEC;
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Override
	protected VoxelShape getOcclusionShape(BlockState state) {
		return BASE_SHAPE;
	}

	@Override
	protected boolean useShapeForLightOcclusion(BlockState state) {
		return true;
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		Level level = context.getLevel();
		ItemStack itemStack = context.getItemInHand();
		Player player = context.getPlayer();
		boolean hasBook = false;
		if (!level.isClientSide() && player != null && player.canUseGameMasterBlocks()) {
			TypedEntityData<BlockEntityType<?>> blockEntityData = itemStack.get(DataComponents.BLOCK_ENTITY_DATA);
			if (blockEntityData != null && blockEntityData.contains("Book")) {
				hasBook = true;
			}
		}

		return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(HAS_BOOK, hasBook);
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return COLLISION_SHAPE;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return switch (state.getValue(FACING)) {
			case NORTH -> NORTH_SHAPE;
			case SOUTH -> SOUTH_SHAPE;
			case EAST -> EAST_SHAPE;
			case WEST -> WEST_SHAPE;
			default -> BASE_SHAPE;
		};
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, POWERED, HAS_BOOK);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new BlackstonePedestalEntity(pos, state);
	}

	public static boolean tryPlaceBook(@Nullable LivingEntity sourceEntity, Level level, BlockPos pos, BlockState state, ItemStack item) {
		if (!state.getValue(HAS_BOOK)) {
			if (!level.isClientSide()) {
				placeBook(sourceEntity, level, pos, state, item);
			}

			return true;
		} else {
			return false;
		}
	}

	private static void placeBook(@Nullable LivingEntity sourceEntity, Level level, BlockPos pos, BlockState state, ItemStack book) {
		if (level.getBlockEntity(pos) instanceof BlackstonePedestalEntity pedestal) {
			pedestal.setBook(book.consumeAndReturn(1, sourceEntity));
			resetBookState(sourceEntity, level, pos, state, true);
			level.playSound(null, pos, SoundEvents.BOOK_PUT, SoundSource.BLOCKS, 1.0F, 1.0F);
		}
	}

	public static void resetBookState(@Nullable Entity sourceEntity, Level level, BlockPos pos, BlockState state, boolean hasBook) {
		BlockState newState = state.setValue(POWERED, false).setValue(HAS_BOOK, hasBook);
		level.setBlock(pos, newState, 3);
		level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(sourceEntity, newState));
		updateBelow(level, pos, state);
	}

	public static void signalPageChange(Level level, BlockPos pos, BlockState state) {
		changePowered(level, pos, state, true);
		level.scheduleTick(pos, state.getBlock(), 2);
		level.levelEvent(1043, pos, 0);
	}

	private static void changePowered(Level level, BlockPos pos, BlockState state, boolean isPowered) {
		level.setBlock(pos, state.setValue(POWERED, isPowered), 3);
		updateBelow(level, pos, state);
	}

	private static void updateBelow(Level level, BlockPos pos, BlockState state) {
		Orientation orientation = ExperimentalRedstoneUtils.initialOrientation(level, state.getValue(FACING).getOpposite(), Direction.UP);
		level.updateNeighborsAt(pos.below(), state.getBlock(), orientation);
	}

	@Override
	protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		changePowered(level, pos, state, false);
	}

	@Override
	protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston) {
		if (state.getValue(POWERED)) {
			updateBelow(level, pos, state);
		}
	}

	@Override
	protected boolean isSignalSource(BlockState state) {
		return true;
	}

	@Override
	protected int ownSignal(BlockState state, BlockGetter level, BlockPos pos) {
		return state.getValue(POWERED) ? 15 : 0;
	}

	@Override
	protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return direction == Direction.UP && state.getValue(POWERED) ? 15 : 0;
	}

	@Override
	protected boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return state.getValue(HAS_BOOK) && level.getBlockEntity(pos) instanceof BlackstonePedestalEntity pedestal
			? pedestal.getRedstoneSignal()
			: 0;
	}

	@Override
	protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
		if (state.getValue(HAS_BOOK)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		} else if (itemStack.is(ItemTags.LECTERN_BOOKS)) {
			return tryPlaceBook(player, level, pos, state, itemStack) ? InteractionResult.SUCCESS : InteractionResult.PASS;
		} else {
			return itemStack.isEmpty() && hand == InteractionHand.MAIN_HAND ? InteractionResult.PASS : InteractionResult.TRY_WITH_EMPTY_HAND;
		}
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		if (state.getValue(HAS_BOOK)) {
			if (!level.isClientSide()) {
				this.openScreen(level, pos, player);
			}

			return InteractionResult.SUCCESS;
		} else {
			return InteractionResult.CONSUME;
		}
	}

	@Override
	protected @Nullable MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
		return !state.getValue(HAS_BOOK) ? null : super.getMenuProvider(state, level, pos);
	}

	private void openScreen(Level level, BlockPos pos, Player player) {
		if (level.getBlockEntity(pos) instanceof BlackstonePedestalEntity pedestal) {
			player.openMenu(pedestal);
			player.awardStat(Stats.INTERACT_WITH_LECTERN);
		}
	}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType type) {
		return false;
	}
}
