package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.content.packet.UpdateRoomBlockC2SPacket;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class ModPackets {

	public static void register(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar registrar = event.registrar("1");
		registrar.playToServer(UpdateRoomBlockC2SPacket.TYPE, UpdateRoomBlockC2SPacket.STREAM_CODEC, UpdateRoomBlockC2SPacket::handle);
	}
}
