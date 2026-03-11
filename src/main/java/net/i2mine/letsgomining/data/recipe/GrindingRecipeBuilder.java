package net.i2mine.letsgomining.data.recipe;

import net.i2mine.letsgomining.world.item.crafting.GrindingRecipe;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.NonNullList;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class GrindingRecipeBuilder implements RecipeBuilder {
    private final ItemStack result;
    private final NonNullList<Ingredient> ingredients = NonNullList.create();
    private int hits = 10;
    private boolean requireStone = false;

    public GrindingRecipeBuilder(ItemStack result) {
        this.result = result;
    }

    public static GrindingRecipeBuilder grinding(ItemLike result) {
        return grinding(result, 1);
    }

    public static GrindingRecipeBuilder grinding(ItemLike result, int count) {
        return grinding(new ItemStack(result, count));
    }

    public static GrindingRecipeBuilder grinding(ItemStack result) {
        return new GrindingRecipeBuilder(result);
    }

    public GrindingRecipeBuilder requires(TagKey<Item> tag) {
        return this.requires(Ingredient.of(tag));
    }

    public GrindingRecipeBuilder requires(TagKey<Item> tag, int quantity) {
        return this.requires(Ingredient.of(tag), quantity);
    }

    public GrindingRecipeBuilder requires(ItemLike item) {
        return this.requires(item, 1);
    }

    public GrindingRecipeBuilder requires(ItemLike item, int quantity) {
        for (int i = 0; i < quantity; i++)
            this.requires(Ingredient.of(item));
        return this;
    }

    public GrindingRecipeBuilder requires(Ingredient ingredient) {
        return this.requires(ingredient, 1);
    }

    public GrindingRecipeBuilder requires(Ingredient ingredient, int quantity) {
        for (int i = 0; i < quantity; i++)
            this.ingredients.add(ingredient);
        return this;
    }

    public GrindingRecipeBuilder hits(int hits) {
        this.hits = hits;
        return this;
    }

    public GrindingRecipeBuilder requireStone() {
        this.requireStone = true;
        return this;
    }

    @Override
    public @NotNull RecipeBuilder unlockedBy(@NotNull String name, @NotNull Criterion<?> criterion) {
        return this;
    }

    @Override
    public @NotNull RecipeBuilder group(@Nullable String groupName) {
        return this;
    }

    @Override
    public @NotNull Item getResult() {
        return this.result.getItem();
    }

    @Override
    public void save(RecipeOutput recipeOutput, @NotNull ResourceLocation id) {
        recipeOutput.accept(id, new GrindingRecipe(this.ingredients, this.hits, this.requireStone, this.result), null);
    }
}
