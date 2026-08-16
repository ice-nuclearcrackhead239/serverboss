package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.status.FracturedStatusEffect;
import com.nuclearcrackhead.serverboss.content.status.SoaringStatusEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModStatusEffects {

	public static void init(IEventBus bus) {
		MOB_EFFECTS.register(bus);
	}

	public static final DeferredRegister<MobEffect> MOB_EFFECTS =
		DeferredRegister.create(Registries.MOB_EFFECT, SVBCR.MOD_ID);

	public static final DeferredHolder<MobEffect, MobEffect> FRACTURED = MOB_EFFECTS.register("fractured", FracturedStatusEffect::new);

	public static final DeferredHolder<MobEffect, MobEffect> SOARING = MOB_EFFECTS.register("soaring",
		() -> new SoaringStatusEffect().addAttributeModifier(Attributes.FALL_DAMAGE_MULTIPLIER, SVBCR.of("effect.soaring"), -1.0F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
	);
}
