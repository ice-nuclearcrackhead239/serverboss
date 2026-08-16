package com.nuclearcrackhead.serverboss.content.status;

import com.nuclearcrackhead.serverboss.registry.ModDamageTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class FracturedStatusEffect extends MobEffect {

	public FracturedStatusEffect() {
		super(MobEffectCategory.HARMFUL, 0x82a1ff);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return duration % 3 == 0;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		int denominator = 2 + amplifier;
		if (entity.getHealth() > entity.getMaxHealth() / denominator) {
			entity.hurtServer(level, entity.damageSources().source(ModDamageTypes.FRACTURED), 1);
		}

		return true;
	}
}
