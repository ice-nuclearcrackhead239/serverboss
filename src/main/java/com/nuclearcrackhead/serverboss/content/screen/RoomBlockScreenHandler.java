package com.nuclearcrackhead.serverboss.content.screen;

import com.nuclearcrackhead.serverboss.content.packet.UpdateRoomBlockS2CPacket;
import com.nuclearcrackhead.serverboss.registry.ModScreenHandlers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public class RoomBlockScreenHandler extends AbstractContainerMenu {
	private UpdateRoomBlockS2CPacket payload;

	public RoomBlockScreenHandler(int containerId) {
		super(ModScreenHandlers.ROOM_BLOCK_SCREEN_HANDLER.get(), containerId);
	}

	public RoomBlockScreenHandler(int containerId, Inventory inventory, UpdateRoomBlockS2CPacket payload) {
		this(containerId);
		this.payload = payload;
	}

	@Override
	public ItemStack quickMoveStack(Player player, int invSlot) {
		return ItemStack.EMPTY;
	}

	@Override
	public boolean stillValid(Player player) {
		return true;
	}

	public UpdateRoomBlockS2CPacket getPayload() {
		return payload;
	}
}
