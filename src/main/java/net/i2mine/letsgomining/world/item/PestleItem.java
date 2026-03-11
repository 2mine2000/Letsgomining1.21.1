package net.i2mine.letsgomining.world.item;

import net.i2mine.letsgomining.tags.BlockTagsLGM;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class PestleItem extends TieredItem {
    private final boolean isStone;

    public PestleItem(Tier tier, Properties properties) {
        this(tier, properties, false);
    }

    public PestleItem(Tier tier, Properties properties, boolean isStone) {
        super(tier, properties);
        this.isStone = isStone;
    }

    @Override
    public boolean canAttackBlock(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, @NotNull Player player) {
        return !player.isCreative() || !state.is(BlockTagsLGM.MORTAR);
    }

    public boolean isStone() {
        return isStone;
    }
}
