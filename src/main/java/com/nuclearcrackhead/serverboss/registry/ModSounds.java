package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {

	public static void init(IEventBus bus) {
		SOUND_EVENTS.register(bus);
	}

	public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
		DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, SVBCR.MOD_ID);

	public static final Supplier<SoundEvent> BLOCK_AGONY_ACTIVATE_FANGSNAP = register("block.agony.activate_fangsnap");
	public static final Supplier<SoundEvent> BLOCK_AGONY_ACTIVATE_ZOMBIESTEP = register("block.agony.activate_zombiestep");
	public static final Supplier<SoundEvent> BLOCK_SLUDGE_SLIDE = register("block.sludge.slide");
	public static final Supplier<SoundEvent> BLOCK_SPIKE_BLOCK_TRIGGER = register("block.spike_block.trigger");
	public static final Supplier<SoundEvent> BLOCK_SPIKE_BLOCK_UP = register("block.spike_block.up");
	public static final Supplier<SoundEvent> BLOCK_SPIKE_BLOCK_DOWN = register("block.spike_block.down");
	public static final Supplier<SoundEvent> BLOCK_BOUNCE_PAD = register("block.bounce_pad.launch");
	public static final Supplier<SoundEvent> BLOCK_SPEED_PAD = register("block.speed_pad.launch");
	public static final Supplier<SoundEvent> BLOCK_METAL_LADDER_STEP = register("block.metal_ladder.step");
	public static final Supplier<SoundEvent> BLOCK_FUMO_PLACE = register("block.fumo.place");
	public static final Supplier<SoundEvent> BLOCK_FUMO_BREAK = register("block.fumo.break");

	public static final Supplier<SoundEvent> MISC_ERROR = register("misc.error");
	public static final Supplier<SoundEvent> MISC_SECRET = register("misc.secret");

	private static Supplier<SoundEvent> register(String name) {
		return SOUND_EVENTS.register(name, SoundEvent::createVariableRangeEvent);
	}
}
