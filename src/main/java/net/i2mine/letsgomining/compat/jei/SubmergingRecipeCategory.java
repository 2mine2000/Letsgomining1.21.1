package net.i2mine.letsgomining.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.VerticalAlignment;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.item.crafting.SubmergingRecipe;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class SubmergingRecipeCategory implements IRecipeCategory<SubmergingRecipe> {
    public static final RecipeType<SubmergingRecipe> RECIPE_TYPE = new RecipeType<>(LGM.resourceLocation("submerging"), SubmergingRecipe.class);
    public static final ResourceLocation TEXTURE = LGM.resourceLocation("textures/gui/jei/submerging.png");

    private final IDrawable background;
    private final IDrawable icon;

    public SubmergingRecipeCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(TEXTURE, 0, 0, this.getWidth(), this.getHeight());
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, Items.WATER_BUCKET.getDefaultInstance());
    }

    @Override
    public @NotNull RecipeType<SubmergingRecipe> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public @NotNull Component getTitle() {
        return Component.translatable("recipe.lgm.submerging");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SubmergingRecipe recipe, @NotNull IFocusGroup focuses) {
        builder.addInputSlot(1, 1).addItemStacks(Arrays.stream(recipe.input().getItems()).peek(item-> item.setCount(recipe.inputCount())).toList());
        builder.addOutputSlot(109, 1).addItemStack(recipe.result());
        IRecipeSlotBuilder fluidSlot = builder.addInputSlot(55, 1);
        List<Fluid> fluids = recipe.fluids().stream().map(Holder::value).toList();
        if (fluids.isEmpty()) {
            fluids = BuiltInRegistries.FLUID.stream().filter((fluid -> !fluid.isSame(Fluids.EMPTY))).toList();
        }
        for (Fluid fluid : fluids) {
            fluidSlot.addFluidStack(fluid);
        }
    }

    @Override
    public void createRecipeExtras(@NotNull IRecipeExtrasBuilder builder, SubmergingRecipe recipe, @NotNull IFocusGroup focuses) {
        int time = recipe.time();
        int proba = (int) (Math.min(1f, Math.max(recipe.successProbability(), 0f)) * 100);

        Component timeString = Component.translatable("recipe.lgm.submerging.display",
                proba >= 100 ? "" : Component.translatable("recipe.lgm.submerging.probability", proba),
                time <= 0 ?  Component.translatable("recipe.lgm.submerging.no_time") : Component.translatable("recipe.lgm.submerging.seconds", time / 20));
        builder.addText(timeString, this.getWidth()-20, 10)
                .setPosition(0, 0, this.getWidth(), this.getHeight(), HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM)
                .setTextAlignment(HorizontalAlignment.RIGHT)
                .setTextAlignment(VerticalAlignment.BOTTOM)
                .setColor(0xFF808080);
    }

    @Override
    public void draw(@NotNull SubmergingRecipe recipe, @NotNull IRecipeSlotsView recipeSlotsView, @NotNull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        this.background.draw(guiGraphics);
    }



    @Override
    public int getWidth() {
        return 126;
    }

    @Override
    public int getHeight() {
        return 28;
    }
}
