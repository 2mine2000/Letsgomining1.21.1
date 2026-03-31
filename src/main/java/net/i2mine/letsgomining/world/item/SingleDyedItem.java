package net.i2mine.letsgomining.world.item;

import net.i2mine.letsgomining.ClientConfigLGM;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

public class SingleDyedItem extends Item {
    private final DyeColor color;

    public SingleDyedItem(Properties properties, DyeColor color) {
        super(properties.component(DataComponents.BASE_COLOR, color));
        this.color = color;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltips, @NotNull TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltips, tooltipFlag);
        Mode mode = ClientConfigLGM.COLOR_TOOLTIPS.get();
        if (mode.shouldShow()) {
            if (mode.shouldColor())
                tooltips.add(Component.translatable("item.lgm.tooltip." + this.color.getName()).withColor(this.color.getTextColor()));
            else tooltips.add(Component.translatable("item.lgm.tooltip." + this.color.getName()).withStyle(ChatFormatting.GRAY));
        }
    }

    public DyeColor getColor() {
        return this.color;
    }

    public static int getColor(ItemStack stack) {
        if (stack.has(DataComponents.BASE_COLOR)) {
            return Objects.requireNonNull(stack.get(DataComponents.BASE_COLOR)).getTextColor();
        }return 0;
    }

    public enum Mode {
        COLORED("Colored"),
        SIMPLE("Simple"),
        OFF("Off");

        private final String displayName;

        Mode(String displayName) {
            this.displayName = displayName;
        }

        public boolean shouldShow() {
            return this == COLORED || this == SIMPLE;
        }

        public boolean shouldColor() {
            return this == COLORED;
        }

        @Override
        public String toString() {
            return this.displayName;
        }
    }
}
