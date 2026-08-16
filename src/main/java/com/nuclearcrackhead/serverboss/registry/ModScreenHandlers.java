package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.packet.UpdateRoomBlockS2CPacket;
import com.nuclearcrackhead.serverboss.content.screen.RoomBlockScreenHandler;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModScreenHandlers {

	public static void init(IEventBus bus) {
		REGISTRY.register(bus);
	}

	public static final DeferredRegister<MenuType<?>> REGISTRY =
		DeferredRegister.create(Registries.MENU, SVBCR.MOD_ID);

	public static final Supplier<MenuType<RoomBlockScreenHandler>> ROOM_BLOCK_SCREEN_HANDLER = REGISTRY.register("room_block",
		() -> new MenuType<>(new IContainerFactory<RoomBlockScreenHandler>() {
			@Override
			public RoomBlockScreenHandler create(int windowId, Inventory inventory, RegistryFriendlyByteBuf data) {
				if (data == null) {
					return new RoomBlockScreenHandler(windowId);
				}
				UpdateRoomBlockS2CPacket payload = new UpdateRoomBlockS2CPacket(
					data.readBlockPos(),
					data.readUtf(),
					data.readUtf(),
					data.readBlockPos(),
					data.readBlockPos(),
					data.readBoolean(),
					data.readUtf()
				);
				return new RoomBlockScreenHandler(windowId, inventory, payload);
			}
		}, FeatureFlags.VANILLA_SET)
	);
}
