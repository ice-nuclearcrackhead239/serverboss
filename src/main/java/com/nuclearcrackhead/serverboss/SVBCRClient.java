package com.nuclearcrackhead.serverboss;

import com.nuclearcrackhead.serverboss.content.block.BlackstonePedestalEntityRenderer;
import com.nuclearcrackhead.serverboss.content.block.InvertBlockEntityRenderer;
import com.nuclearcrackhead.serverboss.content.block.RdTreeEntityRenderer;
import com.nuclearcrackhead.serverboss.content.block.SpaceBlockEntityRenderer;
import com.nuclearcrackhead.serverboss.content.particle.BounceParticle;
import com.nuclearcrackhead.serverboss.content.particle.SoaringParticle;
import com.nuclearcrackhead.serverboss.content.screen.RoomBlockScreen;
import com.nuclearcrackhead.serverboss.content.entity.BasicBulletRenderer;
import com.nuclearcrackhead.serverboss.registry.ModBlockEntityTypes;
import com.nuclearcrackhead.serverboss.registry.ModEntities;
import com.nuclearcrackhead.serverboss.registry.ModBlocks;
import com.nuclearcrackhead.serverboss.registry.ModFluids;
import com.nuclearcrackhead.serverboss.registry.ModParticles;
import com.nuclearcrackhead.serverboss.registry.ModScreenHandlers;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.SoulParticle;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.blockentity.BlockEntityWithBoundingBoxRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSources;

import java.awt.Color;
import java.util.List;

@Mod(value = SVBCR.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = SVBCR.MOD_ID, value = Dist.CLIENT)
public class SVBCRClient {

	@SubscribeEvent
	static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ModBlockEntityTypes.BLACKSTONE_PEDESTAL.get(), BlackstonePedestalEntityRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntityTypes.RD_TREE.get(), RdTreeEntityRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntityTypes.SPACE_BLOCK_ENTITY.get(), SpaceBlockEntityRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntityTypes.INVERT_BLOCK_ENTITY.get(), InvertBlockEntityRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntityTypes.ROOM_BLOCK.get(), context -> new BlockEntityWithBoundingBoxRenderer());

		event.registerEntityRenderer(ModEntities.BASIC_BULLET_TYPE.get(), BasicBulletRenderer::new);
	}

	@SubscribeEvent
	static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(RdTreeEntityRenderer.LAYER, RdTreeEntityRenderer::getLayerDefinition);
		event.registerLayerDefinition(SpaceBlockEntityRenderer.LAYER, SpaceBlockEntityRenderer::getLayerDefinition);
		event.registerLayerDefinition(InvertBlockEntityRenderer.LAYER, InvertBlockEntityRenderer::getLayerDefinition);
		event.registerLayerDefinition(BasicBulletRenderer.LAYER, BasicBulletRenderer::createBodyLayer);
	}

	@SubscribeEvent
	static void registerScreens(RegisterMenuScreensEvent event) {
		event.register(ModScreenHandlers.ROOM_BLOCK_SCREEN_HANDLER.get(), RoomBlockScreen::new);
	}

	@SubscribeEvent
	static void registerParticleProviders(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(ModParticles.AGONY_SOUL.get(), SoulParticle.Provider::new);
		event.registerSpriteSet(ModParticles.HUB_FLAME.get(), FlameParticle.Provider::new);
		event.registerSpriteSet(ModParticles.SOARING.get(), SoaringParticle.Provider::new);
		event.registerSpriteSet(ModParticles.BOUNCE.get(), BounceParticle.Provider::new);
		event.registerSpriteSet(ModParticles.SPEED_BLAST.get(), BounceParticle.Provider::new);
	}

	@SubscribeEvent
	static void registerFluidModels(RegisterFluidModelsEvent event) {
		event.register(new FluidModel.Unbaked(
			new Material(SVBCR.of("block/radioactive_still")),
			new Material(SVBCR.of("block/radioactive_flowing")),
			null,
			FluidTintSources.constant(0xFFFFFF)
		), ModFluids.RADIOACTIVE_SOURCE, ModFluids.RADIOACTIVE_FLOWING);
	}

	@SubscribeEvent
	static void registerBlockColors(RegisterColorHandlersEvent.BlockTintSources event) {
		event.register(List.of(BlockTintSources.grass()), ModBlocks.WATER_SILK.get(), ModBlocks.ROSE.get());
		event.register(List.of(BlockTintSources.water()), ModBlocks.PUDDLE.get());
		event.register(List.of(rdTint()), ModBlocks.RD_GRASS.get(), ModBlocks.RD_ROCK.get());
	}

	private static BlockTintSource rdTint() {
		return new BlockTintSource() {
			@Override
			public int color(BlockState state) {
				return 0xFFFFFF;
			}

			@Override
			public int colorInWorld(BlockState state, net.minecraft.client.renderer.block.BlockAndTintGetter level, BlockPos pos) {
				if (level == null || pos == null) return 0xFFFFFF;
				float hue = (float) (pos.getY() * 939 ^ (int) (pos.getX() * Math.E * 219) ^ (int) (pos.getZ() * Math.PI * 537)) / 77 % 1.0f;
				return Color.getHSBColor(hue, 0.2f, 1.0f).getRGB() & 0xFFFFFF;
			}
		};
	}
}
