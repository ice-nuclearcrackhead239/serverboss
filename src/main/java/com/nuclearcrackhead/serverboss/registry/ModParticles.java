package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModParticles {

	public static void init(IEventBus bus) {
		PARTICLE_TYPES.register(bus);
	}

	public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
		DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, SVBCR.MOD_ID);

	public static final Supplier<SimpleParticleType> AGONY_SOUL = register("agony_soul");
	public static final Supplier<SimpleParticleType> SOARING = register("soaring");
	public static final Supplier<SimpleParticleType> BOUNCE = register("bounce");
	public static final Supplier<SimpleParticleType> SPEED_BLAST = register("speedpad");
	public static final Supplier<SimpleParticleType> HUB_FLAME = register("hub_flame");

	private static Supplier<SimpleParticleType> register(String name) {
		return PARTICLE_TYPES.register(name, () -> new SimpleParticleType(false));
	}
}
