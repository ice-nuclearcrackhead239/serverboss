package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModItemGroups {

	public static void init(IEventBus bus) {
		TABS.register(bus);
	}

	public static final DeferredRegister<CreativeModeTab> TABS =
		DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SVBCR.MOD_ID);

	public static final Supplier<CreativeModeTab> SVBCR_GROUP_FUNCBLOCKS = TABS.register("funcblocks",
		() -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.svbcr.functional_blocks"))
			.icon(() -> new ItemStack(ModBlocks.AGONY.get()))
			.displayItems((parameters, output) -> add(output,
				ModBlocks.AGONY.get(),
				ModBlocks.SLUDGE.get(),
				ModBlocks.SPIKE_BLOCK.get(),
				ModBlocks.FORCEFIELD.get(),
				ModBlocks.SPEED_PAD.get(),
				ModBlocks.BOUNCE_PAD.get()
			))
			.build()
	);

	public static final Supplier<CreativeModeTab> SVBCR_GROUP_DECOBLOCKS = TABS.register("decoblocks",
		() -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.svbcr.decorational_blocks"))
			.icon(() -> new ItemStack(ModBlocks.EXAMPLE_BLOCK.get()))
			.displayItems((parameters, output) -> add(output,
				ModBlocks.ASPHALT.get(),
				ModBlocks.LOAM.get(),
				ModBlocks.SILT.get(),
				ModBlocks.ROPE.get(),
				ModItems.LARGE_TORCH.get(),
				ModBlocks.BUTTERCUPS.get(),
				ModBlocks.OBSTERINE.get(),
				ModBlocks.AXTERIA.get(),
				ModBlocks.ROSE.get(),
				ModBlocks.FLOWERING_MOSS.get(),
				ModItems.WATER_SILK.get(),
				ModItems.PROP_DRIFTWOOD.get(),
				ModItems.PROP_PUDDLE.get(),
				ModItems.PROP_DUST.get(),
				ModItems.PROP_GRAVEL_PATCH.get(),
				ModItems.PROP_TRASH.get(),
				ModItems.PROP_TRASH_SPREAD.get(),
				ModItems.PROP_PEBBLES.get(),
				ModBlocks.MOSSY_STONE.get(),
				ModBlocks.LOPER_BRICKS.get(),
				ModBlocks.B_DEV_ORANGE.get(),
				ModBlocks.B_DEV_ASH.get(),
				ModBlocks.B_DEV_WHITE.get(),
				ModBlocks.B_DEV_CLEAR.get(),
				ModBlocks.B_DEV_SKY.get(),
				ModBlocks.CHECKERBOARD.get(),
				ModItems.GLOWING_MUSHROOMS.get(),
				ModBlocks.GLOWING_MUSHROOM_BLOCK.get(),
				ModBlocks.GLOWING_MUSHROOM_STEM.get(),
				ModItems.MYCELIA.get(),
				ModItems.MYCELIA_BLOOM.get(),
				ModItems.MYCELIA_STALKS.get(),
				ModItems.MYCELIAL_EYE.get(),
				ModBlocks.BLOCK_TRASH.get(),
				ModBlocks.RUST.get(),
				ModBlocks.WASTEBARREL.get(),
				ModBlocks.RADIOACTIVE_PIPE.get(),
				ModBlocks.HAZARD_MARKER.get(),
				ModBlocks.HAZARD_MARKER_SLAB.get(),
				ModBlocks.HAZARD_MARKER_STAIRS.get(),
				ModBlocks.HAZARD_TAPE.get(),
				ModBlocks.METAL_LADDER.get(),
				ModBlocks.IRON_PLATING.get(),
				ModBlocks.IRON_PLATING_SLAB.get(),
				ModBlocks.IRON_PLATING_STAIRS.get(),
				ModBlocks.IRON_GRATING.get(),
				ModBlocks.IRON_PIPE.get(),
				ModBlocks.COPPER_PIPE.get(),
				ModBlocks.COPPER_BARS.get(),
				ModBlocks.GLASS_PIPE.get(),
				ModBlocks.GEARBOX.get(),
				ModBlocks.MOTHERBOARD.get(),
				ModBlocks.CIRCUITS.get(),
				ModBlocks.CABLE.get(),
				ModBlocks.CORRUGATED_IRON.get(),
				ModBlocks.CORRUGATED_IRON_BLOCK.get(),
				ModBlocks.SMOOTH_IRON.get(),
				ModBlocks.TILED_IRON.get(),
				ModBlocks.BARBED_WIRE.get(),
				ModBlocks.WHITE.get(),
				ModBlocks.BLACK.get(),
				ModBlocks.PORTAL_LEGACY.get(),
				ModBlocks.CRYSTALLINE_DIAMOND.get(),
				ModBlocks.SKY_CRYSTALLINE_DIAMOND.get(),
				ModBlocks.CRYSTALLINE_GLOWSTONE.get(),
				ModBlocks.CRYSTALLINE_GLASS.get(),
				ModBlocks.CRYSTALLINE_VOIDSPRITE.get(),
				ModBlocks.CHECKERED_OBSIDIAN.get(),
				ModBlocks.CHISELED_OBSIDIAN.get(),
				ModBlocks.OBSIDIAN_LIGHT_STRIP.get(),
				ModBlocks.PORTAL_GLASS_OPAQUE.get(),
				ModBlocks.PORTAL_GLASS_TRANSPARENT.get(),
				ModBlocks.JELLY.get(),
				ModBlocks.JELLY_TRANSLUCENT.get(),
				ModBlocks.DARK_GLASS.get(),
				ModBlocks.VOID_LAMP.get(),
				ModBlocks.SMOOTH_STONE_STAIRS.get(),
				ModBlocks.SMOOTH_STONE_BRICKS.get(),
				ModBlocks.SMOOTH_STONE_BRICKLETS.get(),
				ModBlocks.IRRADIATED_SMOOTH_STONE_BRICKS.get(),
				ModBlocks.CRACKED_SMOOTH_STONE_BRICKS.get(),
				ModBlocks.SMOOTH_STONE_TILES.get(),
				ModBlocks.SMOOTH_STONE_QUADS.get(),
				ModBlocks.POLISHED_SMOOTH_STONE.get(),
				ModBlocks.SMOOTH_STONE_PILLAR.get(),
				ModBlocks.CHISELED_SMOOTH_STONE.get(),
				ModBlocks.STONE_PATHWAY.get(),
				ModBlocks.ASH.get(),
				ModBlocks.RIVERTILES.get(),
				ModBlocks.RIVEREYES.get(),
				ModBlocks.RIVERLAMP.get(),
				ModBlocks.RIVERBRICKS.get(),
				ModBlocks.RIVERBRICKLETS.get(),
				ModBlocks.RIVERSTONE.get(),
				ModBlocks.AGONY_LANTERN.get(),
				ModBlocks.NETHERITE_CHAIN.get(),
				ModBlocks.SMOOTH_BLACKSTONE.get(),
				ModBlocks.CHISELED_POLISHED_BLACKSTONE_EYES.get(),
				ModBlocks.POLISHED_BLACKSTONE_BRICKLETS.get(),
				ModBlocks.POLISHED_BLACKSTONE_BRICKLETS_SLAB.get(),
				ModBlocks.POLISHED_BLACKSTONE_BRICKLETS_STAIRS.get(),
				ModBlocks.POLISHED_BLACKSTONE_PILLAR.get(),
				ModBlocks.INDENTED_POLISHED_BLACKSTONE.get(),
				ModBlocks.DEMONIC_BOOKSHELF.get(),
				ModBlocks.DEMONIC_POLISHED_CHISELED_BLACKSTONE.get(),
				ModItems.DEMONIC_GATE.get(),
				ModBlocks.BLACKSTONE_PEDESTAL.get(),
				ModBlocks.AGONIZED_GLASS.get(),
				ModBlocks.CHISELED_NETHERITE.get(),
				ModBlocks.POLISHED_NETHERITE.get(),
				ModBlocks.NETHERITE_PIPE.get(),
				ModBlocks.NETHERITE_BARS.get(),
				ModItems.CRIMSON_STALKS.get(),
				ModBlocks.CRIMSON_VEINS.get(),
				ModItems.WARPED_STALKS.get(),
				ModBlocks.WARPED_WIREFRAME.get(),
				ModBlocks.FLESH.get(),
				ModBlocks.FLESH_EYES.get(),
				ModBlocks.FLESH_GUTS.get(),
				ModBlocks.FLESH_GUTS_ROTTEN.get(),
				ModBlocks.FLESH_HOLES.get(),
				ModBlocks.FLESH_MESH.get(),
				ModBlocks.FLESH_SPINE.get(),
				ModBlocks.FLESH_TOOTH.get(),
				ModItems.FLESH_POLYP.get(),
				ModItems.FLESH_PUSTULE.get(),
				ModItems.FLESH_CAPILLARIES.get(),
				ModBlocks.WHITE_WALLPAPER.get(),
				ModBlocks.SILVER_WALLPAPER.get(),
				ModBlocks.ASH_WALLPAPER.get(),
				ModBlocks.BLACK_WALLPAPER.get(),
				ModBlocks.BROWN_WALLPAPER.get(),
				ModBlocks.RED_WALLPAPER.get(),
				ModBlocks.ORANGE_WALLPAPER.get(),
				ModBlocks.YELLOW_WALLPAPER.get(),
				ModBlocks.LIME_WALLPAPER.get(),
				ModBlocks.GREEN_WALLPAPER.get(),
				ModBlocks.CYAN_WALLPAPER.get(),
				ModBlocks.BLUE_WALLPAPER.get(),
				ModBlocks.NAVY_WALLPAPER.get(),
				ModBlocks.PURPLE_WALLPAPER.get(),
				ModBlocks.MAGENTA_WALLPAPER.get(),
				ModBlocks.PINK_WALLPAPER.get(),
				ModBlocks.FIREBLU.get(),
				ModBlocks.CORRU.get(),
				ModBlocks.PALE_CORRU.get(),
				ModItems.WATER_LILY.get(),
				ModBlocks.HUB_BRICKS_4.get(),
				ModBlocks.HUB_BRICKS_3.get(),
				ModBlocks.HUB_BRICKS_2.get(),
				ModBlocks.HUB_BRICKS_1.get(),
				ModBlocks.HUB_TILES.get(),
				ModBlocks.HUB_TILE_YELLOW.get(),
				ModBlocks.HUB_TILE_BLUE.get(),
				ModBlocks.HUB_GLASS.get(),
				ModItems.HUB_TORCH.get(),
				ModBlocks.RD_GRASS.get(),
				ModBlocks.RD_ROCK.get(),
				ModItems.RD_TREE.get(),
				ModItems.SHADER_SPACE.get(),
				ModItems.SHADER_INVERT.get(),
				ModBlocks.VOLUMETRIC_LIGHT.get(),
				ModBlocks.EXAMPLE_BLOCK.get()
			))
			.build()
	);

	public static final Supplier<CreativeModeTab> SVBCR_GROUP_DEVTOOLS = TABS.register("devtools",
		() -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.svbcr.devtools"))
			.icon(() -> new ItemStack(Items.DEBUG_STICK))
			.displayItems((parameters, output) -> add(output, ModItems.DEV_FORCEFIELD_BELL.get()))
			.build()
	);

	public static final Supplier<CreativeModeTab> SVBCR_FUMOS = TABS.register("fumos",
		() -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.svbcr.fumos"))
			.icon(() -> new ItemStack(ModBlocks.FUMO_ICE.get()))
			.displayItems((parameters, output) -> add(output,
				ModBlocks.FUMO_ISM.get(),
				ModBlocks.FUMO_RIKA.get(),
				ModBlocks.FUMO_SPEEDER.get(),
				ModBlocks.FUMO_ILYA.get(),
				ModBlocks.FUMO_BERYL.get(),
				ModBlocks.FUMO_TOBI.get(),
				ModBlocks.FUMO_HEAPONS.get(),
				ModBlocks.FUMO_SOUMEH.get(),
				ModBlocks.FUMO_ICE.get(),
				ModBlocks.FUMO_JOSE.get(),
				ModBlocks.FUMO_OBI.get(),
				ModBlocks.FUMO_AVARITA.get(),
				ModBlocks.FUMO_DERZOX.get(),
				ModBlocks.FUMO_MIKII.get(),
				ModBlocks.FUMO_KAORI.get()
			))
			.build()
	);

	private static void add(CreativeModeTab.Output output, ItemLike... items) {
		for (ItemLike item : items) {
			output.accept(item);
		}
	}

	public static void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			event.accept(ModBlocks.EXAMPLE_BLOCK.get());
			event.accept(ModBlocks.AGONY.get());
		}
		if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			event.accept(ModBlocks.SPIKE_BLOCK.get());
		}
		if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			event.accept(ModBlocks.WASTEBARREL.get());
			event.accept(ModBlocks.SLUDGE.get());
			event.accept(ModItems.WATER_SILK.get());
			event.accept(ModItems.RADIOACTIVE_BUCKET.get());
		}
	}
}
