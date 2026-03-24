package net.i2mine.letsgomining.tags;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ItemTagsLGM {
    //public static TagKey<Item> EXAMPLITE_ORES = bind("examplite_ores");
    public static TagKey<Item> EMBERIUM_ORES = bind("emberium_ores");
    public static TagKey<Item> MORTAR = bind("mortar");
    public static TagKey<Item> MORTAR_STONE = bind("mortar_stone");
    public static TagKey<Item> PESTLE = bind("pestle");
    public static TagKey<Item> PESTLE_STONE = bind("pestle_stone");
    public static TagKey<Item> HAMMER = bind("hammer");

    public static class C {
        //public static TagKey<Item> ORES_EXAMPLITE = bind("ores/examplite");
        public static TagKey<Item> ORES_EMBERIUM = bind("ores/emberium");
        //public static TagKey<Item> RAW_MATERIALS_EXAMPLITE = bind("raw_materials/examplite");
        public static TagKey<Item> RAW_MATERIALS_EMBERIUM = bind("raw_materials/emberium");
        //public static TagKey<Item> GEMS_EXAMPLITE = bind("gems/examplite");
        public static TagKey<Item> INGOTS_EMBERIUM = bind("ingots/emberium");
        public static TagKey<Item> TOOLS_PESTLE = bind("tools/pestle");
        public static TagKey<Item> TOOLS_HAMMER = bind("tools/hammer");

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
