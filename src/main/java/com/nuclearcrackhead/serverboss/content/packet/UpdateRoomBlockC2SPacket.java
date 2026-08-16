package com.nuclearcrackhead.serverboss.content.packet;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.block.RoomBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record UpdateRoomBlockC2SPacket(BlockPos targetPos, String name, String mobList, BlockPos roomPos, BlockPos roomSize, boolean showBounds, String forceFieldList) implements CustomPacketPayload {

	public static final CustomPacketPayload.Type<UpdateRoomBlockC2SPacket> TYPE = new CustomPacketPayload.Type<>(SVBCR.of("update_room_packet"));

	public static final StreamCodec<RegistryFriendlyByteBuf, UpdateRoomBlockC2SPacket> STREAM_CODEC = StreamCodec.composite(
		BlockPos.STREAM_CODEC, UpdateRoomBlockC2SPacket::targetPos,
		ByteBufCodecs.STRING_UTF8, UpdateRoomBlockC2SPacket::name,
		ByteBufCodecs.STRING_UTF8, UpdateRoomBlockC2SPacket::mobList,
		BlockPos.STREAM_CODEC, UpdateRoomBlockC2SPacket::roomPos,
		BlockPos.STREAM_CODEC, UpdateRoomBlockC2SPacket::roomSize,
		ByteBufCodecs.BOOL, UpdateRoomBlockC2SPacket::showBounds,
		ByteBufCodecs.STRING_UTF8, UpdateRoomBlockC2SPacket::forceFieldList,
		UpdateRoomBlockC2SPacket::new
	);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(UpdateRoomBlockC2SPacket packet, IPayloadContext context) {
		context.enqueueWork(() -> {
			if (context.player().level().getBlockEntity(packet.targetPos()) instanceof RoomBlockEntity roomBlockEntity) {
				roomBlockEntity.update(packet);
			}
		});
	}
}
