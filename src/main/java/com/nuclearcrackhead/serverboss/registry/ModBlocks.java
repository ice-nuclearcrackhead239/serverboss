package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.block.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {

	public static void init(IEventBus bus) {
		REGISTRY.register(bus);
	}

	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(SVBCR.MOD_ID);

	public static final DeferredBlock<LiquidBlock> RADIOACTIVE = register("radioactive",
		properties -> new LiquidBlock(ModFluids.RADIOACTIVE_SOURCE.get(), properties),
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).emissiveRendering(ModBlocks::always).lightLevel(state -> 13)
	);

	public static final DeferredBlock<ExampleBlock> EXAMPLE_BLOCK = register("example_block", ExampleBlock::new,
		BlockBehaviour.Properties::of
	);

	public static final DeferredBlock<WasteBarrel> WASTEBARREL = register("wastebarrel", WasteBarrel::new,
		() -> BlockBehaviour.Properties.of().sound(SoundType.METAL)
	);

	public static final DeferredBlock<White> WHITE = register("white", White::new,
		() -> BlockBehaviour.Properties.of().emissiveRendering(ModBlocks::always).lightLevel(state -> 15).sound(SoundType.GLASS)
	);

	public static final DeferredBlock<Black> BLACK = register("black", Black::new,
		() -> BlockBehaviour.Properties.of().sound(SoundType.GLASS)
	);

	public static final DeferredBlock<Block> BLACK_WALLPAPER = register("black_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.black()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> NAVY_WALLPAPER = register("navy_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.blue()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> GREEN_WALLPAPER = register("green_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.green()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> CYAN_WALLPAPER = register("cyan_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.cyan()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> BROWN_WALLPAPER = register("brown_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.brown()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> PURPLE_WALLPAPER = register("purple_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.purple()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> PINK_WALLPAPER = register("pink_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pink()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> SILVER_WALLPAPER = register("silver_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.lightGray()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> ASH_WALLPAPER = register("ash_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.gray()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> ORANGE_WALLPAPER = register("orange_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.orange()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> YELLOW_WALLPAPER = register("yellow_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.yellow()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> WHITE_WALLPAPER = register("white_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> RED_WALLPAPER = register("red_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.red()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> BLUE_WALLPAPER = register("blue_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.lightBlue()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> MAGENTA_WALLPAPER = register("magenta_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.magenta()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> LIME_WALLPAPER = register("lime_wallpaper", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.lime()).sound(SoundType.NETHER_WOOD));
	public static final DeferredBlock<Block> FIREBLU = register("fireblu", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.blue()).sound(SoundType.NETHER_WOOD));

	public static final DeferredBlock<Agony> AGONY = register("agony", Agony::new,
		() -> BlockBehaviour.Properties.of().speedFactor(0.6F).jumpFactor(0.9F).emissiveRendering(ModBlocks::always).lightLevel(state -> 13).sound(SoundType.HONEY_BLOCK)
	);

	public static final DeferredBlock<Block> FLESH = register("flesh", Block::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK));
	public static final DeferredBlock<Block> FLESH_EYES = register("flesh_eyes", Block::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK));
	public static final DeferredBlock<Block> FLESH_HOLES = register("flesh_holes", Block::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK));
	public static final DeferredBlock<MeshBlock> FLESH_MESH = register("flesh_mesh", MeshBlock::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK).noOcclusion());
	public static final DeferredBlock<SpineBlock> FLESH_SPINE = register("flesh_spine", SpineBlock::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK));
	public static final DeferredBlock<Block> FLESH_GUTS = register("flesh_guts", Block::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK));
	public static final DeferredBlock<Block> FLESH_GUTS_ROTTEN = register("flesh_guts_rot", Block::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK));
	public static final DeferredBlock<SpineBlock> FLESH_TOOTH = register("flesh_tooth", SpineBlock::new, () -> BlockBehaviour.Properties.of().speedFactor(0.9F).jumpFactor(0.9F).sound(SoundType.HONEY_BLOCK));

	public static final DeferredBlock<Prop> FLESH_POLYP = registerBlock("flesh_polyp", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.HONEY_BLOCK).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<Prop> FLESH_PUSTULE = registerBlock("flesh_pustule", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.HONEY_BLOCK).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<Prop> FLESH_CAPILLARIES = registerBlock("flesh_capillaries", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.HONEY_BLOCK).noOcclusion().pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<Sludge> SLUDGE = register("sludge", Sludge::new,
		() -> BlockBehaviour.Properties.of().speedFactor(0.8F).jumpFactor(0.5F).friction(0.992F).sound(SoundType.HONEY_BLOCK).noOcclusion()
	);

	public static final DeferredBlock<ThinDoorBlock> DEMONIC_GATE = registerBlock("demonic_gate",
		properties -> new ThinDoorBlock(BlockSetType.IRON, properties),
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK).noOcclusion().pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<Block> LOAM = register("loam", Block::new, () -> BlockBehaviour.Properties.of().sound(SoundType.GRAVEL));
	public static final DeferredBlock<Block> SILT = register("silt", Block::new, () -> BlockBehaviour.Properties.of().sound(SoundType.SAND));
	public static final DeferredBlock<Block> RUST = register("rust", Block::new, () -> BlockBehaviour.Properties.of().sound(SoundType.SAND));
	public static final DeferredBlock<Block> BLOCK_TRASH = register("block_trash", Block::new, () -> BlockBehaviour.Properties.of().sound(SoundType.SUSPICIOUS_SAND));

	public static final DeferredBlock<Block> CHECKERED_OBSIDIAN = register("checkered_obsidian", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN));
	public static final DeferredBlock<Block> CHISELED_OBSIDIAN = register("chiseled_obsidian", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(CHECKERED_OBSIDIAN.get()));
	public static final DeferredBlock<Block> RIVERBRICKS = register("river_bricks", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BLACKSTONE_BRICKS));
	public static final DeferredBlock<Block> RIVERBRICKLETS = register("river_bricklets", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BLACKSTONE_BRICKS));
	public static final DeferredBlock<Block> RIVERLAMP = register("river_lamp", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BLACKSTONE).lightLevel(state -> 15));
	public static final DeferredBlock<Block> RIVERTILES = register("river_tiles", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BLACKSTONE));
	public static final DeferredBlock<Block> RIVEREYES = register("river_eyes", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE));
	public static final DeferredBlock<Block> DEMONIC_BOOKSHELF = register("demonic_bookshelf", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE));
	public static final DeferredBlock<Block> RIVERSTONE = register("river_stone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE));
	public static final DeferredBlock<LanternBlock> AGONY_LANTERN = register("agony_lantern", LanternBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN));
	public static final DeferredBlock<ChainBlock> NETHERITE_CHAIN = register("netherite_chain", ChainBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_CHAIN));

	public static final DeferredBlock<ChainBlock> ROPE = register("rope", ChainBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_CHAIN).sound(SoundType.WOOL));
	public static final DeferredBlock<ChainBlock> CABLE = register("cable", ChainBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_CHAIN).sound(SoundType.METAL));

	public static final DeferredBlock<Block> CHISELED_POLISHED_BLACKSTONE_EYES = register("chiseled_polished_blackstone_eyes", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE).lightLevel(state -> 8));
	public static final DeferredBlock<Block> POLISHED_BLACKSTONE_BRICKLETS = register("polished_blackstone_bricklets", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE));
	public static final DeferredBlock<Block> DEMONIC_POLISHED_CHISELED_BLACKSTONE = register("demonic_chiseled_polished_blackstone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE));
	public static final DeferredBlock<SpineBlock> POLISHED_BLACKSTONE_PILLAR = register("polished_blackstone_pillar", SpineBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE));
	public static final DeferredBlock<Block> SMOOTH_BLACKSTONE = register("smooth_blackstone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE));
	public static final DeferredBlock<SlabBlock> POLISHED_BLACKSTONE_BRICKLETS_SLAB = register("polished_blackstone_bricklets_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE));
	public static final DeferredBlock<StairBlock> POLISHED_BLACKSTONE_BRICKLETS_STAIRS = mojangStairsSuckMyBalls("polished_blackstone_bricklets_stairs", POLISHED_BLACKSTONE_BRICKLETS);

	public static final DeferredBlock<BouncePadBlock> BOUNCE_PAD = register("bounce_pad", BouncePadBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE).lightLevel(state -> 12));
	public static final DeferredBlock<Block> INDENTED_POLISHED_BLACKSTONE = register("indented_polished_blackstone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE));
	public static final DeferredBlock<SpeedPadBlock> SPEED_PAD = register("speed_pad", SpeedPadBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_POLISHED_BLACKSTONE).lightLevel(state -> 12));

	public static final DeferredBlock<TallRootsBlock> CRIMSON_STALKS = registerBlock("crimson_stalks", TallRootsBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS));
	public static final DeferredBlock<TallRootsBlock> WARPED_STALKS = registerBlock("warped_stalks", TallRootsBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_ROOTS));

	public static final DeferredBlock<Block> CHISELED_NETHERITE = register("chiseled_netherite", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK));
	public static final DeferredBlock<Block> POLISHED_NETHERITE = register("polished_netherite", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK));
	public static final DeferredBlock<Block> CRYSTALLINE_DIAMOND = register("crystalline_diamond", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK).sound(SoundType.GLASS));
	public static final DeferredBlock<Block> SKY_CRYSTALLINE_DIAMOND = register("sky_crystalline_diamond", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK).sound(SoundType.GLASS));
	public static final DeferredBlock<Block> CRYSTALLINE_VOIDSPRITE = register("crystalline_voidsprite", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK).sound(SoundType.GLASS));

	public static final DeferredBlock<TransparentBlock> CRYSTALLINE_GLASS = register("crystalline_glass", TransparentBlock::new,
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)
	);

	public static final DeferredBlock<Block> CRYSTALLINE_GLOWSTONE = register("crystalline_glowstone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK).sound(SoundType.GLASS).lightLevel(state -> 15));

	public static final DeferredBlock<Block> SMOOTH_IRON = register("smooth_iron", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
	public static final DeferredBlock<Block> TILED_IRON = register("tiled_iron", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
	public static final DeferredBlock<Block> CHECKERBOARD = register("checkerboard", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BRICKS));
	public static final DeferredBlock<Block> ASPHALT = register("asphalt", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE));

	public static final DeferredBlock<Block> MOSSY_STONE = register("mossy_stone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));

	public static final DeferredBlock<IronBarsBlock> NETHERITE_BARS = register("netherite_bars", IronBarsBlock::new, () -> BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(SoundType.NETHERITE_BLOCK).noOcclusion());
	public static final DeferredBlock<IronBarsBlock> COPPER_BARS = register("copper_bars", IronBarsBlock::new, () -> BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(SoundType.COPPER).noOcclusion());
	public static final DeferredBlock<IronBarsBlock> HAZARD_TAPE = register("hazard_tape", IronBarsBlock::new, () -> BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(SoundType.WET_GRASS).noOcclusion());

	public static final DeferredBlock<Block> ASH = register("ash", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND));

	public static final DeferredBlock<com.nuclearcrackhead.serverboss.content.block.PipeBlock> IRON_PIPE = register("iron_pipe", com.nuclearcrackhead.serverboss.content.block.PipeBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion().isRedstoneConductor((state, level, pos) -> false));
	public static final DeferredBlock<com.nuclearcrackhead.serverboss.content.block.PipeBlock> NETHERITE_PIPE = register("netherite_pipe", com.nuclearcrackhead.serverboss.content.block.PipeBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK).noOcclusion().isRedstoneConductor((state, level, pos) -> false));
	public static final DeferredBlock<com.nuclearcrackhead.serverboss.content.block.PipeBlock> COPPER_PIPE = register("copper_pipe", com.nuclearcrackhead.serverboss.content.block.PipeBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().unaffected()).noOcclusion().isRedstoneConductor((state, level, pos) -> false));
	public static final DeferredBlock<com.nuclearcrackhead.serverboss.content.block.PipeBlock> GLASS_PIPE = register("glass_pipe", com.nuclearcrackhead.serverboss.content.block.PipeBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().isRedstoneConductor((state, level, pos) -> false));
	public static final DeferredBlock<com.nuclearcrackhead.serverboss.content.block.PipeBlock> RADIOACTIVE_PIPE = register("radioactive_pipe", com.nuclearcrackhead.serverboss.content.block.PipeBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(WASTEBARREL.get()).noOcclusion().isRedstoneConductor((state, level, pos) -> false));

	public static final DeferredBlock<Block> CORRU = register("corru", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).lightLevel(state -> 10));
	public static final DeferredBlock<Block> PALE_CORRU = register("pale_corru", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).lightLevel(state -> 15));

	public static final DeferredBlock<BushBlock> BUTTERCUPS = register("buttercups", BushBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION));
	public static final DeferredBlock<BushBlock> OBSTERINE = register("obsterine", BushBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION));
	public static final DeferredBlock<BushBlock> AXTERIA = register("axteria", BushBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION));

	public static final DeferredBlock<BushBlock> ROSE = register("rose", BushBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY));

	public static final DeferredBlock<MeshBlock> IRON_GRATING = register("iron_grating", MeshBlock::new, () -> BlockBehaviour.Properties.of().sound(SoundType.METAL).noOcclusion());
	public static final DeferredBlock<MeshBlock> PORTAL_LEGACY = register("portal_legacy", MeshBlock::new, () -> BlockBehaviour.Properties.of().sound(SoundType.GLASS).noOcclusion().emissiveRendering(ModBlocks::always).lightLevel(state -> 15));

	public static final DeferredBlock<HalfTransparentBlock> ELECTRIC = register("electric", HalfTransparentBlock::new, () -> BlockBehaviour.Properties.of().sound(SoundType.GLASS).noOcclusion().emissiveRendering(ModBlocks::always).lightLevel(state -> 15));

	public static final DeferredBlock<IronBarsBlock> CORRUGATED_IRON = register("corrugated_iron", IronBarsBlock::new, () -> BlockBehaviour.Properties.of().sound(SoundType.METAL));

	public static final DeferredBlock<Block> SMOOTH_STONE_BRICKS = register("smooth_stone_bricks", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> SMOOTH_STONE_BRICKLETS = register("smooth_stone_bricklets", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> SMOOTH_STONE_TILES = register("smooth_stone_tiles", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> SMOOTH_STONE_QUADS = register("smooth_stone_quads", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> CRACKED_SMOOTH_STONE_BRICKS = register("cracked_smooth_stone_bricks", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> IRRADIATED_SMOOTH_STONE_BRICKS = register("irradiated_smooth_stone_bricks", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<SpineBlock> SMOOTH_STONE_PILLAR = register("smooth_stone_pillar", SpineBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> POLISHED_SMOOTH_STONE = register("polished_smooth_stone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> CHISELED_SMOOTH_STONE = register("chiseled_smooth_stone", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE));
	public static final DeferredBlock<Block> STONE_PATHWAY = register("stone_pathway", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));

	public static final DeferredBlock<Block> GEARBOX = register("gearbox", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
	public static final DeferredBlock<Block> MOTHERBOARD = register("motherboard", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
	public static final DeferredBlock<Block> CIRCUITS = register("circuits", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));

	public static final DeferredBlock<Block> LOPER_BRICKS = register("loper_bricks", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));

	public static final DeferredBlock<Block> B_DEV_ORANGE = register("b_dev_orange", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));
	public static final DeferredBlock<Block> B_DEV_ASH = register("b_dev_ash", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));
	public static final DeferredBlock<Block> B_DEV_WHITE = register("b_dev_white", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));
	public static final DeferredBlock<Block> B_DEV_CLEAR = register("b_dev_clear", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion());
	public static final DeferredBlock<Block> B_DEV_SKY = register("b_dev_sky", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).lightLevel(state -> 15));

	public static final DeferredBlock<Block> FLOWERING_MOSS = register("flowering_moss", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_BLOCK));

	public static final DeferredBlock<RotatedPillarBlock> OBSIDIAN_LIGHT_STRIP = register("obsidian_light", RotatedPillarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(CHECKERED_OBSIDIAN.get()).lightLevel(state -> 15));
	public static final DeferredBlock<TransparentBlock> AGONIZED_GLASS = register("agonized_glass", TransparentBlock::new,
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)
	);
	public static final DeferredBlock<ForcefieldBlock> FORCEFIELD = register("forcefield", ForcefieldBlock::new,
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).noOcclusion().isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false).requiresCorrectToolForDrops().strength(-1.0F, 3600000.0F).noLootTable()
	);

	public static final DeferredBlock<Block> PORTAL_GLASS_OPAQUE = register("portal_glass", Block::new, () -> BlockBehaviour.Properties.of().sound(SoundType.GLASS));
	public static final DeferredBlock<TransparentBlock> PORTAL_GLASS_TRANSPARENT = register("portal_glass_trans", TransparentBlock::new,
		() -> BlockBehaviour.Properties.ofFullCopy(PORTAL_GLASS_OPAQUE.get()).noOcclusion().isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)
	);

	public static final DeferredBlock<SpikeBlock> SPIKE_BLOCK = register("spike_block", SpikeBlock::new, () -> BlockBehaviour.Properties.of().sound(SoundType.METAL));

	public static final DeferredBlock<RoomBlock> ROOM_BLOCK = register("room_block", RoomBlock::new, () -> BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(-1.0F, 3600000.0F).noLootTable());

	public static final DeferredBlock<BarbedWire> BARBED_WIRE = register("barbed_wire", BarbedWire::new, () -> BlockBehaviour.Properties.of().noCollision());

	public static final DeferredBlock<Block> JELLY = register("jelly", Block::new,
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.HONEY_BLOCK).noOcclusion().isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)
	);

	public static final DeferredBlock<TransparentBlock> JELLY_TRANSLUCENT = register("jelly_translucent", TransparentBlock::new,
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.HONEY_BLOCK).noOcclusion().isValidSpawn((state, level, pos, type) -> false).isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)
	);

	public static final DeferredBlock<Block> VOID_LAMP = register("void_lamp", Block::new,
		() -> BlockBehaviour.Properties.of().emissiveRendering(ModBlocks::always).lightLevel(state -> 15).sound(SoundType.STONE)
	);

	public static final DeferredBlock<WaterSilk> WATER_SILK = registerBlock("water_silk", WaterSilk::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.COLOR_GREEN).instabreak().sound(SoundType.LILY_PAD).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<PropFloating> DRIFTWOOD = registerBlock("prop_driftwood", PropFloating::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.WOOD).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<PropFloating> TRASH = registerBlock("prop_trash", PropFloating::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.SUSPICIOUS_SAND).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<PropFloating> TRASH_SPREAD = registerBlock("prop_trash_spread", PropFloating::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.SUSPICIOUS_SAND).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<PropPuddle> PUDDLE = registerBlock("prop_puddle", PropPuddle::new,
		() -> BlockBehaviour.Properties.of().replaceable().mapColor(MapColor.NONE).instabreak().sound(ModSoundGroups.PUDDLE).noOcclusion().pushReaction(PushReaction.DESTROY).friction(0.98F).speedFactor(1.1F)
	);
	public static final DeferredBlock<Prop> GRAVEL_PATCH = registerBlock("prop_gravel_patch", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.GRAVEL).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<Prop> DUST = registerBlock("prop_dust", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.SAND).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<Prop> PEBBLES = registerBlock("prop_pebbles", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.STONE).noOcclusion().pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<Prop> WATER_LILY = registerBlock("water_lily", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.LILY_PAD).noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel(state -> 15)
	);

	public static final DeferredBlock<RdTreeBlock> RD_TREE = registerBlock("rd_tree",
		RdTreeBlock::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.GRASS).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<Block> RD_GRASS = register("rd_grass", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK));
	public static final DeferredBlock<Block> RD_ROCK = register("rd_rock", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE));

	public static final DeferredBlock<NetherRootsBlock> MYCELIA = registerBlock("mycelia", props -> new NetherRootsBlock(net.minecraft.tags.BlockTags.NYLIUM, props),
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.STEM).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<NetherRootsBlock> MYCELIAL_EYE = registerBlock("mycelial_eye", props -> new NetherRootsBlock(net.minecraft.tags.BlockTags.NYLIUM, props),
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.STEM).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<TallRootsBlock> MYCELIA_STALKS = registerBlock("mycelia_stalks", TallRootsBlock::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.STEM).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<NetherRootsBlock> MYCELIA_BLOOM = registerBlock("mycelia_bloom", props -> new NetherRootsBlock(net.minecraft.tags.BlockTags.NYLIUM, props),
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.STEM).noOcclusion().pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<Block> IRON_PLATING = register("iron_plating", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
	public static final DeferredBlock<SlabBlock> IRON_PLATING_SLAB = register("iron_plating_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
	public static final DeferredBlock<StairBlock> IRON_PLATING_STAIRS = mojangStairsSuckMyBalls("iron_plating_stairs", IRON_PLATING);
	public static final DeferredBlock<Block> CORRUGATED_IRON_BLOCK = register("corrugated_iron_block", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));

	public static final DeferredBlock<TransparentBlock> DARK_GLASS = register("dark_glass", TransparentBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS));

	public static final DeferredBlock<TransparentBlock> VOLUMETRIC_LIGHT = register("volumetric_light", TransparentBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(SoundType.AMETHYST));

	public static final DeferredBlock<InvertBlock> SHADER_INVERT = registerBlock("shader_invert", InvertBlock::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.GLASS).noOcclusion().pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<SpaceBlock> SHADER_SPACE = registerBlock("shader_space", SpaceBlock::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(SoundType.GLASS).noOcclusion().pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<LargeTorchBlock> LARGE_TORCH = registerBlock("large_torch",
		properties -> new LargeTorchBlock(ParticleTypes.FLAME, properties),
		() -> BlockBehaviour.Properties.of().noCollision().instabreak().lightLevel(state -> 15).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<TorchBlock> HUB_TORCH = registerBlock("hub_torch",
		properties -> new TorchBlock(ModParticles.HUB_FLAME.get(), properties),
		() -> BlockBehaviour.Properties.of().noCollision().instabreak().lightLevel(state -> 15).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)
	);
	public static final DeferredBlock<WallTorchBlock> HUB_WALL_TORCH = registerBlock("hub_wall_torch",
		properties -> new WallTorchBlock(ModParticles.HUB_FLAME.get(), properties),
		() -> BlockBehaviour.Properties.of().noCollision().instabreak().lightLevel(state -> 15).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<Block> HUB_BRICKS_1 = register("hub_bricks_1", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
	public static final DeferredBlock<Block> HUB_BRICKS_2 = register("hub_bricks_2", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
	public static final DeferredBlock<Block> HUB_BRICKS_3 = register("hub_bricks_3", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
	public static final DeferredBlock<Block> HUB_BRICKS_4 = register("hub_bricks_4", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS));
	public static final DeferredBlock<Block> HUB_TILES = register("hub_tiles", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK));
	public static final DeferredBlock<Block> HUB_TILE_YELLOW = register("hub_tile_yellow", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK));
	public static final DeferredBlock<Block> HUB_TILE_BLUE = register("hub_tile_blue", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK));
	public static final DeferredBlock<TransparentBlock> HUB_GLASS = register("hub_glass", TransparentBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS));

	public static final DeferredBlock<Block> HAZARD_MARKER = register("hazard_marker", Block::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK));
	public static final DeferredBlock<SlabBlock> HAZARD_MARKER_SLAB = register("hazard_marker_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK));
	public static final DeferredBlock<StairBlock> HAZARD_MARKER_STAIRS = mojangStairsSuckMyBalls("hazard_marker_stairs", HAZARD_MARKER);

	public static final DeferredBlock<Prop> GLOWING_MUSHROOMS = registerBlock("glowing_mushrooms", Prop::new,
		() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.COLOR_LIGHT_GREEN).instabreak().noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel(state -> 13)
	);
	public static final DeferredBlock<Block> GLOWING_MUSHROOM_BLOCK = register("glowing_mushroom_block", Block::new,
		() -> BlockBehaviour.Properties.of().emissiveRendering(ModBlocks::always).lightLevel(state -> 15).sound(SoundType.STEM)
	);
	public static final DeferredBlock<Block> GLOWING_MUSHROOM_STEM = register("glowing_mushroom_stem", Block::new,
		() -> BlockBehaviour.Properties.of().emissiveRendering(ModBlocks::always).lightLevel(state -> 12).sound(SoundType.STEM)
	);

	public static final DeferredBlock<LadderBlock> METAL_LADDER = register("metal_ladder", LadderBlock::new,
		() -> BlockBehaviour.Properties.of().isRedstoneConductor((state, level, pos) -> false).strength(0.4F).sound(ModSoundGroups.METAL_LADDER).noOcclusion().pushReaction(PushReaction.DESTROY)
	);

	public static final DeferredBlock<StairBlock> SMOOTH_STONE_STAIRS = register("smooth_stone_stairs",
		properties -> new StairBlock(Blocks.SMOOTH_STONE.defaultBlockState(), properties),
		() -> BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE)
	);

	public static final DeferredBlock<BlackstonePedestal> BLACKSTONE_PEDESTAL = register("blackstone_pedestal", BlackstonePedestal::new, () -> BlockBehaviour.Properties.of().sound(SoundType.STONE));

	public static final DeferredBlock<PropFacing> FUMO_HEAPONS = fumo("fumo_heapons");
	public static final DeferredBlock<PropFacing> FUMO_SOUMEH = fumo("fumo_soumeh");
	public static final DeferredBlock<PropFacing> FUMO_ICE = fumo("fumo_ice");
	public static final DeferredBlock<PropFacing> FUMO_JOSE = fumo("fumo_jose");
	public static final DeferredBlock<PropFacing> FUMO_OBI = fumo("fumo_obi");
	public static final DeferredBlock<PropFacing> FUMO_AVARITA = fumo("fumo_avarita");
	public static final DeferredBlock<PropFacing> FUMO_DERZOX = fumo("fumo_derzox");
	public static final DeferredBlock<PropFacing> FUMO_MIKII = fumo("fumo_mikii");
	public static final DeferredBlock<PropFacing> FUMO_RIKA = fumo("fumo_rika");
	public static final DeferredBlock<PropFacing> FUMO_TOBI = fumo("fumo_tobi");
	public static final DeferredBlock<PropFacing> FUMO_KAORI = fumo("fumo_kaori");
	public static final DeferredBlock<PropFacing> FUMO_SPEEDER = fumo("fumo_speeder");
	public static final DeferredBlock<PropFacing> FUMO_BERYL = fumo("fumo_beryl");
	public static final DeferredBlock<PropFacing> FUMO_ISM = fumo("fumo_ism");
	public static final DeferredBlock<PropFacing> FUMO_ILYA = fumo("fumo_ilya");

	public static final DeferredBlock<VineBlock> CRIMSON_VEINS = register("crimson_veins", VineBlock::new, () -> BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).replaceable().noCollision().randomTicks().strength(0.2F).sound(SoundType.VINE).ignitedByLava().pushReaction(PushReaction.DESTROY));
	public static final DeferredBlock<VineBlock> WARPED_WIREFRAME = register("warped_wireframe", VineBlock::new, () -> BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).replaceable().noCollision().randomTicks().strength(0.2F).sound(SoundType.VINE).ignitedByLava().pushReaction(PushReaction.DESTROY));

	private static DeferredBlock<PropFacing> fumo(String name) {
		return register(name, PropFacing::new,
			() -> BlockBehaviour.Properties.of().replaceable().noCollision().mapColor(MapColor.NONE).instabreak().sound(ModSoundGroups.FUMO).noOcclusion().pushReaction(PushReaction.DESTROY)
		);
	}

	public static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, ? extends T> function, Supplier<BlockBehaviour.Properties> properties) {
		DeferredBlock<T> result = REGISTRY.registerBlock(name, function, properties);
		ModItems.ITEMS.registerSimpleBlockItem(result);
		return result;
	}

	public static DeferredBlock<StairBlock> mojangStairsSuckMyBalls(String name, DeferredBlock<? extends Block> base) {
		return register(name,
			properties -> new StairBlock(base.get().defaultBlockState(), properties),
			() -> BlockBehaviour.Properties.ofFullCopy(base.get())
		);
	}

	public static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends T> function, Supplier<BlockBehaviour.Properties> properties) {
		return REGISTRY.registerBlock(name, function, properties);
	}

	protected static boolean always(BlockState state) {
		return true;
	}

	protected static boolean never(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos) {
		return false;
	}
}
