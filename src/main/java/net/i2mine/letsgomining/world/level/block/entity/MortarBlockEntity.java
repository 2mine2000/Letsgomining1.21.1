package net.i2mine.letsgomining.world.level.block.entity;

import net.i2mine.letsgomining.world.level.block.MortarBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Clearable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MortarBlockEntity extends BlockEntity implements Clearable {
    private final ItemStackHandler items;
    private int hits = 0;
    private int maxHits = 5;

    public MortarBlockEntity(BlockPos pos, BlockState blockState) {
        super(BlockEntityTypesLGM.MORTAR.get(), pos, blockState);
        int size = MortarBlock.WOODEN_SIZE;
        if (blockState.getBlock() instanceof MortarBlock mortar && mortar.isStone())
            size = MortarBlock.STONE_SIZE;
        this.items = new ItemStackHandler(size, 1, this) {
            @Override
            protected void onContentsChanged(int slot) {
                MortarBlockEntity.this.hits = 0;
                MortarBlockEntity.this.maxHits = 0;
                super.onContentsChanged(slot);
            }
        };
    }

    @Override
    public void clearContent() {
        this.items.clear();
    }

    public ItemStackHandler getStackHandler() {
        return this.items;
    }

    public NonNullList<ItemStack> getItems() {
        return this.items.getItems();
    }

    public boolean isEmpty() {
        for (ItemStack stack : this.getItems())
            if (!stack.isEmpty()) return false;
        return true;
    }

    public boolean isFull() {
        for (ItemStack stack : this.getItems())
            if (stack.isEmpty()) return false;
        return true;
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);
        this.items.loadAll(tag, registries);
        this.hits = tag.getInt("PerformedHits");
        this.maxHits = tag.getInt("NeededHits");
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveAdditional(tag, registries);
        this.items.saveAll(tag, registries);
        tag.putInt("PerformedHits", this.hits);
        tag.putInt("NeededHits", this.maxHits);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.@NotNull Provider registries) {
        CompoundTag compoundTag = new CompoundTag();
        this.items.saveAll(compoundTag, registries);
        return compoundTag;
    }


    @Override
    protected void applyImplicitComponents(@NotNull DataComponentInput componentInput) {
        super.applyImplicitComponents(componentInput);
        componentInput.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyInto(this.items.getItems());
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.@NotNull Builder components) {
        super.collectImplicitComponents(components);
        components.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(this.items.getItems()));
    }

}
