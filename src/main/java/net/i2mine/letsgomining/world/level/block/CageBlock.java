package net.i2mine.letsgomining.world.level.block;

import com.mojang.serialization.MapCodec;
import net.i2mine.letsgomining.ServerConfigLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.level.block.entity.CageBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class CageBlock extends BaseEntityBlock {
    public static final MapCodec<CageBlock> CODEC = simpleCodec(CageBlock::new);
    public static final float MAX_ENTITY_WIDTH = 0.875f;
    public static final float MAX_ENTITY_HEIGHT = 1.975f;
    public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private static final VoxelShape BARS = Shapes.or(box(0, 0, 0, 2, 16, 16), box(14, 0, 0, 16, 16, 16), box(0, 0, 0, 16, 16, 2), box(0, 0, 14, 16, 16, 16));
    private static final VoxelShape LOWER_SHAPE = Shapes.or(BARS, box(0, 0, 0, 16, 0.2, 16));
    private static final VoxelShape UPPER_SHAPE = Shapes.or(BARS, box(0, 15.8, 0, 16, 16, 16));

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    public CageBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(HALF, DoubleBlockHalf.LOWER).setValue(WATERLOGGED, false));
    }

    protected List<LivingEntity> getAllEntitiesInside(Level level, BlockPos pos) {
        AABB box = new AABB(pos.getX()+0.125, pos.getY() + 0.0125, pos.getZ()+0.125, pos.getX()+0.875, pos.getY()+1.9875, pos.getZ()+0.875);
        return level.getEntitiesOfClass(LivingEntity.class, box);
    }

    protected boolean captureEntity(Level level, BlockPos pos, ItemStack stack) {
        List<LivingEntity> entities = this.getAllEntitiesInside(level, pos);

        for (LivingEntity entity : entities) {
            if (!(entity instanceof Player) && isEntityBbSmallEnough(entity)) {
                CompoundTag tag = new CompoundTag();
                entity.save(tag);
                stack.set(DataComponents.ENTITY_DATA, CustomData.of(tag));
                stack.set(DataComponents.MAX_STACK_SIZE, 1);
                stack.set(DataComponents.ITEM_NAME, Component.translatable("block.lgm.cage.entity", entity.hasCustomName() ? Objects.requireNonNull(entity.getCustomName()).copy().withStyle(ChatFormatting.ITALIC) : entity.getName()));
                entity.discard();
                return true;
            }
        }
        return false;
    }

    protected Entity rebuildEntityFromComponent(Level level, BlockPos pos, ItemStack stack) {
        CustomData entityData = stack.get(DataComponents.ENTITY_DATA);

        if (entityData != null) {
            CompoundTag tag = entityData.copyTag();

            return EntityType.loadEntityRecursive(tag, level, e-> {
                if (pos != null)
                    e.teleportTo(pos.getX()+0.5, pos.getY()+0.0125, pos.getZ()+0.5);
                return e;
            });
        }return null;
    }

    protected void loadCapturedEntity(Level level, BlockPos pos, ItemStack stack) {
        Entity entity = this.rebuildEntityFromComponent(level, pos, stack);
        if (entity != null)
            level.addFreshEntity(entity);
    }

    public static boolean isEntityBbSmallEnough(Entity entity) {
        return entity.getBbWidth() <= MAX_ENTITY_WIDTH && entity.getBbHeight() <= MAX_ENTITY_HEIGHT;
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        Level level = context.getLevel();

        FluidState fluidstate = level.getFluidState(pos);

        if (context.getClickedFace() == Direction.DOWN || !level.getBlockState(pos.above()).canBeReplaced(context)) {
            if (pos.getY() < level.getMaxBuildHeight() && level.getBlockState(pos.below()).canBeReplaced(context))
                return this.defaultBlockState().setValue(WATERLOGGED, fluidstate.is(Fluids.WATER)).setValue(HALF, DoubleBlockHalf.UPPER);
        }
        else if (pos.getY() < level.getMaxBuildHeight()-1)
            return this.defaultBlockState().setValue(WATERLOGGED, fluidstate.is(Fluids.WATER) || level.getFluidState(pos.above()).is(Fluids.WATER)).setValue(HALF, DoubleBlockHalf.LOWER);

        return null;
    }

    @Override
    protected @NotNull BlockState updateShape(BlockState state, @NotNull Direction facing, @NotNull BlockState facingState, @NotNull LevelAccessor level, @NotNull BlockPos pos, @NotNull BlockPos facingPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        DoubleBlockHalf doubleblockhalf = state.getValue(HALF);
        if ((facing == Direction.UP && doubleblockhalf == DoubleBlockHalf.LOWER) || (facing == Direction.DOWN && doubleblockhalf == DoubleBlockHalf.UPPER)) {
            if (!(facingState.getBlock() instanceof CageBlock) || facingState.getValue(HALF) == doubleblockhalf) {
                return Blocks.AIR.defaultBlockState();
            }
        }return state;
    }

    @Override
    public void setPlacedBy(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state, @Nullable LivingEntity placer, @NotNull ItemStack stack) {
        BlockEntity entity = level.getBlockEntity(pos);
        if (placer != null && entity instanceof CageBlockEntity cage) cage.setOwner(placer.getUUID());
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            BlockPos above = pos.above();
            level.setBlock(above, state.setValue(HALF, DoubleBlockHalf.UPPER).setValue(WATERLOGGED, level.getFluidState(above).is(Fluids.WATER)), 3);
            if (placer != null && level.getBlockEntity(above) instanceof CageBlockEntity cage) cage.setOwner(placer.getUUID());
        }
        else{
            BlockPos below = pos.below();
            level.setBlock(below, state.setValue(HALF, DoubleBlockHalf.LOWER).setValue(WATERLOGGED, level.getFluidState(below).is(Fluids.WATER) || level.getFluidState(pos).is(Fluids.WATER)), 3);
            if (placer != null && level.getBlockEntity(below) instanceof CageBlockEntity cage) cage.setOwner(placer.getUUID());
        }

        if (!level.isClientSide) {
            this.loadCapturedEntity(level, pos, stack);
        }
    }

    @Override
    public @NotNull BlockState playerWillDestroy(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull Player player) {
        boolean playerInside = isEntityInside(player, state, pos);
        boolean isCreative = player.isCreative();
        boolean isOwner = isOwner(level, pos, player);

        if (!level.isClientSide) {
            boolean isLower = state.getValue(HALF) == DoubleBlockHalf.LOWER;
            BlockPos lowerPos = isLower ? pos : pos.below();
            BlockState lowerState = isLower ? state : level.getBlockState(lowerPos);

            if (isLower || (lowerState.getBlock() instanceof CageBlock && lowerState.getValue(HALF) == DoubleBlockHalf.LOWER)) {
                ItemStack drop = ItemsLGM.CAGE.toStack();
                boolean captured = false;
                boolean correctTool = player.hasCorrectToolForDrops(state, level, pos);

                if (!playerInside) {
                    if (!player.isShiftKeyDown() && (isCreative || correctTool))
                        captured = this.captureEntity(level, lowerPos, drop);
                }

                boolean correctContext = !isCreative && correctTool;
                boolean shouldDrop = !playerInside ? correctContext : ((!ServerConfigLGM.CAGE_TRAPS_PLAYERS.get() || isOwner) && correctContext);
                if (captured || shouldDrop)
                    popResource(level, lowerPos, drop);
            }
        }
        return (ServerConfigLGM.CAGE_TRAPS_PLAYERS.get() && playerInside && !isCreative && !isOwner) ? state : super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public boolean onDestroyedByPlayer(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player, boolean willHarvest, @NotNull FluidState fluid) {
        boolean isOwner = isOwner(level, pos, player);
        if (ServerConfigLGM.CAGE_TRAPS_PLAYERS.get() && isEntityInside(player, state, pos) && !player.isCreative() && !isOwner) return false;
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    public boolean isOwner(Level level, BlockPos pos, Player player) {
        if (level.getBlockEntity(pos) instanceof CageBlockEntity cage) {
            UUID owner = cage.getOwner();
            return owner == null || player.getUUID().equals(owner);
        }
        return false;
    }

    public static boolean isEntityInside(Entity entity, BlockState state, BlockPos pos) {
        BlockPos entityPos = entity.blockPosition();
        return entityPos.equals(pos) || entityPos.equals(state.getValue(HALF) == DoubleBlockHalf.LOWER ? pos.above() : pos.below());
    }

    @Override
    protected @NotNull RenderShape getRenderShape(@NotNull BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected @NotNull VoxelShape getShape(BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return state.getValue(HALF) == DoubleBlockHalf.LOWER ? LOWER_SHAPE : UPPER_SHAPE;
    }

    @Override
    protected @NotNull FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return !state.getValue(WATERLOGGED) && super.propagatesSkylightDown(state, level, pos);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HALF, WATERLOGGED);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new CageBlockEntity(pos, state);
    }
}
