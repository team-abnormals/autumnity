package com.teamabnormals.autumnity.integration.boatload;

import com.teamabnormals.autumnity.core.Autumnity;
import com.teamabnormals.autumnity.core.other.AutumnityEnums;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityItems;
import com.teamabnormals.boatload.common.item.FurnaceBoatItem;
import com.teamabnormals.boatload.common.item.LargeBoatItem;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class AutumnityBoatTypes {
	public static final BoatloadBoatType MAPLE = BoatloadBoatType.register(BoatloadBoatType.create(Autumnity.location("maple"), AutumnityEnums.MAPLE_BOAT_TYPE.getValue(), () -> AutumnityItems.MAPLE_BOAT.get(), () -> AutumnityItems.MAPLE_CHEST_BOAT.get(), () -> AutumnityItems.MAPLE_FURNACE_BOAT.get(), () -> AutumnityItems.LARGE_MAPLE_BOAT.get()));

	public static final Supplier<Item> MAPLE_FURNACE_BOAT = () -> new FurnaceBoatItem(MAPLE);
	public static final Supplier<Item> LARGE_MAPLE_BOAT = () -> new LargeBoatItem(MAPLE);
}