package net.i2mine.letsgomining.world.item;

import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.i2mine.letsgomining.world.level.block.CageBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

public class CageItem extends BlockItem {
    public CageItem(Block block, Properties properties) {
        super(block, properties);
    }

    public InteractionResult onEntityInteraction(Level level, Player player, LivingEntity target, ItemStack stack) {
        if (level.isClientSide) return InteractionResult.PASS;
        float width = target.getBbWidth();
        float height = target.getBbHeight();

        if (width > CageBlock.MAX_ENTITY_WIDTH || height > CageBlock.MAX_ENTITY_HEIGHT) return InteractionResult.FAIL;
        BlockPos targetPos = target.blockPosition();
        boolean posReplaceable = level.getBlockState(targetPos).canBeReplaced();
        boolean aboveReplaceable = level.getBlockState(targetPos.above()).canBeReplaced();
        boolean relativeReplaceable = aboveReplaceable || level.getBlockState(targetPos.below()).canBeReplaced();

        if (posReplaceable && relativeReplaceable) {
            this.placeCage(level, targetPos, player, stack, aboveReplaceable);
            target.teleportTo(targetPos.getX() + 0.5, aboveReplaceable ? targetPos.getY() : targetPos.below().getY() + 0.0125, targetPos.getZ() + 0.5);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    private void placeCage(Level level, BlockPos pos, Player player, ItemStack stack, boolean placeAbove) {
        BlockState defaultState = BlocksLGM.CAGE.get().defaultBlockState();

        if (placeAbove) {
            level.setBlock(pos, defaultState.setValue(CageBlock.HALF, DoubleBlockHalf.LOWER), 3);
            level.setBlock(pos.above(), defaultState.setValue(CageBlock.HALF, DoubleBlockHalf.UPPER), 3);
        }else {
            level.setBlock(pos, defaultState.setValue(CageBlock.HALF, DoubleBlockHalf.UPPER), 3);
            level.setBlock(pos.below(), defaultState.setValue(CageBlock.HALF, DoubleBlockHalf.LOWER), 3);
        }
        this.playPlaceSound(level, defaultState, pos, player);
        stack.consume(1, player);
    }

    private void playPlaceSound(Level level, BlockState state, BlockPos pos, Player player) {
        SoundType soundtype = state.getSoundType(level, pos, player);
        level.playSound(
                null,
                pos,
                this.getPlaceSound(state, level, pos, player),
                SoundSource.BLOCKS,
                (soundtype.getVolume() + 1.0F) / 2.0F,
                soundtype.getPitch() * 0.8F
        );
    }
}
