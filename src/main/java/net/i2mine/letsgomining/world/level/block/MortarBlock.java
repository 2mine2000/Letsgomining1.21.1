package net.i2mine.letsgomining.world.level.block;

import com.mojang.serialization.MapCodec;
import net.i2mine.letsgomining.world.item.PestleItem;
import net.i2mine.letsgomining.world.level.block.entity.ItemStackHandler;
import net.i2mine.letsgomining.world.level.block.entity.MortarBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MortarBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {
    public static final int WOODEN_SIZE = 5;
    public static final int STONE_SIZE = 8;
    public static final MapCodec<MortarBlock> CODEC = simpleCodec(MortarBlock::new);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    protected static final VoxelShape MORTAR_AABB = box(3, 0, 3, 13, 7, 13);

    private final boolean isStone;

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    public MortarBlock(Properties properties) {
        this(properties, false);
    }

    public MortarBlock(Properties properties, boolean isStone) {
        super(properties);
        this.isStone = isStone;
        this.registerDefaultState(this.stateDefinition.any().setValue(WATERLOGGED, false));
    }

    @Override
    protected @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return MORTAR_AABB;
    }

    @Override
    protected @NotNull RenderShape getRenderShape(@NotNull BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected boolean canSurvive(@NotNull BlockState state, @NotNull LevelReader level, BlockPos pos) {
        return Block.canSupportCenter(level, pos.below(), Direction.UP);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());
        return this.defaultBlockState().setValue(WATERLOGGED, fluidstate.getType() == Fluids.WATER);
    }

    @Override
    protected @NotNull BlockState updateShape(@NotNull BlockState state, @NotNull Direction direction, @NotNull BlockState neighborState, @NotNull LevelAccessor level, @NotNull BlockPos pos, @NotNull BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return this.canSurvive(state, level, pos) ? super.updateShape(state, direction, neighborState, level, pos, neighborPos) : Blocks.AIR.defaultBlockState();
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new MortarBlockEntity(pos, state);
    }

    @Override
    protected void attack(@NotNull BlockState state, Level level, @NotNull BlockPos pos, @NotNull Player player) {
        if (level.isClientSide) return;
        ItemStack itemStack = player.getItemInHand(InteractionHand.MAIN_HAND);
        if (level.getBlockEntity(pos) instanceof MortarBlockEntity mortar && itemStack.getItem() instanceof PestleItem pestle)
            mortar.updateRecipe(player, level, itemStack, pestle.isStone(), this.isStone);
    }

    @Override
    protected @NotNull ItemInteractionResult useItemOn(@NotNull ItemStack stack, @NotNull BlockState state, Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof MortarBlockEntity mortar) {
            if (stack.isEmpty() || mortar.hasRecipeResult()) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            return placeItem(level, pos, player, stack, mortar) ? ItemInteractionResult.sidedSuccess(level.isClientSide) : ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected @NotNull InteractionResult useWithoutItem(@NotNull BlockState state, Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof MortarBlockEntity mortar) {
            takeItem(level, pos, player, mortar);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    @Override
    protected void onRemove(BlockState state, @NotNull Level level, @NotNull BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            BlockEntity blockentity = level.getBlockEntity(pos);
            if (blockentity instanceof MortarBlockEntity mortar)
                Containers.dropContents(level, pos, mortar.getStackHandler().getItems());
            super.onRemove(state, level, pos, newState, isMoving);
        }
    }

    public boolean isStone() {
        return isStone;
    }

    public static boolean placeItem(Level level, BlockPos pos, Player player, ItemStack stack, MortarBlockEntity mortar) {
        if (!level.isClientSide) {
            ItemStackHandler items = mortar.getStackHandler();
            for (int i = 0; i < items.getSlots(); i++) {
                ItemStack itemStack = items.getStackInSlot(i);
                if (itemStack.isEmpty()) {
                    items.insertItem(i, stack.consumeAndReturn(1, player));
                    level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS);
                    return true;
                }
            }
        }return false;
    }

    public static void takeItem(Level level, BlockPos pos, Player player, MortarBlockEntity mortar) {
        if (!level.isClientSide) {
            ItemStackHandler items = mortar.getStackHandler();
            for (int i = items.getSlots()-1; i >= 0; i--) {
                ItemStack itemStack = items.getStackInSlot(i);
                if (!itemStack.isEmpty()) {
                    itemStack = items.extractItem(i, itemStack.getCount());
                    if (!player.getInventory().add(itemStack))
                        player.drop(itemStack, false);
                    level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS);
                    if (mortar.hasRecipeResult()) {
                        mortar.markRecipeResultAsTaken();
                    }
                    return;
                }
            }
        }
    }

    @Override
    protected @NotNull FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, @NotNull BlockGetter reader, @NotNull BlockPos pos) {
        return !state.getValue(WATERLOGGED);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED);
    }
}
