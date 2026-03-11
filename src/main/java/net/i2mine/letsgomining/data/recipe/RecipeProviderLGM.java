package net.i2mine.letsgomining.data.recipe;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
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
        mortar(recipes, path, Items.OAK_PLANKS, Items.OAK_SLAB, ItemsLGM.OAK_MORTAR);
        mortar(recipes, path, Items.SPRUCE_PLANKS, Items.SPRUCE_SLAB, ItemsLGM.SPRUCE_MORTAR);
        mortar(recipes, path, Items.BIRCH_PLANKS, Items.BIRCH_SLAB, ItemsLGM.BIRCH_MORTAR);
        mortar(recipes, path, Items.JUNGLE_PLANKS, Items.JUNGLE_SLAB, ItemsLGM.JUNGLE_MORTAR);
        mortar(recipes, path, Items.ACACIA_PLANKS, Items.ACACIA_SLAB, ItemsLGM.ACACIA_MORTAR);
        mortar(recipes, path, Items.DARK_OAK_PLANKS, Items.DARK_OAK_SLAB, ItemsLGM.DARK_OAK_MORTAR);
        mortar(recipes, path, Items.MANGROVE_PLANKS, Items.MANGROVE_SLAB, ItemsLGM.MANGROVE_MORTAR);
        mortar(recipes, path, Items.CHERRY_PLANKS, Items.CHERRY_SLAB, ItemsLGM.CHERRY_MORTAR);
        mortar(recipes, path, Items.BAMBOO_PLANKS, Items.BAMBOO_SLAB, ItemsLGM.BAMBOO_MORTAR);
        mortar(recipes, path, Items.CRIMSON_PLANKS, Items.CRIMSON_SLAB, ItemsLGM.CRIMSON_MORTAR);
        mortar(recipes, path, Items.WARPED_PLANKS, Items.WARPED_SLAB, ItemsLGM.WARPED_MORTAR);
        stoneMortar(recipes, path, Items.STONE, Items.STONE_SLAB, ItemsLGM.STONE_MORTAR);
        put(recipes, path, shaped(RecipeCategory.TOOLS, ItemsLGM.WOODEN_PESTLE).pattern("P").pattern("S").define('P', ItemTags.PLANKS).define('S', Tags.Items.RODS_WOODEN).unlockedBy("has_planks", has(ItemTags.PLANKS)));
    }

    private void smelting(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, smelting(Ingredient.of(ItemsLGM.RAW_EMBERIUM), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 200, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_raw_emberium", has(ItemsLGM.RAW_EMBERIUM)),
                "emberium_ingot_from_raw_emberium");
        put(recipes, path, smelting(Ingredient.of(ItemsLGM.EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 200, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_emberium_ore", has(ItemsLGM.EMBERIUM_ORE)),
                "emberium_ingot_from_emberium_ore");
        put(recipes, path, smelting(Ingredient.of(ItemsLGM.DEEPSLATE_EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 200, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_deepslate_emberium_ore", has(ItemsLGM.DEEPSLATE_EMBERIUM_ORE)),
                "emberium_ingot_from_deepslate_emberium_ore");
    }

    private void blasting(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, blasting(Ingredient.of(ItemsLGM.RAW_EMBERIUM), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 100, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_raw_emberium", has(ItemsLGM.RAW_EMBERIUM)),
                "emberium_ingot_from_raw_emberium");
        put(recipes, path, blasting(Ingredient.of(ItemsLGM.EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 100, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_emberium_ore", has(ItemsLGM.EMBERIUM_ORE)),
                "emberium_ingot_from_emberium_ore");
        put(recipes, path, blasting(Ingredient.of(ItemsLGM.DEEPSLATE_EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 100, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_deepslate_emberium_ore", has(ItemsLGM.DEEPSLATE_EMBERIUM_ORE)),
                "emberium_ingot_from_deepslate_emberium_ore");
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
    }

    private void grinding(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, grinding(ItemsLGM.STONE_COMPOUND)
                .requires(Tags.Items.STONES, 4)
                .requires(Tags.Items.NUGGETS_IRON)
                .hits(40));
        put(recipes, path, grinding(ItemsLGM.STONE_COMPOUND)
                .requires(Tags.Items.STONES, 2)
                .requires(Tags.Items.NUGGETS_IRON)
                .requireStone()
                .hits(20),
                "stone_compound_better");
        put(recipes, path, grinding(ItemsLGM.STONE_PESTLE)
                .requires(ItemsLGM.STONE_COMPOUND, 4)
                .requires(ItemTags.STONE_BUTTONS, 2)
                .hits(60));
        put(recipes, path, grinding(ItemsLGM.STONE_PESTLE)
                .requires(ItemsLGM.STONE_COMPOUND, 2)
                .requires(ItemTags.STONE_BUTTONS)
                .requireStone()
                .hits(30),
                "stone_pestle_better");

        put(recipes, path, grinding(Items.SLIME_BALL)
                .requires(Tags.Items.CROPS_WHEAT).requires(Items.KELP).requires(Tags.Items.EGGS)
                .hits(12));
        put(recipes, path, grinding(Items.GUNPOWDER, 2)
                .requires(Tags.Items.DUSTS_REDSTONE, 2).requires(Items.BONE_MEAL, 2).requires(ItemTags.COALS)
                .requireStone()
                .hits(24));
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        Map<RecipeBuilder, String> recipes = new HashMap<>();
        this.crafting(recipes, "crafting");
        this.smelting(recipes, "smelting");
        this.blasting(recipes, "blasting");
        this.submerging(recipes, "submerging");
        this.grinding(recipes, "grinding");
        for (RecipeBuilder builder : recipes.keySet()) {
            String id = recipes.get(builder);
            if (id.isEmpty()) builder.save(recipeOutput);
            else builder.save(recipeOutput, LGM.resourceLocation(id));
        }
    }

    //Templates

    private static void mortar(Map<RecipeBuilder, String> recipes, String path, ItemLike block, ItemLike slab, ItemLike out) {
        put(recipes, path, shaped(RecipeCategory.MISC, out)
                .pattern("S S").pattern("BSB")
                .define('S', slab).define('B', block)
                .group("mortar")
                .unlockedBy("has_" + BuiltInRegistries.ITEM.getKey(block.asItem()).getPath(), has(block)));
    }

    private static void stoneMortar(Map<RecipeBuilder, String> recipes, String path, ItemLike block, ItemLike slab, ItemLike out) {
        put(recipes, path, shaped(RecipeCategory.MISC, out)
                .pattern("SCS").pattern("BSB")
                .define('S', slab).define('C', ItemsLGM.STONE_COMPOUND).define('B', block)
                .group("mortar")
                .unlockedBy("has_" + BuiltInRegistries.ITEM.getKey(block.asItem()).getPath(), has(block)));
    }


    //Recipes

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

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemLike result) {
        return ShapelessRecipeBuilder.shapeless(category, result);
    }

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemLike result, int count) {
        return ShapelessRecipeBuilder.shapeless(category, result, count);
    }

    private static SimpleCookingRecipeBuilder smelting(Ingredient input, RecipeCategory category, ItemLike result, int time, float xp) {
        return SimpleCookingRecipeBuilder.smelting(input, category, result, xp, time);
    }

    private static SimpleCookingRecipeBuilder blasting(Ingredient input, RecipeCategory category, ItemLike result, int time, float xp) {
        return SimpleCookingRecipeBuilder.blasting(input, category, result, xp, time);
    }

    private static SubmergingRecipeBuilder submerging(Ingredient input, ItemLike result) {
        return SubmergingRecipeBuilder.submerging(input, result);
    }

    public static SubmergingRecipeBuilder submerging(Ingredient input, ItemLike result, int count) {
        return SubmergingRecipeBuilder.submerging(input, result, count);
    }

    private static GrindingRecipeBuilder grinding(ItemLike result) {
        return GrindingRecipeBuilder.grinding(result);
    }

    public static GrindingRecipeBuilder grinding(ItemLike result, int count) {
        return GrindingRecipeBuilder.grinding(result, count);
    }

    private static String getDefaultRecipeId(ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath();
    }


}
