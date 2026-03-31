package net.i2mine.letsgomining;

import net.neoforged.neoforge.common.ModConfigSpec;


public class ServerConfigLGM {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue CAGE_TRAPS_PLAYERS = BUILDER
            .comment("Whether players can be trapped in a cage\ndefault: false")
            .define("cageTrapsPlayers", false);

    static final ModConfigSpec SPEC = BUILDER.build();
}
