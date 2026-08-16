package com.nuclearcrackhead.serverboss.content.packet;

import net.minecraft.core.BlockPos;

public record UpdateRoomBlockS2CPacket(BlockPos targetPos, String name, String mobList, BlockPos roomPos, BlockPos roomSize, boolean showBounds, String forceFieldList) {}
