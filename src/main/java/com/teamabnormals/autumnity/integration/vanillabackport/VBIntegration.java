package com.teamabnormals.autumnity.integration.vanillabackport;

import com.blackgear.vanillabackport.common.level.blocks.ShelfBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks.AutumnityProperties;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.Arrays;
import java.util.function.Supplier;

public class VBIntegration {
	public static final Supplier<Block> MAPLE_SHELF = () -> new ShelfBlock(AutumnityProperties.MAPLE.shelf());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntities.SHELF.get(), AutumnityBlocks.MAPLE_SHELF.get());
	}

	@SubscribeEvent(priority = EventPriority.LOW)
	public static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			addItemsBefore(event, ModBlocks.BAMBOO_SHELF.get().asItem(), AutumnityBlocks.MAPLE_SHELF);
		}
	}

	public static void tryInsertAfter(BuildCreativeModeTabContentsEvent event, ItemStack existingEntry, ItemStack newEntry, TabVisibility visibility) {
		if (tryInsert(event, existingEntry, newEntry, visibility)) {
			event.insertAfter(existingEntry, newEntry, visibility);
		}
	}

	public static void tryInsertBefore(BuildCreativeModeTabContentsEvent event, ItemStack existingEntry, ItemStack newEntry, TabVisibility visibility) {
		if (tryInsert(event, existingEntry, newEntry, visibility)) {
			event.insertBefore(existingEntry, newEntry, visibility);
		}
	}

	public static boolean tryInsert(BuildCreativeModeTabContentsEvent event, ItemStack existingEntry, ItemStack newEntry, TabVisibility visibility) {
		if (visibility == TabVisibility.PARENT_TAB_ONLY || visibility == TabVisibility.PARENT_AND_SEARCH_TABS) {
			if (!event.getParentEntries().contains(existingEntry) || event.getParentEntries().contains(newEntry)) {
				return false;
			}
		}
		if (visibility == TabVisibility.SEARCH_TAB_ONLY || visibility == TabVisibility.PARENT_AND_SEARCH_TABS) {
			return event.getSearchEntries().contains(existingEntry) && !event.getSearchEntries().contains(newEntry);
		}
		return true;
	}

	private static void addItemsBefore(BuildCreativeModeTabContentsEvent event, ItemLike before, ItemLike... items) {
		Arrays.stream(items).forEach(item -> tryInsertBefore(event, new ItemStack(before), new ItemStack(item), TabVisibility.PARENT_AND_SEARCH_TABS));
	}

	public static void addItemsAfter(BuildCreativeModeTabContentsEvent event, ItemLike after, ItemLike... items) {
		ItemStack currentAfter = new ItemStack(after);
		for (ItemLike item : items) {
			ItemStack itemStack = new ItemStack(item);
			tryInsertAfter(event, currentAfter, itemStack, TabVisibility.PARENT_AND_SEARCH_TABS);
			currentAfter = itemStack;
		}
	}
}
