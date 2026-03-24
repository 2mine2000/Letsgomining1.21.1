package net.i2mine.letsgomining.tags;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class BlockTagsLGM {
    //public static TagKey<Block> EXAMPLITE_ORES = bind("examplite_ores");
    public static TagKey<Block> EMBERIUM_ORES = bind("emberium_ores");
    public static TagKey<Block> MORTAR = bind("mortar");
    public static TagKey<Block> MORTAR_STONE = bind("mortar_stone");

    public static class C {
        //public static TagKey<Block> ORES_EXAMPLITE = bind("ores/examplite");
        public static TagKey<Block> ORES_EMBERIUM = bind("ores/emberium");

        //Binding
        private static TagKey<Block> bind(String path) {
            return create(ResourceLocation.fromNamespaceAndPath("c", path));
        }
    }

    //Binding
    private static TagKey<Block> bind(String path) {
        return create(LGM.resourceLocation(path));
    }

    private static TagKey<Block> create(ResourceLocation location) {
        return TagKey.create(Registries.BLOCK, location);
    }
}
