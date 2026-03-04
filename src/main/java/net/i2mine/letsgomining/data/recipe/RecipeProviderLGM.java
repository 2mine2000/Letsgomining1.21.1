package net.i2mine.letsgomining.data.recipe;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class RecipeProviderLGM extends RecipeProvider implements IConditionBuilder {
    public RecipeProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    private void crafting(Map<RecipeBuilder, String> recipes) {
        put(recipes, shaped(RecipeCategory.MISC, ItemsLGM.EXAMPLE_ITEM)
                .pattern(" # ").pattern("# #").pattern(" # ")
                .define('#', Items.STICK)
                .unlockedBy("has_stick", has(Items.STICK)),
                "example_recipe");

        put(recipes, shapeless(RecipeCategory.MISC, ItemsLGM.EXAMPLITE_CRYSTAL)
                .requires(ItemsLGM.RAW_EXAMPLITE).requires(Items.GLOW_INK_SAC)
                .unlockedBy("has_raw_examplite", has(ItemsLGM.RAW_EXAMPLITE)));
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        Map<RecipeBuilder, String> recipes = new HashMap<>();
        this.crafting(recipes);
        for (RecipeBuilder builder : recipes.keySet()) {
            String id = recipes.get(builder);
            if (id.isEmpty()) builder.save(recipeOutput);
            else builder.save(recipeOutput, String.format("%s:%s", LGM.MODID, id));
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
}
