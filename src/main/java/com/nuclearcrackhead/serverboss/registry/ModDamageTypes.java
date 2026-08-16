package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypes {

	public static final ResourceKey<DamageType> AGONY_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, SVBCR.of("agony"));
	public static final ResourceKey<DamageType> SPIKE_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, SVBCR.of("spike"));
	public static final ResourceKey<DamageType> FRACTURED = ResourceKey.create(Registries.DAMAGE_TYPE, SVBCR.of("fractured"));
	public static final ResourceKey<DamageType> BULLET_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, SVBCR.of("bullet"));
	public static final ResourceKey<DamageType> BARBED_WIRE_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, SVBCR.of("barbed_wire"));
}
