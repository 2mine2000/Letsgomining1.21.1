package net.i2mine.letsgomining.data.recipe;

import net.i2mine.letsgomining.world.item.crafting.SubmergingRecipe;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SubmergingRecipeBuilder implements RecipeBuilder {
    private final ItemStack result;
    private final Ingredient input;
    private HolderSet<Fluid> fluids = HolderSet.empty();
    private int time = 20;

    public SubmergingRecipeBuilder(ItemLike result, Ingredient input) {
        this.result = new ItemStack(result);
        this.input = input;
    }

    public static SubmergingRecipeBuilder submerging(ItemLike input, ItemLike result) {
        return new SubmergingRecipeBuilder(result, Ingredient.of(input));
    }

    public static SubmergingRecipeBuilder submerging(TagKey<Item> input, ItemLike result) {
        return new SubmergingRecipeBuilder(result, Ingredient.of(input));
    }

    public SubmergingRecipeBuilder time(int time) {
        this.time = time;
        return this;
    }

    public SubmergingRecipeBuilder noTime() {
        return this.time(0);
    }

    public SubmergingRecipeBuilder fluid(Fluid fluid) {
        this.fluids = HolderSet.direct(BuiltInRegistries.FLUID.wrapAsHolder(fluid));
        return this;
    }

    public SubmergingRecipeBuilder fluid(Fluid... fluids) {
        List<Holder<Fluid>> list = new ArrayList<>();
        for (Fluid fluid : fluids)
            list.add(BuiltInRegistries.FLUID.wrapAsHolder(fluid));
        this.fluids = HolderSet.direct(list);
        return this;
    }

    public SubmergingRecipeBuilder fluid(TagKey<Fluid> fluid) {
        this.fluids = BuiltInRegistries.FLUID.getOrCreateTag(fluid);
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
        recipeOutput.accept(id, new SubmergingRecipe(this.input, this.fluids, this.time, this.result), null);
    }
}
