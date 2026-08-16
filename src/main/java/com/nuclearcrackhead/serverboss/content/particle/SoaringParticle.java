package com.nuclearcrackhead.serverboss.content.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SoaringParticle extends SingleQuadParticle {
	private final SpriteSet spriteSet;

	protected SoaringParticle(ClientLevel level, double x, double y, double z, double d, SpriteSet spriteSet) {
		super(level, x, y, z, spriteSet.first());
		this.lifetime = 4 + this.random.nextInt(4);
		this.setColor(1.0f, 1.0f, 1.0f);
		this.quadSize = 1.0F - (float) d * 0.5F;
		this.spriteSet = spriteSet;
		this.setSpriteFromAge(spriteSet);
	}

	@Override
	public FacingCameraMode getFacingCameraMode() {
		return FacingCameraMode.LOOKAT_Y;
	}

	@Override
	public void tick() {
		super.tick();
		if (this.age >= this.lifetime) {
			this.remove();
		} else {
			this.setSpriteFromAge(this.spriteSet);
		}
	}

	@Override
	public SingleQuadParticle.Layer getLayer() {
		return SingleQuadParticle.Layer.OPAQUE;
	}

	@OnlyIn(Dist.CLIENT)
	public static class Provider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet spriteSet;

		public Provider(SpriteSet spriteSet) {
			this.spriteSet = spriteSet;
		}

		@Override
		public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xa, double ya, double za, RandomSource random) {
			return new SoaringParticle(level, x, y, z, xa, this.spriteSet);
		}
	}
}
