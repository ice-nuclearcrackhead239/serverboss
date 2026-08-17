package com.nuclearcrackhead.serverboss;

import com.mojang.logging.LogUtils;
import com.nuclearcrackhead.serverboss.registry.*;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import org.slf4j.Logger;

@Mod(SVBCR.MOD_ID)
public class SVBCR {

	public static final String MOD_ID = "svbcr";
	public static final Logger LOGGER = LogUtils.getLogger();

	public static Identifier of(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public SVBCR(IEventBus bus, ModContainer container) {
		ModSounds.init(bus);
		ModParticles.init(bus);
		ModStatusEffects.init(bus);
		ModFluids.init(bus);
		ModBlocks.init(bus);
		ModBlockEntityTypes.init(bus);
		ModItems.init(bus);
		ModScreenHandlers.init(bus);
		ModItemGroups.init(bus);
		ModEntities.init(bus);
		bus.addListener(ModPackets::register);
		bus.addListener(ModItemGroups::addCreative);
		bus.addListener(SVBCR::registerPackFinders);
	}

	@SubscribeEvent
	static void registerPackFinders(AddPackFindersEvent event) {
		event.addPackFinders(
			SVBCR.of("resourcepacks/reworks"),
			PackType.CLIENT_RESOURCES,
			Component.literal("SVB:CR: Vanilla Reworks"),
			PackSource.BUILT_IN,
			true,
			Pack.Position.TOP
		);
		event.addPackFinders(
			SVBCR.of("resourcepacks/bilinear"),
			PackType.CLIENT_RESOURCES,
			Component.literal("RubyDung Bilinear Filtering"),
			PackSource.BUILT_IN,
			true,
			Pack.Position.TOP
		);
	}
}
