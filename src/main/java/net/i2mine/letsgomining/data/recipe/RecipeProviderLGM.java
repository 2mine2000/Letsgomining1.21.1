package net.i2mine.letsgomining.data.recipe;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class RecipeProviderLGM extends RecipeProvider implements IConditionBuilder {
    public RecipeProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    private void crafting(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, shaped(RecipeCategory.MISC, ItemsLGM.EXAMPLE_ITEM)
                .pattern(" # ").pattern("# #").pattern(" # ")
                .define('#', Items.STICK)
                .unlockedBy("has_stick", has(Items.STICK)),
                "example_recipe");
    }

    private void smelting(Map<RecipeBuilder, String> recipes, String path) {

    }

    private void blasting(Map<RecipeBuilder, String> recipes, String path) {

    }

    private void submerging(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT_COLD), ItemsLGM.EMBERIUM_INGOT)
                .fluid(FluidTags.LAVA)
                .time(300),
                "emberium_ingot_from_cold");

        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT), ItemsLGM.EMBERIUM_INGOT_HOT)
                .fluid(FluidTags.LAVA)
                .time(300));

        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT_HOT), ItemsLGM.EMBERIUM_INGOT)
                .fluid(FluidTags.WATER)
                .time(240),
                "emberium_ingot_from_hot");

        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT), ItemsLGM.EMBERIUM_INGOT_COLD)
                .fluid(FluidTags.WATER)
                .time(240));

        put(recipes, path, submerging(Ingredient.of(ItemsLGM.RAW_EMBERIUM_COLD), ItemsLGM.RAW_EMBERIUM)
                        .fluid(FluidTags.LAVA)
                        .time(300)
                        .successProbability(0.67f),
                "raw_emberium_from_cold");

        put(recipes, path, submerging(Ingredient.of(ItemsLGM.RAW_EMBERIUM), ItemsLGM.RAW_EMBERIUM_HOT)
                .fluid(FluidTags.LAVA)
                .time(300)
                .successProbability(0.56f));

        put(recipes, path, submerging(Ingredient.of(ItemsLGM.RAW_EMBERIUM_HOT), ItemsLGM.RAW_EMBERIUM)
                        .fluid(FluidTags.WATER)
                        .time(240)
                        .successProbability(0.78f),
                "raw_emberium_from_hot");

        put(recipes, path, submerging(Ingredient.of(ItemsLGM.RAW_EMBERIUM), ItemsLGM.RAW_EMBERIUM_COLD)
                .fluid(FluidTags.WATER)
                .time(240)
                .successProbability(0.89f));
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        Map<RecipeBuilder, String> recipes = new HashMap<>();
        this.crafting(recipes, "crafting");
        this.smelting(recipes, "smelting");
        this.blasting(recipes, "blasting");
        this.submerging(recipes, "submerging");
        for (RecipeBuilder builder : recipes.keySet()) {
            String id = recipes.get(builder);
            if (id.isEmpty()) builder.save(recipeOutput);
            else builder.save(recipeOutput, LGM.resourceLocation(id));
        }
    }

    private static void put(Map<RecipeBuilder, String> recipes, RecipeBuilder builder, String id) {
        recipes.put(builder, id);
    }

    private static void put(Map<RecipeBuilder, String> recipes, RecipeBuilder builder) {
        put(recipes, builder, "");
    }

    private static void put(Map<RecipeBuilder, String> recipes, String path, RecipeBuilder builder, String id) {
        put(recipes, builder, String.format("%s/%s", path, id));
    }

    private static void put(Map<RecipeBuilder, String> recipes, String path, RecipeBuilder builder) {
        put(recipes, builder, String.format("%s/%s", path, getDefaultRecipeId(builder.getResult())));
    }

    private static ShapedRecipeBuilder shaped(RecipeCategory category, ItemLike result) {
        return ShapedRecipeBuilder.shaped(category, result);
    }

    private static ShapedRecipeBuilder shaped(RecipeCategory category, ItemLike result, int count) {
        return ShapedRecipeBuilder.shaped(category, result, count);
    }

    private static ShapedRecipeBuilder shaped(RecipeCategory category, ItemStack result) {
        return ShapedRecipeBuilder.shaped(category, result);
    }

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemLike result) {
        return ShapelessRecipeBuilder.shapeless(category, result);
    }

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemLike result, int count) {
        return ShapelessRecipeBuilder.shapeless(category, result, count);
    }

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemStack result) {
        return ShapelessRecipeBuilder.shapeless(category, result);
    }

    private static SubmergingRecipeBuilder submerging(Ingredient input, ItemLike result) {
        return SubmergingRecipeBuilder.submerging(input, result);
    }

    public static SubmergingRecipeBuilder submerging(Ingredient input, ItemLike result, int count) {
        return SubmergingRecipeBuilder.submerging(input, result, count);
    }

    public static SubmergingRecipeBuilder submerging(Ingredient input, ItemStack result) {
        return SubmergingRecipeBuilder.submerging(input, result);
    }

    private static String getDefaultRecipeId(ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath();
    }


}
