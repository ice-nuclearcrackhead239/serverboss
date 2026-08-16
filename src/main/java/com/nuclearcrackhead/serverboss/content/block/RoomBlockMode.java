package com.nuclearcrackhead.serverboss.content.block;

import net.minecraft.util.StringRepresentable;

public enum RoomBlockMode implements StringRepresentable {
	NORMAL("normal"),
	SECRET("secret"),
	DROP("drop"),
	WARP("warp"),
	KILL("kill"),
	VKILL("vkill"),
	DENY("deny");

	public final String name;

	RoomBlockMode(final String name) {
		this.name = name;
	}

	@Override
	public String getSerializedName() {
		return name;
	}
}
