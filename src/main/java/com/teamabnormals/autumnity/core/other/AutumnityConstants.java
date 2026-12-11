package com.teamabnormals.autumnity.core.other;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModList;

public class AutumnityConstants {
	public static final String BOATLOAD = "boatload";
	public static final String ENDERGETIC = "endergetic";
	public static final String CAVERNS_AND_CHASMS = "caverns_and_chasms";
	public static final String FARMERS_DELIGHT = "farmersdelight";
	public static final String VANILLA_BACKPORT = "vanillabackport";
	public static final String WOODWORKS = "woodworks";

	public static final ResourceLocation YUCCA_GATEAU = ResourceLocation.fromNamespaceAndPath("atmospheric", "yucca_gateau");

	public static final ResourceLocation SWEET_BERRY_PIPS = ResourceLocation.fromNamespaceAndPath("berry_good", "sweet_berry_pips");
	public static final ResourceLocation SWEET_BERRY_BASKET = ResourceLocation.fromNamespaceAndPath("berry_good", "sweet_berry_basket");

	public static final ResourceLocation CUPRIC_TORCH = ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS, "cupric_torch");

	public static final ResourceLocation ENDER_TORCH = ResourceLocation.fromNamespaceAndPath(ENDERGETIC, "ender_torch");

	public static final ResourceLocation CHICKEN_EGG_CRATE = ResourceLocation.fromNamespaceAndPath("incubation", "chicken_egg_crate");

	public static final ResourceLocation BAMBOO_LADDER = ResourceLocation.fromNamespaceAndPath(WOODWORKS, "bamboo_ladder");
	public static final ResourceLocation BAMBOO_BEEHIVE = ResourceLocation.fromNamespaceAndPath(WOODWORKS, "bamboo_beehive");
	public static final ResourceLocation BAMBOO_BOOKSHELF = ResourceLocation.fromNamespaceAndPath(WOODWORKS, "bamboo_bookshelf");
	public static final ResourceLocation BAMBOO_CLOSET = ResourceLocation.fromNamespaceAndPath(WOODWORKS, "bamboo_closet");
	public static final ResourceLocation TRAPPED_BAMBOO_CLOSET = ResourceLocation.fromNamespaceAndPath(WOODWORKS, "trapped_bamboo_closet");

	public static boolean boatload() {
		return ModList.get().isLoaded(BOATLOAD);
	}

	public static boolean farmersDelight() {
		return ModList.get().isLoaded(FARMERS_DELIGHT);
	}

	public static boolean vanillaBackport() {
		return ModList.get().isLoaded(VANILLA_BACKPORT);
	}
}
