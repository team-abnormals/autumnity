package com.teamabnormals.autumnity.core.other;

import com.teamabnormals.autumnity.core.Autumnity;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityItems;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.function.Supplier;

public class AutumnityEnums {
	public static final EnumProxy<Boat.Type> MAPLE_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> AutumnityBlocks.MAPLE_PLANKS.get(),
			Autumnity.MOD_ID + ":maple",
			(Supplier<Item>) () -> AutumnityItems.MAPLE_BOAT.get(),
			(Supplier<Item>) () -> AutumnityItems.MAPLE_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);
}
