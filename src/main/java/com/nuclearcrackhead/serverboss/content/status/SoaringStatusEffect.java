package com.nuclearcrackhead.serverboss.content.status;

import com.nuclearcrackhead.serverboss.registry.ModParticles;
import com.nuclearcrackhead.serverboss.registry.ModStatusEffects;
import net.minecraft.core.particles.DustColorTransitionOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class SoaringStatusEffect extends MobEffect {

	private int safeticks;

	public SoaringStatusEffect() {
		super(MobEffectCategory.BENEFICIAL, 0x3ac0ff, ModParticles.SOARING.get());
		this.safeticks = 0;
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return duration < 198;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		if (this.safeticks > 0) {
			this.safeticks++;
			if (this.safeticks == 3) {
				this.safeticks = 0;
				entity.removeEffect(ModStatusEffects.SOARING);
				return false;
			}
		}

		if (entity.onGround() && amplifier == 0 && this.safeticks == 0) {
			level.sendParticles(new DustColorTransitionOptions(0xffffff, 0x3ac0ff, 2), entity.getX(), entity.getY(), entity.getZ(), 5, 0.5, 0, 0.5, 0);
			this.safeticks = 1;
		}

		return true;
	}
}
