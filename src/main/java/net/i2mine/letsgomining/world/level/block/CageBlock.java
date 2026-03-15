package net.i2mine.letsgomining.world.level.block;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class CageBlock extends Block {
    public static final MapCodec<CageBlock> CODEC = simpleCodec(CageBlock::new);
    public static final float MAX_ENTITY_WIDTH = 0.875f;
    public static final float MAX_ENTITY_HEIGHT = 1.975f;
    public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;
    public static final BooleanProperty UP = BlockStateProperties.UP;
    public static final BooleanProperty DOWN = BlockStateProperties.DOWN;
    public static final BooleanProperty NORTH = BlockStateProperties.NORTH;
    public static final BooleanProperty SOUTH = BlockStateProperties.SOUTH;
    public static final BooleanProperty EAST = BlockStateProperties.EAST;
    public static final BooleanProperty WEST = BlockStateProperties.WEST;
    private static final VoxelShape BARS = Shapes.or(box(0, 0, 0, 2, 16, 2), box(14, 0, 0, 16, 16, 2), box(0, 0, 14, 2, 16, 16), box(14, 0, 14, 16, 16, 16));

    private final Map<BlockState, VoxelShape> shapes;
    private final Map<BlockState, VoxelShape> collisionShapes;

    @Override
    protected @NotNull MapCodec<? extends Block> codec() {
        return CODEC;
    }

    public CageBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(HALF, DoubleBlockHalf.LOWER).setValue(UP, false).setValue(DOWN, false).setValue(NORTH, false).setValue(SOUTH, false).setValue(EAST, false).setValue(WEST, false));
        this.shapes = this.makeShapes(false);
        this.collisionShapes = this.makeShapes(true);
    }

    public Map<BlockState, VoxelShape> makeShapes(boolean isCollision) {
        double lowerPlateLimit = isCollision ? 0.2 : 2;
        double upperPlateLimit = isCollision ? 15.8 : 14;
        VoxelShape lowerBase = Shapes.or(BARS,
                box(0, 0, 0, 16, lowerPlateLimit, 2),
                box(0, 0, 0, 2, lowerPlateLimit, 16),
                box(14, 0, 0, 16, lowerPlateLimit, 16),
                box(0, 0, 14, 16, lowerPlateLimit, 16));
        VoxelShape upperBase = Shapes.or(BARS,
                box(0, upperPlateLimit, 0, 16, 16, 2),
                box(0, upperPlateLimit, 0, 2, 16, 16),
                box(14, upperPlateLimit, 0, 16, 16, 16),
                box(0, upperPlateLimit, 14, 16, 16, 16));
        VoxelShape barsNorth = box(2, 0, 0, 14, 16, 2);
        VoxelShape barsSouth = box(2, 0, 14, 14, 16, 16);
        VoxelShape barsEast = box(14, 0, 2, 16, 16, 14);
        VoxelShape barsWest = box(0, 0, 2, 2, 16, 14);
        VoxelShape lowerPlate = box(2, 0, 2, 14, lowerPlateLimit, 14);
        VoxelShape upperPlate = box(2, upperPlateLimit, 2, 14, 16, 14);

        ImmutableMap.Builder<BlockState, VoxelShape> builder = ImmutableMap.builder();

        for (DoubleBlockHalf half : HALF.getPossibleValues()) {
            for (boolean up : UP.getPossibleValues()) {
                for (boolean down : DOWN.getPossibleValues()) {
                    for (boolean north : NORTH.getPossibleValues()) {
                        for (boolean south : SOUTH.getPossibleValues()) {
                            for (boolean east : EAST.getPossibleValues()) {
                                for (boolean west : WEST.getPossibleValues()) {
                                    VoxelShape shape = half == DoubleBlockHalf.LOWER ? lowerBase : upperBase;
                                    if (!up && half == DoubleBlockHalf.UPPER) shape = Shapes.or(shape, upperPlate);
                                    if (!down && half == DoubleBlockHalf.LOWER) shape = Shapes.or(shape, lowerPlate);
                                    if (!north) shape = Shapes.or(shape, barsNorth);
                                    if (!south) shape = Shapes.or(shape, barsSouth);
                                    if (!east) shape = Shapes.or(shape, barsEast);
                                    if (!west) shape = Shapes.or(shape, barsWest);
                                    BlockState state = this.defaultBlockState()
                                            .setValue(HALF, half)
                                            .setValue(UP, up)
                                            .setValue(DOWN, down)
                                            .setValue(NORTH, north)
                                            .setValue(SOUTH, south)
                                            .setValue(EAST, east)
                                            .setValue(WEST, west);
                                    builder.put(state, shape);
                                }
                            }
                        }
                    }
                }
            }
        }
        return builder.build();
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos blockPos = context.getClickedPos();
        Level level = context.getLevel();

        if (context.getClickedFace() == Direction.DOWN || !level.getBlockState(blockPos.above()).canBeReplaced(context)) {
            if (blockPos.getY() < level.getMaxBuildHeight() && level.getBlockState(blockPos.below()).canBeReplaced(context))
                return this.defaultBlockState().setValue(HALF, DoubleBlockHalf.UPPER);
        }
        else if (blockPos.getY() < level.getMaxBuildHeight()-1)
            return this.defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER);

        return null;
    }

    @Override
    protected @NotNull BlockState updateShape(BlockState state, @NotNull Direction facing, @NotNull BlockState facingState, @NotNull LevelAccessor level, @NotNull BlockPos pos, @NotNull BlockPos facingPos) {
        DoubleBlockHalf doubleblockhalf = state.getValue(HALF);
        if ((facing == Direction.UP && doubleblockhalf == DoubleBlockHalf.LOWER) || (facing == Direction.DOWN && doubleblockhalf == DoubleBlockHalf.UPPER)) {
            if (!(facingState.getBlock() instanceof CageBlock) || facingState.getValue(HALF) == doubleblockhalf) {
                return Blocks.AIR.defaultBlockState();
            }
            return state.setValue(UP, facingState.getValue(UP)).setValue(DOWN, facingState.getValue(DOWN)).setValue(NORTH, facingState.getValue(NORTH)).setValue(SOUTH, facingState.getValue(SOUTH)).setValue(EAST, facingState.getValue(EAST)).setValue(WEST, facingState.getValue(WEST));
        }return state;
    }

    @Override
    public void setPlacedBy(@NotNull Level level, @NotNull BlockPos pos, BlockState state, @Nullable LivingEntity placer, @NotNull ItemStack stack) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER)
            level.setBlock(pos.above(), state.setValue(HALF, DoubleBlockHalf.UPPER), 3);
        else level.setBlock(pos.below(), state.setValue(HALF, DoubleBlockHalf.LOWER), 3);
    }

    @Override
    public @NotNull BlockState playerWillDestroy(Level level, @NotNull BlockPos pos, @NotNull BlockState state, @NotNull Player player) {
        if (!level.isClientSide && (player.isCreative() || !player.hasCorrectToolForDrops(state, level, pos))) {
            preventDropFromBottomPart(level, pos, state, player);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    //Copy of DoublePlantBlock$preventDropFromBottomPart
    protected static void preventDropFromBottomPart(Level level, BlockPos pos, BlockState state, Player player) {
        DoubleBlockHalf doubleblockhalf = state.getValue(HALF);
        if (doubleblockhalf == DoubleBlockHalf.UPPER) {
            BlockPos blockpos = pos.below();
            BlockState blockstate = level.getBlockState(blockpos);
            if (blockstate.is(state.getBlock()) && blockstate.getValue(HALF) == DoubleBlockHalf.LOWER) {
                BlockState blockstate1 = blockstate.getFluidState().is(Fluids.WATER) ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState();
                level.setBlock(blockpos, blockstate1, 35);
                level.levelEvent(player, 2001, blockpos, Block.getId(blockstate));
            }
        }
    }

    @Override
    public boolean onDestroyedByPlayer(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player, boolean willHarvest, @NotNull FluidState fluid) {
        if (isEntityInside(player, state, pos) && !player.isCreative()) return false;
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    @Override
    protected @NotNull InteractionResult useWithoutItem(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player, @NotNull BlockHitResult hitResult) {
        boolean isInside = isEntityInside(player, state, pos);
        if (!player.isCreative() && isInside) return InteractionResult.PASS;

        Direction direction = hitResult.getDirection();
        boolean opposite = (isInside && !player.isShiftKeyDown()) || (!isInside && player.isShiftKeyDown());
        level.setBlock(pos, this.cycle(state, opposite ? direction.getOpposite() : direction), 10);

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private BlockState cycle(BlockState state, Direction face) {
        return switch (face) {
            case DOWN -> state.setValue(DOWN, !state.getValue(DOWN));
            case UP -> state.setValue(UP, !state.getValue(UP));
            case NORTH -> state.setValue(NORTH, !state.getValue(NORTH));
            case SOUTH -> state.setValue(SOUTH, !state.getValue(SOUTH));
            case WEST -> state.setValue(WEST, !state.getValue(WEST));
            case EAST -> state.setValue(EAST, !state.getValue(EAST));
        };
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
    protected @NotNull VoxelShape getCollisionShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return this.collisionShapes.get(state);
    }

    @Override
    protected @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return this.shapes.get(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HALF, UP, DOWN, NORTH, SOUTH, EAST, WEST);
    }
}
