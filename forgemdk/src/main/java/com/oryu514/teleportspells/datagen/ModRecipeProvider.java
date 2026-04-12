package com.oryu514.teleportspells.datagen;

import java.util.List;
import java.util.function.Consumer;

import com.oryu514.teleportspells.main.TeleportSpellsMod;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

public class ModRecipeProvider  extends RecipeProvider implements IConditionBuilder{

//	private static final List<ItemLike> 
	
	public ModRecipeProvider(PackOutput output) {
		super(output);
		
	}

	@Override
	protected void buildRecipes(Consumer<FinishedRecipe> Writer) {
		
		
	}

	protected static void oreSmelting(Consumer<FinishedRecipe> finishedConsumer, List<ItemLike> Ingredients, RecipeCategory category, ItemLike Result, float p_250789_, int p_252144_, String p_251687_) {
	      oreCooking(finishedConsumer, RecipeSerializer.SMELTING_RECIPE, Ingredients, category, Result, p_250789_, p_252144_, p_251687_, "_from_smelting");
	   }

	   protected static void oreBlasting(Consumer<FinishedRecipe> finishedConsumer, List<ItemLike> Ingredients, RecipeCategory category, ItemLike Result, float p_248783_, int p_250303_, String p_251984_) {
	      oreCooking(finishedConsumer, RecipeSerializer.BLASTING_RECIPE, Ingredients, category, Result, p_248783_, p_250303_, p_251984_, "_from_blasting");
	   }

	   protected static void oreCooking(Consumer<FinishedRecipe> finishedConsumer, RecipeSerializer<? extends AbstractCookingRecipe> CookingSerializer, List<ItemLike> Ingredients, RecipeCategory category, ItemLike Result, float Experience, int CookingTime, String group,String recipename) {
	      for(ItemLike itemlike : Ingredients) {
	         SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), category, Result, Experience, CookingTime, CookingSerializer).group(group)
	         .unlockedBy(getHasName(itemlike), has(itemlike))
	         .save(finishedConsumer, TeleportSpellsMod.MOD_ID + ":"+getItemName(Result) + recipename + getItemName(itemlike));
	      }

	   }
}
