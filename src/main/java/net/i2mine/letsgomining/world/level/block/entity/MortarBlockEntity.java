package net.i2mine.letsgomining.world.level.block.entity;

import net.i2mine.letsgomining.world.item.crafting.GrindingInput;
import net.i2mine.letsgomining.world.item.crafting.GrindingRecipe;
import net.i2mine.letsgomining.world.item.crafting.RecipesLGM;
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
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Clearable;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class MortarBlockEntity extends BlockEntity implements Clearable {
    private final RecipeManager.CachedCheck<GrindingInput, GrindingRecipe> quickCheck;
    private final ItemStackHandler items;
    private int hits = 0;
    private boolean forceTakeItem = false;
    private final NonNullList<Vec3> visualItemPosition;

    public MortarBlockEntity(BlockPos pos, BlockState blockState) {
        super(BlockEntityTypesLGM.MORTAR.get(), pos, blockState);
        this.quickCheck = RecipeManager.createCheck(RecipesLGM.GRINDING.get());

        int size = MortarBlock.WOODEN_SIZE;
        if (blockState.getBlock() instanceof MortarBlock mortar && mortar.isStone())
            size = MortarBlock.STONE_SIZE;

        this.items = new ItemStackHandler(size, this) {
            @Override
            protected void onContentsChanged(int slot) {
                MortarBlockEntity.this.detectRecipe();
                MortarBlockEntity.this.markUpdatedContent();
            }
        };

        this.visualItemPosition = NonNullList.withSize(size, Vec3.ZERO);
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
        this.forceTakeItem = tag.getBoolean("HasRecipeResult");
        //TODO Read item poses
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveAdditional(tag, registries);
        this.items.saveAll(tag, registries);
        tag.putInt("PerformedHits", this.hits);
        tag.putBoolean("HasRecipeResult", this.forceTakeItem);
        //TODO Write item poses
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

    public void detectRecipe() {
        this.hits = 0;
        if (this.level != null && this.getBlockState().getBlock() instanceof MortarBlock mortar) {
            Optional<RecipeHolder<GrindingRecipe>> optionalRecipeHolder = this.quickCheck.getRecipeFor(new GrindingInput(this.getItems()), this.level);

            if (optionalRecipeHolder.isPresent()) {
                GrindingRecipe recipe = optionalRecipeHolder.get().value();
                if (!recipe.needsStoneMortar() || mortar.isStone())
                    this.level.playSound(null, this.getBlockPos(), SoundEvents.ENDER_EYE_DEATH, SoundSource.BLOCKS, 1, 2);
            }
        }
    }

    public void updateRecipe(Player player, Level level, ItemStack pestle, boolean isPestleStone, boolean isMortarStone) {
        if (level != null) {
            Optional<RecipeHolder<GrindingRecipe>> optionalRecipeHolder = this.quickCheck.getRecipeFor(new GrindingInput(this.getItems()), level);
            if (optionalRecipeHolder.isPresent()) {
                GrindingRecipe recipe = optionalRecipeHolder.get().value();
                if (!recipe.isStoneRequired() || (isPestleStone && isMortarStone)) {
                    this.hits++;
                    boolean finished = this.hits >= recipe.getNeededHits();
                    if (finished) {
                        this.hits = 0;
                        this.items.clear();
                        this.items.insertItem(0, recipe.getResult().copy());
                        level.playSound(null, this.getBlockPos(), SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundSource.BLOCKS, 1, 0.8f);
                        pestle.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                        this.forceTakeItem = true;
                    }else {
                        level.playSound(null, this.getBlockPos(), SoundEvents.CANDLE_PLACE, SoundSource.BLOCKS, 1, 0.75f);
                        float proba = 0.33f;
                        if (isMortarStone) proba -= 0.05f;
                        if (isPestleStone) proba -= 0.08f;
                        if (level.getRandom().nextFloat() <  proba)
                            pestle.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                    }
                    this.markUpdatedContent();
                }
            }else {
                this.hits = 0;
                this.markUpdated();
            }
        }
    }

    private void markUpdated() {
        this.setChanged();
        if (this.level != null)
            this.level.sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
    }

    public boolean hasRecipeResult() {
        return this.forceTakeItem;
    }

    public void markRecipeResultAsTaken() {
        this.forceTakeItem = false;
        this.markUpdatedContent();
    }

    private void markUpdatedContent() {
        this.markUpdated();
        this.updateItemsRenderPose();
    }

    public void updateItemsRenderPose() {
        float min = 0.3125f;
        float max = 0.6865f;
        if (this.level == null || !this.level.isClientSide) return;
        RandomSource random = this.level.getRandom();
        for (int i = 0; i < this.visualItemPosition.size(); i++) {
            if (this.items.getStackInSlot(i).isEmpty())
                this.visualItemPosition.set(i, Vec3.ZERO);
            else {
                float x = min + random.nextFloat() * (max - min);
                float y = min + random.nextFloat() * (max - min);
                float rot = random.nextFloat() * 360f;
                this.visualItemPosition.set(i, new Vec3(x, y, rot));
            }
        }
    }

    public NonNullList<Vec3> getItemsRenderPose() {
        return this.visualItemPosition;
    }
}
