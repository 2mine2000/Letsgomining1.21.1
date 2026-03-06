package net.i2mine.letsgomining.data.recipe;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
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

    private void submerging(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, submerging(ItemsLGM.RAW_EXAMPLITE, ItemsLGM.EXAMPLITE_CRYSTAL)
                .time(240)
                .fluid(FluidTags.WATER));
        put(recipes, path, submerging(Items.STONE, Items.DIORITE));
        put(recipes, path, submerging(Items.DIORITE, Items.GRANITE)
                .time(12000)
                .fluid(FluidTags.WATER));
        put(recipes, path, submerging(Items.ANCIENT_DEBRIS, Items.NETHERITE_SCRAP)
                .fluid(FluidTags.LAVA)
                .noTime());
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        Map<RecipeBuilder, String> recipes = new HashMap<>();
        this.crafting(recipes, "crafting");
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

    private static SubmergingRecipeBuilder submerging(ItemLike input, ItemLike result) {
        return SubmergingRecipeBuilder.submerging(input, result);
    }

    private static SubmergingRecipeBuilder submerging(TagKey<Item> input, ItemLike result) {
        return SubmergingRecipeBuilder.submerging(input, result);
    }

    private static String getDefaultRecipeId(ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath();
    }


}
