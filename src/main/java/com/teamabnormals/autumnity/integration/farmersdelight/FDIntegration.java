package com.teamabnormals.autumnity.integration.farmersdelight;

import com.teamabnormals.autumnity.core.registry.AutumnityBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks.AutumnityProperties;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

import java.util.function.Supplier;

public class FDIntegration {
	public static final Supplier<Block> MAPLE_CABINET = () -> new CabinetBlock(AutumnityProperties.MAPLE.chest());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntityTypes.CABINET.get(), AutumnityBlocks.MAPLE_CABINET.get());
	}
}
