package com.nuclearcrackhead.serverboss.registry;

import java.util.function.Supplier;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.entity.*;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.bus.api.IEventBus;

public class ModEntities {
	public static void init(IEventBus bus) {
		ENTITY_TYPES.register(bus);
	}

	public static final DeferredRegister.Entities ENTITY_TYPES = DeferredRegister.createEntities(SVBCR.MOD_ID);

	//public static final DeferredHolder<EntityType<?>, EntityType<BasicBullet>> BASIC_BULLET_TYPE = ENTITY_TYPES.registerEntityType("basic_bullet", BasicBullet::new, MobCategory.MISC, builder -> builder.sized(0.25f, 0.25f).eyeHeight(0.125f).updateInterval(1));
	public static final Supplier<EntityType<BasicBullet>> BASIC_BULLET_TYPE = ENTITY_TYPES.registerEntityType("basic_bullet", BasicBullet::new, MobCategory.MISC, builder -> builder.sized(0.25f, 0.25f).eyeHeight(0.125f).updateInterval(1));
}
