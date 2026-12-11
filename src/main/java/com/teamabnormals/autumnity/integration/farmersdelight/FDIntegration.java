package com.teamabnormals.autumnity.integration.farmersdelight;

import com.teamabnormals.autumnity.core.other.AutumnityConstants;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks.AutumnityProperties;
import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.Supplier;

import static net.minecraft.world.item.crafting.Ingredient.of;

public class FDIntegration {
	public static final Supplier<Block> MAPLE_CABINET = () -> new CabinetBlock(AutumnityProperties.MAPLE.chest());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntityTypes.CABINET.get(), AutumnityBlocks.MAPLE_CABINET.get());
	}

	public static void setupTabEditors() {
		CreativeModeTabContentsPopulator.mod(AutumnityConstants.FARMERS_DELIGHT)
				.tab(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(AutumnityConstants.FARMERS_DELIGHT, AutumnityConstants.FARMERS_DELIGHT)))
				.addItemsBefore(of(ModItems.BAMBOO_CABINET.get()), AutumnityBlocks.MAPLE_CABINET);
	}
}
