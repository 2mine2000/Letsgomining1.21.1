package net.i2mine.letsgomining.tags;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ItemTagsLGM {
    public static TagKey<Item> EXAMPLITE_ORES = bind("examplite_ores");

    public static class C {
        public static TagKey<Item> ORES_EXAMPLITE = bind("ores/examplite");
        public static TagKey<Item> RAW_MATERIALS_EXAMPLITE = bind("raw_materials/examplite");
        public static TagKey<Item> GEMS_EXAMPLITE = bind("gems/examplite");

        //Binding
        private static TagKey<Item> bind(String path) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
        }
    }

    //Binding
    private static TagKey<Item> bind(String path) {
        return TagKey.create(Registries.ITEM, LGM.resourceLocation(path));
    }

    private static TagKey<Item> create(ResourceLocation location) {
        return TagKey.create(Registries.ITEM, location);
    }
}
