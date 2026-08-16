package com.nuclearcrackhead.serverboss.registry;

import com.nuclearcrackhead.serverboss.SVBCR;
import com.nuclearcrackhead.serverboss.content.item.dev.ForcefieldBellItem;
import com.nuclearcrackhead.serverboss.content.item.dev.WrenchItem;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PlaceOnWaterBlockItem;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

	public static void init(IEventBus bus) {
		ITEMS.register(bus);
	}

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SVBCR.MOD_ID);

	public static final DeferredItem<BucketItem> RADIOACTIVE_BUCKET = ITEMS.registerItem("radioactive_bucket",
		props -> new BucketItem(ModFluids.RADIOACTIVE_SOURCE.get(), props),
		props -> props.craftRemainder(Items.BUCKET).stacksTo(1)
	);

	public static final DeferredItem<PlaceOnWaterBlockItem> WATER_SILK = ITEMS.registerItem("water_silk",
		props -> new PlaceOnWaterBlockItem(ModBlocks.WATER_SILK.get(), props)
	);

	public static final DeferredItem<DoubleHighBlockItem> CRIMSON_STALKS = ITEMS.registerItem("crimson_stalks",
		props -> new DoubleHighBlockItem(ModBlocks.CRIMSON_STALKS.get(), props)
	);

	public static final DeferredItem<DoubleHighBlockItem> WARPED_STALKS = ITEMS.registerItem("warped_stalks",
		props -> new DoubleHighBlockItem(ModBlocks.WARPED_STALKS.get(), props)
	);

	public static final DeferredItem<DoubleHighBlockItem> DEMONIC_GATE = ITEMS.registerItem("demonic_gate",
		props -> new DoubleHighBlockItem(ModBlocks.DEMONIC_GATE.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_RD_TREE = ITEMS.registerItem("prop_rd_tree",
		props -> new BlockItem(ModBlocks.RD_TREE.get(), props)
	);

	public static final DeferredItem<BlockItem> SHADER_SPACE = ITEMS.registerItem("shader_space",
		props -> new BlockItem(ModBlocks.SHADER_SPACE.get(), props)
	);

	public static final DeferredItem<BlockItem> SHADER_INVERT = ITEMS.registerItem("shader_invert",
		props -> new BlockItem(ModBlocks.SHADER_INVERT.get(), props)
	);

	public static final DeferredItem<BlockItem> RD_TREE = ITEMS.registerItem("rd_tree",
		props -> new BlockItem(ModBlocks.RD_TREE.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_TRASH = ITEMS.registerItem("prop_trash",
		props -> new BlockItem(ModBlocks.TRASH.get(), props)
	);

	public static final DeferredItem<BlockItem> LARGE_TORCH = ITEMS.registerItem("large_torch",
		props -> new BlockItem(ModBlocks.LARGE_TORCH.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_TRASH_SPREAD = ITEMS.registerItem("prop_trash_spread",
		props -> new BlockItem(ModBlocks.TRASH_SPREAD.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_DRIFTWOOD = ITEMS.registerItem("prop_driftwood",
		props -> new BlockItem(ModBlocks.DRIFTWOOD.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_DUST = ITEMS.registerItem("prop_dust",
		props -> new BlockItem(ModBlocks.DUST.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_PUDDLE = ITEMS.registerItem("prop_puddle",
		props -> new BlockItem(ModBlocks.PUDDLE.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_GRAVEL_PATCH = ITEMS.registerItem("prop_gravel_patch",
		props -> new BlockItem(ModBlocks.GRAVEL_PATCH.get(), props)
	);

	public static final DeferredItem<BlockItem> PROP_PEBBLES = ITEMS.registerItem("prop_pebbles",
		props -> new BlockItem(ModBlocks.PEBBLES.get(), props)
	);

	public static final DeferredItem<StandingAndWallBlockItem> HUB_TORCH = ITEMS.registerItem("hub_torch",
		props -> new StandingAndWallBlockItem(ModBlocks.HUB_TORCH.get(), ModBlocks.HUB_WALL_TORCH.get(), Direction.DOWN, props)
	);

	public static final DeferredItem<BlockItem> GLOWING_MUSHROOMS = ITEMS.registerItem("glowing_mushrooms",
		props -> new BlockItem(ModBlocks.GLOWING_MUSHROOMS.get(), props)
	);

	public static final DeferredItem<PlaceOnWaterBlockItem> WATER_LILY = ITEMS.registerItem("water_lily",
		props -> new PlaceOnWaterBlockItem(ModBlocks.WATER_LILY.get(), props)
	);

	public static final DeferredItem<BlockItem> FLESH_POLYP = ITEMS.registerItem("flesh_polyp",
		props -> new BlockItem(ModBlocks.FLESH_POLYP.get(), props)
	);

	public static final DeferredItem<BlockItem> FLESH_PUSTULE = ITEMS.registerItem("flesh_pustule",
		props -> new BlockItem(ModBlocks.FLESH_PUSTULE.get(), props)
	);

	public static final DeferredItem<BlockItem> FLESH_CAPILLARIES = ITEMS.registerItem("flesh_capillaries",
		props -> new BlockItem(ModBlocks.FLESH_CAPILLARIES.get(), props)
	);

	public static final DeferredItem<BlockItem> MYCELIA = ITEMS.registerItem("mycelia",
		props -> new BlockItem(ModBlocks.MYCELIA.get(), props)
	);

	public static final DeferredItem<BlockItem> MYCELIAL_EYE = ITEMS.registerItem("mycelial_eye",
		props -> new BlockItem(ModBlocks.MYCELIAL_EYE.get(), props)
	);

	public static final DeferredItem<BlockItem> MYCELIA_BLOOM = ITEMS.registerItem("mycelia_bloom",
		props -> new BlockItem(ModBlocks.MYCELIA_BLOOM.get(), props)
	);

	public static final DeferredItem<BlockItem> MYCELIA_STALKS = ITEMS.registerItem("mycelia_stalks",
		props -> new BlockItem(ModBlocks.MYCELIA_STALKS.get(), props)
	);

	public static final DeferredItem<WrenchItem> DEV_WRENCH = ITEMS.registerItem("wrench", WrenchItem::new, props -> props.stacksTo(1));

	public static final DeferredItem<ForcefieldBellItem> DEV_FORCEFIELD_BELL = ITEMS.registerItem("forcefield_bell", ForcefieldBellItem::new, props -> props.stacksTo(1).useCooldown(2.0F));
}
