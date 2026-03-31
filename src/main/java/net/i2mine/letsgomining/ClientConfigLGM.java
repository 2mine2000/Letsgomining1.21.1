package net.i2mine.letsgomining;

import net.i2mine.letsgomining.world.item.SingleDyedItem;
import net.neoforged.neoforge.common.ModConfigSpec;

public class ClientConfigLGM {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.EnumValue<SingleDyedItem.Mode> COLOR_TOOLTIPS = BUILDER
            .comment("The color tooltips mode\nCOLORED: show with its color; SIMPLE: show without color; OFF: doesn't show\ndefault: COLORED")
            .defineEnum("colorTooltips", SingleDyedItem.Mode.COLORED);

    static final ModConfigSpec SPEC = BUILDER.build();
}
