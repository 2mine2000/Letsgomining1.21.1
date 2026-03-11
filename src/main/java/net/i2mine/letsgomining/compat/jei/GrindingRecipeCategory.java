package net.i2mine.letsgomining.compat.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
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
import net.i2mine.letsgomining.tags.ItemTagsLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.item.crafting.GrindingRecipe;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GrindingRecipeCategory implements IRecipeCategory<GrindingRecipe> {
    public static final RecipeType<GrindingRecipe> RECIPE_TYPE = new RecipeType<>(LGM.resourceLocation("grinding"), GrindingRecipe.class);
    public static final ResourceLocation TEXTURE = LGM.resourceLocation("textures/gui/jei/grinding.png");
    public static final ResourceLocation SLOT = LGM.resourceLocation("textures/gui/jei/icons/slot.png");

    private final IDrawable background;
    private final IDrawable slot;
    private final IDrawable icon;

    public GrindingRecipeCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(TEXTURE, 0, 0, this.getWidth(), this.getHeight());
        this.slot = helper.drawableBuilder(SLOT, 0, 0, 18, 18).setTextureSize(18, 18).build();
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, ItemsLGM.WOODEN_PESTLE.toStack());
    }

    @Override
    public @NotNull RecipeType<GrindingRecipe> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public @NotNull Component getTitle() {
        return Component.translatable("recipe.lgm.grinding");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return this.icon;
    }

    private static final int[][] SHAPES = {
            {1},
            {2},
            {2,1},
            {2,2},
            {3,2},
            {3,3},
            {2,3,2},
            {3,3,2}
    };

    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder builder, GrindingRecipe recipe, @NotNull IFocusGroup focuses) {
        NonNullList<Ingredient> ingredients = recipe.getIngredients();

        List<Point> points = this.getSlotsPos(ingredients.size());
        for (int i = 0; i < points.size(); i++) {
            Point point = points.get(i);
            builder.addInputSlot(point.x, point.y)
                    .addIngredients(ingredients.get(i));
        }

        builder.addInputSlot(91, 10).addIngredients(Ingredient.of(recipe.isStoneRequired() ? ItemTagsLGM.PESTLE_STONE : ItemTagsLGM.PESTLE));
        builder.addInputSlot(91, 28).addIngredients(Ingredient.of(recipe.needsStoneMortar() ? ItemTagsLGM.MORTAR_STONE : ItemTagsLGM.MORTAR));
        builder.addOutputSlot(145, 19).addItemStack(recipe.getResult());
    }

    @Override
    public void createRecipeExtras(@NotNull IRecipeExtrasBuilder builder, GrindingRecipe recipe, @NotNull IFocusGroup focuses) {
        int hits = recipe.getNeededHits();
        if (hits > 1) {
            builder.addText(Component.translatable("recipe.lgm.grinding.hits", hits), this.getWidth()-20, 10)
                    .setPosition(0, 0, this.getWidth(), this.getHeight(), HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM)
                    .setTextAlignment(HorizontalAlignment.RIGHT)
                    .setTextAlignment(VerticalAlignment.BOTTOM)
                    .setColor(0xFF808080);
        }
    }

    @Override
    public void draw(@NotNull GrindingRecipe recipe, @NotNull IRecipeSlotsView recipeSlotsView, @NotNull GuiGraphics guiGraphics, double mouseX, double mouseY) {
        this.background.draw(guiGraphics);
        List<Point> points = this.getSlotsPos(recipe.getIngredients().size());
        for (Point p : points)
            this.slot.draw(guiGraphics, p.x-1, p.y-1);
    }

    private List<Point> getSlotsPos(int ingredientCount) {
        List<Point> points = new ArrayList<>();
        int[] shape = SHAPES[Math.min(ingredientCount - 1, 8)];

        int rows = shape.length;
        int maxCols = Arrays.stream(shape).max().orElse(1);

        int originX = 19 - (maxCols - 1) * 9;
        int originY = 19 - (rows - 1) * 9;

        for (int r : shape)
            maxCols = Math.max(maxCols, r);

        for (int y = 0; y < shape.length; y++) {
            int cols = shape[y];
            int rowOffsetX = (maxCols - cols) * 9;
            for (int x = 0; x < cols; x++) {
                int posX = originX + rowOffsetX + x * 18;
                int posY = originY + y * 18;
                points.add(new Point(posX, posY));
            }
        }
        return points;
    }

    @Override
    public int getWidth() {
        return 162;
    }

    @Override
    public int getHeight() {
        return 54;
    }
}
