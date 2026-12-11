package com.teamabnormals.autumnity.integration.farmersdelight;

import com.teamabnormals.autumnity.core.Autumnity;
import com.teamabnormals.autumnity.core.data.server.AutumnityRecipeProvider;
import com.teamabnormals.autumnity.core.registry.AutumnityBlocks;
import com.teamabnormals.autumnity.core.registry.AutumnityItems;
import com.teamabnormals.autumnity.integration.boatload.AutumnityBoatTypes;
import com.teamabnormals.blueprint.core.api.conditions.BlueprintAndCondition;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CookingRecipes;
import vectorwing.farmersdelight.data.recipe.CuttingRecipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.autumnity.core.registry.AutumnityBlocks.*;
import static com.teamabnormals.autumnity.core.registry.AutumnityItems.*;

public abstract class FDRecipeProvider extends AutumnityRecipeProvider {

	public FDRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	public static void addRecipes(RecipeOutput output, Provider provider) {
		ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, PUMPKIN_BREAD, 2)
				.requires(SYRUP_BOTTLE).requires(ModItems.PUMPKIN_SLICE.get())
				.requires(Items.WHEAT, 2).unlockedBy(getHasName(SYRUP_BOTTLE), has(SYRUP_BOTTLE))
				.save(output.withConditions(FARMERS_DELIGHT_LOADED), Autumnity.location(getConversionRecipeName(PUMPKIN_BREAD, ModItems.PUMPKIN_SLICE.get())));

		CookingPotRecipeBuilder.cookingPotRecipe(FOUL_SOUP, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
				.addIngredient(FOUL_BERRIES, 2).addIngredient(Items.SPIDER_EYE).addIngredient(CommonTags.Items.CROPS_ONION)
				.unlockedByAnyIngredient(FOUL_BERRIES)
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(output.withConditions(FARMERS_DELIGHT_LOADED));

		CookingPotRecipeBuilder.cookingPotRecipe(ModItems.STUFFED_PUMPKIN_BLOCK.get(), 1, CookingRecipes.SLOW_COOKING, CookingRecipes.LARGE_EXP, AutumnityBlocks.LARGE_PUMPKIN_SLICE)
				.addIngredient(CommonTags.Items.CROPS_RICE).addIngredient(CommonTags.Items.CROPS_ONION)
				.addIngredient(Items.BROWN_MUSHROOM).addIngredient(Items.POTATO)
				.addIngredient(Tags.Items.FOODS_BERRY).addIngredient(Tags.Items.FOODS_VEGETABLE)
				.unlockedByItems(getHasName(AutumnityBlocks.LARGE_PUMPKIN_SLICE), AutumnityBlocks.LARGE_PUMPKIN_SLICE)
				.setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
				.save(output.withConditions(FARMERS_DELIGHT_LOADED), Autumnity.location(RecipeBuilder.getDefaultRecipeId(ModItems.STUFFED_PUMPKIN_BLOCK.get()).getPath()));

		cuttingRecipe(output, AUTUMN_CROCUS, Items.MAGENTA_DYE, 2);

		cuttingRecipe(output, TURKEY, TURKEY_PIECE, 5);
		cuttingRecipe(output, COOKED_TURKEY, COOKED_TURKEY_PIECE, 5);
		cuttingRecipe(output, LARGE_PUMPKIN_SLICE, ModItems.PUMPKIN_SLICE.get(), 4);

		salvagePlankFromFurniture(output, AutumnityProperties.MAPLE_WOOD_TYPE, MAPLE_PLANKS, List.of(MAPLE_DOOR, MAPLE_TRAPDOOR, MAPLE_SIGNS.getFirst(), MAPLE_HANGING_SIGNS.getFirst(), MAPLE_FENCE, MAPLE_FENCE_GATE, MAPLE_PRESSURE_PLATE, MAPLE_BUTTON, MAPLE_BOAT, MAPLE_CABINET));
		salvageBlockFromVehicle(output, AutumnityBoatTypes.MAPLE);
		stripLogForBark(output, MAPLE_LOG, STRIPPED_MAPLE_LOG);
		stripLogForBark(output, MAPLE_WOOD, STRIPPED_MAPLE_WOOD);
	}

	public static void cuttingRecipe(RecipeOutput output, ItemLike input, ItemLike cut, int count) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(input), CuttingRecipes.KNIVES, cut, count).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}

	public static void salvagePlankFromFurniture(RecipeOutput output, WoodType woodType, ItemLike plank, List<? extends ItemLike> furniture) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(furniture.stream().map(ItemStack::new)), CuttingRecipes.AXES, plank, 1, 0.75F).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED), ResourceLocation.parse(woodType.name()).withPrefix("salvaging/").withSuffix("_furniture"));
	}

	public static void salvageBlockFromVehicle(RecipeOutput output, BoatloadBoatType boatType) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.chestBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.CHEST).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.furnaceBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.FURNACE).salvaging().save(output.withConditions(new BlueprintAndCondition(BOATLOADED, FARMERS_DELIGHT_LOADED)));
	}

	public static void stripLogForBark(RecipeOutput output, ItemLike log, ItemLike strippedLog) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(log), CuttingRecipes.AXES_STRIP, strippedLog).addResult(ModItems.TREE_BARK.get()).addSound(SoundEvents.AXE_STRIP).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}
}