package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.block.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntityTypes {

	public static void init(IEventBus bus) {
		REGISTRY.register(bus);
	}

	public static final DeferredRegister<BlockEntityType<?>> REGISTRY =
		DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, SVBCR.MOD_ID);

	public static final Supplier<BlockEntityType<SpikeBlockEntity>> SPIKE_BLOCK = register("spike_block",
		() -> new BlockEntityType<>(SpikeBlockEntity::new, ModBlocks.SPIKE_BLOCK.get())
	);

	public static final Supplier<BlockEntityType<RoomBlockEntity>> ROOM_BLOCK = register("room_block",
		() -> new BlockEntityType<>(RoomBlockEntity::new, ModBlocks.ROOM_BLOCK.get())
	);

	public static final Supplier<BlockEntityType<BlackstonePedestalEntity>> BLACKSTONE_PEDESTAL = register("blackstone_pedestal",
		() -> new BlockEntityType<>(BlackstonePedestalEntity::new, ModBlocks.BLACKSTONE_PEDESTAL.get())
	);

	public static final Supplier<BlockEntityType<RdTree>> RD_TREE = register("rd_tree",
		() -> new BlockEntityType<>(RdTree::new, ModBlocks.RD_TREE.get())
	);

	public static final Supplier<BlockEntityType<SpaceBlockEntity>> SPACE_BLOCK_ENTITY = register("space_block_entity",
		() -> new BlockEntityType<>(SpaceBlockEntity::new, ModBlocks.SHADER_SPACE.get())
	);

	public static final Supplier<BlockEntityType<InvertBlockEntity>> INVERT_BLOCK_ENTITY = register("invert_block_entity",
		() -> new BlockEntityType<>(InvertBlockEntity::new, ModBlocks.SHADER_INVERT.get())
	);

	public static final Supplier<BlockEntityType<BouncePadBlockEntity>> BOUNCE_PAD = register("bounce_pad",
		() -> new BlockEntityType<>(BouncePadBlockEntity::new, ModBlocks.BOUNCE_PAD.get())
	);

	public static final Supplier<BlockEntityType<SpeedPadBlockEntity>> SPEED_PAD = register("speed_pad",
		() -> new BlockEntityType<>(SpeedPadBlockEntity::new, ModBlocks.SPEED_PAD.get())
	);

	private static <T extends net.minecraft.world.level.block.entity.BlockEntity> Supplier<BlockEntityType<T>> register(String name, Supplier<BlockEntityType<T>> supplier) {
		return REGISTRY.register(name, supplier);
	}
}
