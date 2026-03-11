package net.i2mine.letsgomining.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.tags.ItemTagsLGM;
import net.i2mine.letsgomining.world.item.crafting.GrindingRecipe;
import net.i2mine.letsgomining.world.item.crafting.RecipesLGM;
import net.i2mine.letsgomining.world.item.crafting.SubmergingRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@JeiPlugin
public class JEIPluginLGM implements IModPlugin {
    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return LGM.resourceLocation("jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new SubmergingRecipeCategory(registration.getJeiHelpers().getGuiHelper()),
                new GrindingRecipeCategory(registration.getJeiHelpers().getGuiHelper())
        );
    }

    @Override
    public void registerRecipes(@NotNull IRecipeRegistration registration) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return;
        RecipeManager recipeManager = level.getRecipeManager();

        List<SubmergingRecipe> submergingRecipes = recipeManager.getAllRecipesFor(RecipesLGM.SUBMERGING.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(SubmergingRecipeCategory.RECIPE_TYPE, submergingRecipes);

        List<GrindingRecipe> grindingRecipes = recipeManager.getAllRecipesFor(RecipesLGM.GRINDING.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(GrindingRecipeCategory.RECIPE_TYPE, grindingRecipes);
    }
}
