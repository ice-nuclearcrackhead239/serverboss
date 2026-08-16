package com.nuclearcrackhead.serverboss.registry;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

public class ModSoundGroups {
	public static final SoundType PUDDLE = new SoundType(1.0F, 1.0F, SoundEvents.GENERIC_SPLASH, SoundEvents.GENERIC_SWIM, SoundEvents.GENERIC_SPLASH, SoundEvents.GENERIC_SWIM, SoundEvents.GENERIC_SPLASH);
	public static final SoundType METAL_LADDER = new SoundType(1.0F, 1.0F, SoundEvents.METAL_BREAK, ModSounds.BLOCK_METAL_LADDER_STEP.get(), SoundEvents.METAL_PLACE, ModSounds.BLOCK_METAL_LADDER_STEP.get(), ModSounds.BLOCK_METAL_LADDER_STEP.get());
	public static final SoundType FUMO = new SoundType(1.0F, 1.0F, ModSounds.BLOCK_FUMO_BREAK.get(), SoundEvents.WOOL_STEP, ModSounds.BLOCK_FUMO_PLACE.get(), SoundEvents.WOOL_STEP, SoundEvents.WOOL_STEP);
}
