package net.i2mine.letsgomining.world.item.crafting;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RecipesLGM {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, LGM.MODID);
    public static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, LGM.MODID);


    //SERIALIZERS

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<SubmergingRecipe>> SUBMERGING_SERIALIZER = register("submerging", SubmergingRecipe.Serializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<GrindingRecipe>> GRINDING_SERIALIZER = register("grinding", GrindingRecipe.Serializer::new);


    //RECIPE TYPES

    public static final DeferredHolder<RecipeType<?>, RecipeType<SubmergingRecipe>> SUBMERGING = register("submerging");
    public static final DeferredHolder<RecipeType<?>, RecipeType<GrindingRecipe>> GRINDING = register("grinding");


    //REGISTRATION

    private static <T extends Recipe<?>> DeferredHolder<RecipeSerializer<?>, RecipeSerializer<T>> register(String id, Supplier<RecipeSerializer<T>> sup) {
        return SERIALIZERS.register(id, sup);
    }

    private static <T extends Recipe<?>> DeferredHolder<RecipeType<?>, RecipeType<T>> register(String id) {
        return TYPES.register(id, ()-> new RecipeType<>() {
            @Override
            public String toString() {
                return id;
            }
        });
    }

    public static void register(IEventBus bus) {
        SERIALIZERS.register(bus);
        TYPES.register(bus);
    }
}
