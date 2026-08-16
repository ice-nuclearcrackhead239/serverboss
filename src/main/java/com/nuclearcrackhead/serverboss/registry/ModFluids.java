package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.block.RadioactiveFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModFluids {

	public static void init(IEventBus bus) {
		FLUID_TYPES.register(bus);
		FLUIDS.register(bus);
	}

	public static final DeferredRegister<FluidType> FLUID_TYPES =
		DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, SVBCR.MOD_ID);

	public static final DeferredRegister<Fluid> FLUIDS =
		DeferredRegister.create(BuiltInRegistries.FLUID, SVBCR.MOD_ID);

	public static final DeferredHolder<FluidType, FluidType> RADIOACTIVE_FLUID_TYPE = FLUID_TYPES.register("radioactive",
		() -> new FluidType(FluidType.Properties.create().density(3000).viscosity(6000).lightLevel(13))
	);

	public static final DeferredHolder<Fluid, FlowingFluid> RADIOACTIVE_SOURCE = FLUIDS.register("radioactive_still",
		() -> new RadioactiveFluid.Source(ModFluids.RADIOACTIVE_PROPERTIES)
	);

	public static final DeferredHolder<Fluid, FlowingFluid> RADIOACTIVE_FLOWING = FLUIDS.register("radioactive_flowing",
		() -> new RadioactiveFluid.Flowing(ModFluids.RADIOACTIVE_PROPERTIES)
	);

	public static final BaseFlowingFluid.Properties RADIOACTIVE_PROPERTIES = new BaseFlowingFluid.Properties(
		() -> RADIOACTIVE_FLUID_TYPE.get(),
		() -> RADIOACTIVE_SOURCE.get(),
		() -> RADIOACTIVE_FLOWING.get()
	)
		.bucket(() -> ModItems.RADIOACTIVE_BUCKET.get())
		.block(() -> ModBlocks.RADIOACTIVE.get())
		.slopeFindDistance(3)
		.levelDecreasePerBlock(2)
		.explosionResistance(100.0F)
		.tickRate(5);
}
