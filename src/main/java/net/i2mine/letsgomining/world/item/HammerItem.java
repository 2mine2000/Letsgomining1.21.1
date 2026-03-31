package net.i2mine.letsgomining.world.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class HammerItem extends PickaxeItem {
    public HammerItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    public HammerItem(Tier tier, Properties properties, float attackDamage, float attackSpeed) {
        super(tier, properties.attributes(createAttributes(tier, attackDamage, attackSpeed)));
    }

    @Override
    public boolean mineBlock(@NotNull ItemStack stack, Level level, @NotNull BlockState state, @NotNull BlockPos pos, @NotNull LivingEntity miningEntity) {
        if (!level.isClientSide && miningEntity instanceof Player player) {

            Direction face = player.getNearestViewDirection();

            for (BlockPos pos1 : this.get3x3Positions(pos, face)) {
                if (!pos1.equals(pos)) {
                    BlockState posState = level.getBlockState(pos1);
                    boolean correctTool = player.hasCorrectToolForDrops(posState, level, pos1);
                    boolean creative = player.isCreative();
                    boolean replaceable = posState.canBeReplaced();

                    if (correctTool || replaceable || creative) {
                        if (level.destroyBlock(pos1, correctTool && !creative, miningEntity) && !replaceable)
                            stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(player.getUsedItemHand()));
                    }
                }
            }

        }

        return super.mineBlock(stack, level, state, pos, miningEntity);
    }

    private List<BlockPos> get3x3Positions(BlockPos center, Direction direction) {
        List<BlockPos> positions = new ArrayList<>();
        for (int x = -1; x <= 1; x++)
            for (int y = -1; y <= 1; y++) {
                switch (direction.getAxis()) {
                    case X -> positions.add(center.relative(Direction.Axis.Z, x).relative(Direction.Axis.Y, y));
                    case Y -> positions.add(center.relative(Direction.Axis.X, x).relative(Direction.Axis.Z, y));
                    case Z -> positions.add(center.relative(Direction.Axis.X, x).relative(Direction.Axis.Y, y));
                }
            }
        return positions;
    }

    @Override
    public int getMaxStackSize(@NotNull ItemStack stack) {
        return 1;
    }

    @Override
    public int getMaxDamage(@NotNull ItemStack stack) {
        return super.getMaxDamage(stack) * 3;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltips, @NotNull TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltips, tooltipFlag);
        tooltips.add(Component.translatable("item.lgm.tooltip.hammer").withStyle(ChatFormatting.GRAY));
    }
}
