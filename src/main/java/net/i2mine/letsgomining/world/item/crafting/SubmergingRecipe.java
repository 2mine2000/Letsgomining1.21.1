package net.i2mine.letsgomining.world.item.crafting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.i2mine.letsgomining.data.recipe.RecipesLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.HolderSetCodec;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;

public record SubmergingRecipe(Ingredient item, HolderSet<Fluid> fluids, int time, ItemStack output) implements Recipe<SubmergingInput> {
    @Override
    public @NotNull NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(this.item);
    }

    @Override
    public boolean matches(@NotNull SubmergingInput input, Level level) {
        if (level.isClientSide) return false;
        return this.item.test(input.stack()) && (this.fluids.size() == 0 ||
                this.fluids.contains(level.registryAccess().registryOrThrow(Registries.FLUID).wrapAsHolder(input.fluid())));
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull SubmergingInput input, HolderLookup.@NotNull Provider registries) {
        return this.output.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public @NotNull ItemStack getResultItem(HolderLookup.@NotNull Provider registries) {
        return this.output;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return RecipesLGM.SUBMERGING_SERIALIZER.get();
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return RecipesLGM.SUBMERGING.get();
    }

    public static class Serializer implements RecipeSerializer<SubmergingRecipe> {
        private static final StreamCodec<RegistryFriendlyByteBuf, HolderSet<Fluid>> FLUID_STREAM_CODEC = ByteBufCodecs.holderSet(Registries.FLUID);

        public static final MapCodec<SubmergingRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("input").forGetter(SubmergingRecipe::item),
                HolderSetCodec.create(Registries.FLUID, RegistryFixedCodec.create(Registries.FLUID), false).optionalFieldOf("fluid", HolderSet.empty()).forGetter(SubmergingRecipe::fluids),
                Codec.INT.optionalFieldOf("time", 0).forGetter(SubmergingRecipe::time),
                ItemStack.CODEC.fieldOf("result").forGetter(SubmergingRecipe::output)
        ).apply(inst, SubmergingRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, SubmergingRecipe> STREAM_CODEC = new StreamCodec<>() {

            @Override
            public @NotNull SubmergingRecipe decode(@NotNull RegistryFriendlyByteBuf buffer) {
                Ingredient input = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
                HolderSet<Fluid> fluids = FLUID_STREAM_CODEC.decode(buffer);
                int time = buffer.readVarInt();
                ItemStack output = ItemStack.STREAM_CODEC.decode(buffer);
                return new SubmergingRecipe(input, fluids, time, output);
            }

            @Override
            public void encode(@NotNull RegistryFriendlyByteBuf buffer, SubmergingRecipe value) {
                Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, value.item);
                FLUID_STREAM_CODEC.encode(buffer, value.fluids);
                buffer.writeVarInt(value.time);
                ItemStack.STREAM_CODEC.encode(buffer, value.output);
            }
        };

        @Override
        public @NotNull MapCodec<SubmergingRecipe> codec() {
            return CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, SubmergingRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
