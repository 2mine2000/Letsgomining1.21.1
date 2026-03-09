package net.i2mine.letsgomining.world.level.block.entity;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;

public class ItemStackHandler extends net.neoforged.neoforge.items.ItemStackHandler {
    private final int stackLimit;
    private final BlockEntity blockEntity;

    public ItemStackHandler(int size) {
        this(size, 0, null);
    }

    public ItemStackHandler(int size, int globalStackLimit) {
        this(size, globalStackLimit, null);
    }

    public ItemStackHandler(int size, BlockEntity blockEntity) {
        this(size, 0, blockEntity);
    }

    public ItemStackHandler(int size, int globalStackLimit, BlockEntity blockEntity) {
        super(size);
        this.stackLimit = globalStackLimit;
        this.blockEntity = blockEntity;
    }

    @Override
    protected int getStackLimit(int slot, @NotNull ItemStack stack) {
        return this.stackLimit > 0 ? this.stackLimit : super.getStackLimit(slot, stack);
    }

    public ItemStack insertItem(int slot, ItemStack stack) {
        return this.insertItem(slot, stack, false);
    }

    public ItemStack extractItem(int slot, int amount) {
        return this.extractItem(slot, amount, false);
    }

    public void clear() {
        this.stacks.clear();
    }

    public NonNullList<ItemStack> getItems() {
        return this.stacks;
    }

    @Override
    protected void onContentsChanged(int slot) {
        if (this.blockEntity == null) return;
        this.blockEntity.setChanged();
        Level level = blockEntity.getLevel();
        if (level != null && !level.isClientSide)
            level.sendBlockUpdated(this.blockEntity.getBlockPos(), this.blockEntity.getBlockState(), this.blockEntity.getBlockState(), 3);
    }

    public void loadAll(CompoundTag tag, HolderLookup.Provider registries) {
        this.stacks.clear();
        ContainerHelper.loadAllItems(tag, this.stacks, registries);
    }

    public void saveAll(CompoundTag tag, HolderLookup.Provider registries) {
        ContainerHelper.saveAllItems(tag, this.stacks, registries);
    }
}
