package net.i2mine.letsgomining.world.item.crafting;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;

public record SubmergingInput(ItemStack stack, Fluid fluid) implements RecipeInput {
    @Override
    public @NotNull ItemStack getItem(int index) {
        return this.stack;
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return this.stack.isEmpty() && this.fluid.isSame(Fluids.EMPTY);
    }
}
