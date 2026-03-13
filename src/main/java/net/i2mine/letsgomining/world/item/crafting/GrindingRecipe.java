package net.i2mine.letsgomining.world.item.crafting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.i2mine.letsgomining.world.level.block.MortarBlock;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.RecipeMatcher;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class GrindingRecipe implements Recipe<GrindingInput> {
    private final NonNullList<Ingredient> ingredients;
    private final int hits;
    private final boolean requireStone;
    private final boolean needsStoneMortar;
    private final ItemStack result;
    private final boolean isSimple;

    public GrindingRecipe(NonNullList<Ingredient> ingredients, int hits, boolean requireStone, ItemStack result) {
        this.ingredients = ingredients;
        this.hits = hits;
        this.requireStone = requireStone;
        this.needsStoneMortar = requireStone || ingredients.size() > MortarBlock.WOODEN_SIZE;
        this.result = result;
        this.isSimple = ingredients.stream().allMatch(Ingredient::isSimple);
    }

    @Override
    public @NotNull NonNullList<Ingredient> getIngredients() {
        return this.ingredients;
    }

    @Override
    public boolean matches(GrindingInput input, @NotNull Level level) {
        if (input.ingredientCount() != this.ingredients.size()) return false;
        if (!this.isSimple) {
            List<ItemStack> nonEmptyItems = new ArrayList<>(input.ingredientCount());
            for (ItemStack stack : input.items())
                if (!stack.isEmpty())
                    nonEmptyItems.add(stack);
            return RecipeMatcher.findMatches(nonEmptyItems, this.ingredients) != null;
        }
        return input.size() == 1 && this.ingredients.size() == 1 ?
                this.ingredients.getFirst().test(input.getItem(0)) : input.stackedContents().canCraft(this, null);
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull GrindingInput input, HolderLookup.@NotNull Provider registries) {
        return this.result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public @NotNull ItemStack getResultItem(HolderLookup.@NotNull Provider registries) {
        return this.result;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return RecipesLGM.GRINDING_SERIALIZER.get();
    }

    @Override
    public @NotNull RecipeType<?> getType() {
        return RecipesLGM.GRINDING.get();
    }

    public int getNeededHits() {
        return hits;
    }

    public boolean isStoneRequired() {
        return requireStone;
    }

    public boolean needsStoneMortar() {
        return this.needsStoneMortar;
    }

    public ItemStack getResult() {
        return result;
    }

    public static class Serializer implements RecipeSerializer<GrindingRecipe> {
        public static final MapCodec<GrindingRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC_NONEMPTY
                        .sizeLimitedListOf(MortarBlock.STONE_SIZE)
                        .fieldOf("ingredients")
                        .flatXmap(ingredients -> {
                            Ingredient[] aingredient = ingredients.toArray(Ingredient[]::new);
                            if (aingredient.length == 0) return DataResult.error(()-> "No ingredients for grinding recipe");
                            else {
                                return aingredient.length > MortarBlock.STONE_SIZE
                                        ? DataResult.error(() -> "Too many ingredients for grinding recipe. The maximum is: %s".formatted(MortarBlock.STONE_SIZE))
                                        : DataResult.success(NonNullList.of(Ingredient.EMPTY, aingredient));
                            }
                    }, DataResult::success).forGetter(grindingRecipe -> grindingRecipe.ingredients),
                Codec.INT.optionalFieldOf("hits", 10).forGetter(grindingRecipe -> grindingRecipe.hits),
                Codec.BOOL.optionalFieldOf("require_stone", false).forGetter(grindingRecipe -> grindingRecipe.requireStone),
                ItemStack.CODEC.fieldOf("result").forGetter(grindingRecipe -> grindingRecipe.result)
        ).apply(inst, GrindingRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, GrindingRecipe> STREAM_CODEC = new StreamCodec<RegistryFriendlyByteBuf, GrindingRecipe>() {
            @Override
            public @NotNull GrindingRecipe decode(RegistryFriendlyByteBuf buffer) {
                int i = buffer.readVarInt();
                NonNullList<Ingredient> ingredients = NonNullList.withSize(i, Ingredient.EMPTY);
                ingredients.replaceAll(ingredient -> Ingredient.CONTENTS_STREAM_CODEC.decode(buffer));

                int hits = buffer.readVarInt();
                boolean requireStone = buffer.readBoolean();
                ItemStack result = ItemStack.STREAM_CODEC.decode(buffer);

                return new GrindingRecipe(ingredients, hits, requireStone, result);
            }

            @Override
            public void encode(RegistryFriendlyByteBuf buffer, GrindingRecipe value) {
                buffer.writeVarInt(value.ingredients.size());
                for (Ingredient ingredient : value.ingredients)
                    Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, ingredient);

                buffer.writeVarInt(value.hits);
                buffer.writeBoolean(value.requireStone);
                ItemStack.STREAM_CODEC.encode(buffer, value.result);
            }
        };

        @Override
        public @NotNull MapCodec<GrindingRecipe> codec() {
            return CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, GrindingRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }

}
