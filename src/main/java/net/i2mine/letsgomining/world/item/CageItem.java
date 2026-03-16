package net.i2mine.letsgomining.world.item;

import net.i2mine.letsgomining.ConfigLGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.i2mine.letsgomining.world.level.block.CageBlock;
import net.i2mine.letsgomining.world.level.block.entity.CageBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

public class CageItem extends BlockItem {
    public CageItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        if (stack.has(DataComponents.ENTITY_DATA)) {
            CustomData customData = stack.get(DataComponents.ENTITY_DATA);
            if (customData != null) {
                CompoundTag tag = customData.copyTag();
                EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.parse(tag.getString("id")));
                tooltipComponents.add(Component.translatable("block.lgm.cage.tooltip.type", type.getDescription().copy().withStyle(ChatFormatting.GREEN)).withStyle(ChatFormatting.GRAY));
                Level level = context.level();
                if (level != null) {
                    if (tag.contains("CustomName")) {
                        MutableComponent name = Component.Serializer.fromJson(tag.getString("CustomName"), level.registryAccess());
                        if (name != null)
                            tooltipComponents.add(Component.translatable("block.lgm.cage.tooltip.name", name.withStyle(ChatFormatting.ITALIC)).withStyle(ChatFormatting.GRAY));
                    }
                    if (tag.contains("Owner")) {
                        Player player = level.getPlayerByUUID(tag.getUUID("Owner"));
                        tooltipComponents.add(Component.translatable("block.lgm.cage.tooltip.owner", player == null ? Component.translatable("block.lgm.cage.tooltip.unknown").withStyle(ChatFormatting.RED) : Component.literal(player.getGameProfile().getName()).withStyle(ChatFormatting.BOLD, ChatFormatting.AQUA)).withStyle(ChatFormatting.GRAY));
                    }
                }
            }
        }
    }

    public InteractionResult onEntityInteraction(Level level, Player player, LivingEntity target, ItemStack stack) {
        if (level.isClientSide) return InteractionResult.PASS;
        if (stack.has(DataComponents.ENTITY_DATA) || !CageBlock.isEntityBbSmallEnough(target) || (!ConfigLGM.CAGE_TRAPS_PLAYERS.get() && target instanceof Player)) return InteractionResult.FAIL;

        BlockPos targetPos = target.blockPosition();
        boolean posReplaceable = level.getBlockState(targetPos).canBeReplaced();
        boolean aboveReplaceable = level.getBlockState(targetPos.above()).canBeReplaced();
        boolean relativeReplaceable = aboveReplaceable || level.getBlockState(targetPos.below()).canBeReplaced();

        if (posReplaceable && relativeReplaceable) {
            this.placeCage(level, targetPos, player, stack, aboveReplaceable);
            target.teleportTo(targetPos.getX() + 0.5, (aboveReplaceable ? targetPos.getY() : targetPos.below().getY()) + 0.0125, targetPos.getZ() + 0.5);

            if (target instanceof Mob mob) {
                mob.setPersistenceRequired();
                mob.setNoAi(true);
            }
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
        UUID uuid = player.getUUID();
        if (level.getBlockEntity(pos) instanceof CageBlockEntity cage) cage.setOwner(uuid);
        if (level.getBlockEntity(placeAbove ? pos.above() : pos.below()) instanceof CageBlockEntity cage) cage.setOwner(uuid);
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
