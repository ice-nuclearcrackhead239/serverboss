package com.nuclearcrackhead.serverboss.mixin;

import com.nuclearcrackhead.serverboss.content.entity.ILivingEntityMixin;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin implements ILivingEntityMixin {
	private boolean fallImmune = false;

	@Override
	public void setFallImmune(boolean fallImmune) {
		this.fallImmune = fallImmune;
	}

	@Inject(method = "causeFallDamage(DFLnet/minecraft/world/damagesource/DamageSource;)Z", at = @At("HEAD"), cancellable = true)
	public void svbcr$handleFallDamage(double fallDistance, float damageMultiplier, DamageSource source, CallbackInfoReturnable<Boolean> ci) {
		if (fallImmune) {
			ci.setReturnValue(true);
		}
	}
}
