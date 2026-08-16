package com.nuclearcrackhead.serverboss.content.block;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class LargeTorchBlock extends BaseTorchBlock {
	protected static final MapCodec<SimpleParticleType> PARTICLE_OPTIONS_FIELD = BuiltInRegistries.PARTICLE_TYPE
		.byNameCodec()
		.comapFlatMap(
			type -> type instanceof SimpleParticleType simple ? DataResult.success(simple) : DataResult.error(() -> "Not a SimpleParticleType: " + type),
			type -> (ParticleType<?>) type
		)
		.fieldOf("particle_options");

	public static final MapCodec<LargeTorchBlock> CODEC = RecordCodecBuilder.mapCodec(
		i -> i.group(PARTICLE_OPTIONS_FIELD.forGetter(b -> b.particle), propertiesCodec()).apply(i, LargeTorchBlock::new)
	);

	protected final SimpleParticleType particle;

	protected static final VoxelShape SHAPE = Block.box(6.0, 0.0, 6.0, 10.0, 26.0, 10.0);

	@Override
	protected VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	public MapCodec<? extends LargeTorchBlock> codec() {
		return CODEC;
	}

	public LargeTorchBlock(SimpleParticleType particle, BlockBehaviour.Properties properties) {
		super(properties);
		this.particle = particle;
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		double x = (double) pos.getX() + 0.5;
		double y = (double) pos.getY() + 1.6875;
		double z = (double) pos.getZ() + 0.5;
		level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0, 0.0, 0.0);
		level.addParticle(this.particle, x, y, z, 0.0, 0.0, 0.0);
	}
}
