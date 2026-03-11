package net.i2mine.letsgomining.world.item.crafting;

import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

public final class GrindingInput implements RecipeInput {
    private final List<ItemStack> items;
    private final StackedContents stackedContents = new StackedContents();
    private final int ingredientCount;

    public GrindingInput(List<ItemStack> items) {
        this.items = items;

        int i = 0;
        for (ItemStack stack : items) {
            if (!stack.isEmpty()) {
                i++;
                this.stackedContents.accountStack(stack, 1);
            }
        }
        this.ingredientCount = i;
    }

    @Override
    public @NotNull ItemStack getItem(int index) {
        return this.items.get(index);
    }

    @Override
    public int size() {
        return this.items.size();
    }

    @Override
    public boolean isEmpty() {
        return this.ingredientCount == 0;
    }

    public StackedContents stackedContents() {
        return this.stackedContents;
    }

    public List<ItemStack> items() {
        return items;
    }

    public int ingredientCount() {
        return this.ingredientCount;
    }
}
