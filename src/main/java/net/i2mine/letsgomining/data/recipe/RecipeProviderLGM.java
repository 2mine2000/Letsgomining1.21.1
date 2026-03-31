package net.i2mine.letsgomining.data.recipe;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.tags.ItemTagsLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.item.SingleDyedItem;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class RecipeProviderLGM extends RecipeProvider implements IConditionBuilder {
    public RecipeProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    private void crafting(Map<RecipeBuilder, String> recipes, String path) {
        mortar(recipes, path, Items.STRIPPED_OAK_LOG, Items.OAK_SLAB, ItemsLGM.OAK_MORTAR);
        mortar(recipes, path, Items.STRIPPED_SPRUCE_LOG, Items.SPRUCE_SLAB, ItemsLGM.SPRUCE_MORTAR);
        mortar(recipes, path, Items.STRIPPED_BIRCH_LOG, Items.BIRCH_SLAB, ItemsLGM.BIRCH_MORTAR);
        mortar(recipes, path, Items.STRIPPED_JUNGLE_LOG, Items.JUNGLE_SLAB, ItemsLGM.JUNGLE_MORTAR);
        mortar(recipes, path, Items.STRIPPED_ACACIA_LOG, Items.ACACIA_SLAB, ItemsLGM.ACACIA_MORTAR);
        mortar(recipes, path, Items.STRIPPED_DARK_OAK_LOG, Items.DARK_OAK_SLAB, ItemsLGM.DARK_OAK_MORTAR);
        mortar(recipes, path, Items.STRIPPED_MANGROVE_LOG, Items.MANGROVE_SLAB, ItemsLGM.MANGROVE_MORTAR);
        mortar(recipes, path, Items.STRIPPED_CHERRY_LOG, Items.CHERRY_SLAB, ItemsLGM.CHERRY_MORTAR);
        mortar(recipes, path, Items.STRIPPED_BAMBOO_BLOCK, Items.BAMBOO_SLAB, ItemsLGM.BAMBOO_MORTAR);
        mortar(recipes, path, Items.STRIPPED_CRIMSON_STEM, Items.CRIMSON_SLAB, ItemsLGM.CRIMSON_MORTAR);
        mortar(recipes, path, Items.STRIPPED_WARPED_STEM, Items.WARPED_SLAB, ItemsLGM.WARPED_MORTAR);
        stoneMortar(recipes, path, Items.CHISELED_STONE_BRICKS, Items.STONE_SLAB, ItemsLGM.STONE_MORTAR);
        stoneMortar(recipes, path, Items.DEEPSLATE, Items.POLISHED_DEEPSLATE_SLAB, ItemsLGM.DEEPSLATE_MORTAR);
        stoneMortar(recipes, path, Items.GRANITE, Items.POLISHED_GRANITE_SLAB, ItemsLGM.GRANITE_MORTAR);
        stoneMortar(recipes, path, Items.DIORITE, Items.POLISHED_DIORITE_SLAB, ItemsLGM.DIORITE_MORTAR);
        stoneMortar(recipes, path, Items.ANDESITE, Items.POLISHED_ANDESITE_SLAB, ItemsLGM.ANDESITE_MORTAR);
        stoneMortar(recipes, path, Items.TUFF, Items.POLISHED_TUFF_SLAB, ItemsLGM.TUFF_MORTAR);
        stoneMortar(recipes, path, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE_SLAB, ItemsLGM.BLACKSTONE_MORTAR);
        put(recipes, path, shaped(RecipeCategory.TOOLS, ItemsLGM.WOODEN_PESTLE).pattern("P").pattern("S").define('P', ItemTags.PLANKS).define('S', Tags.Items.RODS_WOODEN).unlockedBy("has_planks", has(ItemTags.PLANKS)));

        put(recipes, path, shapeless(RecipeCategory.FOOD, Items.BREAD, 3).requires(Tags.Items.CROPS_WHEAT).requires(Tags.Items.CROPS_WHEAT).requires(Tags.Items.CROPS_WHEAT).requires(Tags.Items.BUCKETS_MILK).group("bread").unlockedBy("has_milk", has(Tags.Items.BUCKETS_MILK)), "bread_triple");
        put(recipes, path, shapeless(RecipeCategory.FOOD, Items.BREAD).requires(Tags.Items.CROPS_WHEAT).requires(Tags.Items.CROPS_WHEAT).requires(Tags.Items.CROPS_WHEAT).group("bread").unlockedBy("has_milk", has(Tags.Items.BUCKETS_MILK)));

        put(recipes, path, shaped(RecipeCategory.MISC, ItemsLGM.CAGE)
                .pattern("BBB").pattern("III").pattern("BBB")
                .define('B', Items.IRON_BLOCK).define('I', Items.IRON_BARS)
                .unlockedBy("has_bars", has(Items.IRON_BARS)));

        hammer(recipes, path, ItemTags.PLANKS, ItemsLGM.WOODEN_HAMMER);
        hammer(recipes, path, ItemTags.STONE_TOOL_MATERIALS, ItemsLGM.STONE_HAMMER);
        hammer(recipes, path, Tags.Items.INGOTS_IRON, ItemsLGM.IRON_HAMMER);
        hammer(recipes, path, Tags.Items.INGOTS_GOLD, ItemsLGM.GOLDEN_HAMMER);
        hammer(recipes, path, Tags.Items.GEMS_DIAMOND, ItemsLGM.DIAMOND_HAMMER);

        put(recipes, path, shaped(RecipeCategory.TOOLS, ItemsLGM.FLARE_GUN)
                .pattern("NII").pattern("IN ")
                .define('N', Tags.Items.NUGGETS_IRON)
                .define('I', Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper_ingot", has(Tags.Items.INGOTS_COPPER)));

        flareBullet(recipes, path, ItemsLGM.WHITE_FLARE_BULLET.get(), Tags.Items.DYES_WHITE);
        flareBullet(recipes, path, ItemsLGM.LIGHT_GRAY_FLARE_BULLET.get(), Tags.Items.DYES_LIGHT_GRAY);
        flareBullet(recipes, path, ItemsLGM.GRAY_FLARE_BULLET.get(), Tags.Items.DYES_GRAY);
        flareBullet(recipes, path, ItemsLGM.BLACK_FLARE_BULLET.get(), Tags.Items.DYES_BLACK);
        flareBullet(recipes, path, ItemsLGM.BROWN_FLARE_BULLET.get(), Tags.Items.DYES_BROWN);
        flareBullet(recipes, path, ItemsLGM.RED_FLARE_BULLET.get(), Tags.Items.DYES_RED);
        flareBullet(recipes, path, ItemsLGM.ORANGE_FLARE_BULLET.get(), Tags.Items.DYES_ORANGE);
        flareBullet(recipes, path, ItemsLGM.YELLOW_FLARE_BULLET.get(), Tags.Items.DYES_YELLOW);
        flareBullet(recipes, path, ItemsLGM.LIME_FLARE_BULLET.get(), Tags.Items.DYES_LIME);
        flareBullet(recipes, path, ItemsLGM.GREEN_FLARE_BULLET.get(), Tags.Items.DYES_GREEN);
        flareBullet(recipes, path, ItemsLGM.CYAN_FLARE_BULLET.get(), Tags.Items.DYES_CYAN);
        flareBullet(recipes, path, ItemsLGM.LIGHT_BLUE_FLARE_BULLET.get(), Tags.Items.DYES_LIGHT_BLUE);
        flareBullet(recipes, path, ItemsLGM.BLUE_FLARE_BULLET.get(), Tags.Items.DYES_BLUE);
        flareBullet(recipes, path, ItemsLGM.PURPLE_FLARE_BULLET.get(), Tags.Items.DYES_PURPLE);
        flareBullet(recipes, path, ItemsLGM.MAGENTA_FLARE_BULLET.get(), Tags.Items.DYES_MAGENTA);
        flareBullet(recipes, path, ItemsLGM.PINK_FLARE_BULLET.get(), Tags.Items.DYES_PINK);
    }

    private void smelting(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, smelting(Ingredient.of(ItemsLGM.RAW_EMBERIUM), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 200, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_raw_emberium", has(ItemsLGM.RAW_EMBERIUM)),
                "emberium_ingot_from_raw_emberium");
        put(recipes, path, smelting(Ingredient.of(ItemsLGM.EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 200, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_emberium_ore", has(ItemsLGM.EMBERIUM_ORE)),
                "emberium_ingot_from_emberium_ore");
        put(recipes, path, smelting(Ingredient.of(ItemsLGM.DEEPSLATE_EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 200, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_deepslate_emberium_ore", has(ItemsLGM.DEEPSLATE_EMBERIUM_ORE)),
                "emberium_ingot_from_deepslate_emberium_ore");
    }

    private void blasting(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, blasting(Ingredient.of(ItemsLGM.RAW_EMBERIUM), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 100, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_raw_emberium", has(ItemsLGM.RAW_EMBERIUM)),
                "emberium_ingot_from_raw_emberium");
        put(recipes, path, blasting(Ingredient.of(ItemsLGM.EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 100, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_emberium_ore", has(ItemsLGM.EMBERIUM_ORE)),
                "emberium_ingot_from_emberium_ore");
        put(recipes, path, blasting(Ingredient.of(ItemsLGM.DEEPSLATE_EMBERIUM_ORE), RecipeCategory.MISC, ItemsLGM.EMBERIUM_INGOT, 100, 1.0f)
                .group("emberium_ingot")
                .unlockedBy("has_deepslate_emberium_ore", has(ItemsLGM.DEEPSLATE_EMBERIUM_ORE)),
                "emberium_ingot_from_deepslate_emberium_ore");
    }

    private void smithing(RecipeOutput recipes, String path) {
        smithingTransform(recipes, path, Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ItemsLGM.DIAMOND_HAMMER),
                Ingredient.of(Tags.Items.INGOTS_NETHERITE), RecipeCategory.TOOLS, ItemsLGM.NETHERITE_HAMMER,
                b->b.unlocks("has_netherite_ingot", has(Tags.Items.INGOTS_NETHERITE)));
    }

    private void submerging(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT_COLD), ItemsLGM.EMBERIUM_INGOT)
                .fluid(FluidTags.LAVA)
                .time(300),
                "emberium_ingot_from_cold");
        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT), ItemsLGM.EMBERIUM_INGOT_HOT)
                .fluid(FluidTags.LAVA)
                .time(300));
        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT_HOT), ItemsLGM.EMBERIUM_INGOT)
                .fluid(FluidTags.WATER)
                .time(240),
                "emberium_ingot_from_hot");
        put(recipes, path, submerging(Ingredient.of(ItemsLGM.EMBERIUM_INGOT), ItemsLGM.EMBERIUM_INGOT_COLD)
                .fluid(FluidTags.WATER)
                .time(240));
    }

    private void grinding(Map<RecipeBuilder, String> recipes, String path) {
        put(recipes, path, grinding(ItemsLGM.STONE_COMPOUND)
                .requires(ItemTags.STONE_TOOL_MATERIALS, 4)
                .requires(Tags.Items.NUGGETS)
                .hits(40));
        put(recipes, path, grinding(ItemsLGM.STONE_COMPOUND)
                .requires(ItemTags.STONE_TOOL_MATERIALS, 2)
                .requires(Tags.Items.NUGGETS)
                .requireStone()
                .hits(20),
                "stone_compound_better");
        put(recipes, path, grinding(ItemsLGM.STONE_PESTLE)
                .requires(ItemsLGM.STONE_COMPOUND, 4)
                .requires(ItemTags.STONE_BUTTONS, 2)
                .hits(60));
        put(recipes, path, grinding(ItemsLGM.STONE_PESTLE)
                .requires(ItemsLGM.STONE_COMPOUND, 2)
                .requires(ItemTags.STONE_BUTTONS)
                .requireStone()
                .hits(30),
                "stone_pestle_better");

        put(recipes, path, grinding(Items.SLIME_BALL)
                .requires(Tags.Items.CROPS_WHEAT).requires(Items.KELP).requires(Tags.Items.EGGS)
                .hits(12));
        put(recipes, path, grinding(Items.GUNPOWDER, 2)
                .requires(Tags.Items.DUSTS_REDSTONE, 2).requires(Items.BONE_MEAL, 2).requires(ItemTags.COALS)
                .requireStone()
                .hits(24));
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        Map<RecipeBuilder, String> recipes = new HashMap<>();
        this.crafting(recipes, "crafting");
        this.smelting(recipes, "smelting");
        this.blasting(recipes, "blasting");
        this.submerging(recipes, "submerging");
        this.grinding(recipes, "grinding");
        for (RecipeBuilder builder : recipes.keySet()) {
            String id = recipes.get(builder);
            if (id.isEmpty()) builder.save(recipeOutput);
            else builder.save(recipeOutput, LGM.resourceLocation(id));
        }
        this.smithing(recipeOutput, "smithing");
    }

    //Templates

    private static void mortar(Map<RecipeBuilder, String> recipes, String path, ItemLike block, ItemLike slab, ItemLike out) {
        put(recipes, path, shaped(RecipeCategory.MISC, out)
                .pattern("S S").pattern("BSB")
                .define('S', slab).define('B', block)
                .group("mortar")
                .unlockedBy("has_" + BuiltInRegistries.ITEM.getKey(block.asItem()).getPath(), has(block)));
    }

    private static void stoneMortar(Map<RecipeBuilder, String> recipes, String path, ItemLike block, ItemLike slab, ItemLike out) {
        put(recipes, path, shaped(RecipeCategory.MISC, out)
                .pattern("SCS").pattern("BSB")
                .define('S', slab).define('C', ItemsLGM.STONE_COMPOUND).define('B', block)
                .group("mortar")
                .unlockedBy("has_" + BuiltInRegistries.ITEM.getKey(block.asItem()).getPath(), has(block)));
    }

    private static void hammer(Map<RecipeBuilder, String> recipes, String path, TagKey<Item> material, ItemLike out) {
        put(recipes, path, shaped(RecipeCategory.TOOLS, out)
                .pattern("MMM").pattern("MHM").pattern(" H ")
                .define('M', material).define('H', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_" + material.location().getPath(), has(material)));
    }

    private static void flareBullet(Map<RecipeBuilder, String> recipes, String path, SingleDyedItem bullet, TagKey<Item> dye) {
        String color = bullet.getColor().getName();
        System.out.println(BuiltInRegistries.ITEM.getOrCreateTag(ItemTagsLGM.FLARE_BULLET).stream()
                .map(i->i.value().getDefaultInstance())
                .filter(i->!i.is(bullet)).toList());
        put(recipes, path, shapeless(RecipeCategory.TOOLS, bullet)
                .requires(Tags.Items.INGOTS_COPPER).requires(Tags.Items.GUNPOWDERS).requires(dye)
                .group("flare")
                .unlockedBy("has_copper_ingot", has(Tags.Items.INGOTS_COPPER)),
                "flare_bullet/" + color);

        List<SingleDyedItem> bullets = new ArrayList<>(List.of(ItemsLGM.WHITE_FLARE_BULLET.get(), ItemsLGM.LIGHT_GRAY_FLARE_BULLET.get(), ItemsLGM.GRAY_FLARE_BULLET.get(), ItemsLGM.BLACK_FLARE_BULLET.get(), ItemsLGM.BROWN_FLARE_BULLET.get(), ItemsLGM.RED_FLARE_BULLET.get(), ItemsLGM.ORANGE_FLARE_BULLET.get(), ItemsLGM.YELLOW_FLARE_BULLET.get(), ItemsLGM.LIME_FLARE_BULLET.get(), ItemsLGM.GREEN_FLARE_BULLET.get(), ItemsLGM.CYAN_FLARE_BULLET.get(), ItemsLGM.LIGHT_BLUE_FLARE_BULLET.get(), ItemsLGM.BLUE_FLARE_BULLET.get(), ItemsLGM.PURPLE_FLARE_BULLET.get(), ItemsLGM.MAGENTA_FLARE_BULLET.get(), ItemsLGM.PINK_FLARE_BULLET.get()));
        bullets.remove(bullet);

        Ingredient i = Ingredient.of(bullets.stream().filter(b->b!=bullet).map(Item::getDefaultInstance).toArray(ItemStack[]::new));
        if (i.isEmpty()) return;

        put(recipes, path, shapeless(RecipeCategory.TOOLS, bullet)
                .requires(i).requires(dye)
                .group("flare_dye")
                .unlockedBy("has_" + color + "_dye", has(dye)),
                "flare_bullet/" + color + "_dye");
    }

    //Recipes

    private static void put(Map<RecipeBuilder, String> recipes, RecipeBuilder builder, String id) {
        recipes.put(builder, id);
    }

    private static void put(Map<RecipeBuilder, String> recipes, RecipeBuilder builder) {
        put(recipes, builder, "");
    }

    private static void put(Map<RecipeBuilder, String> recipes, String path, RecipeBuilder builder, String id) {
        put(recipes, builder, String.format("%s/%s", path, id));
    }

    private static void put(Map<RecipeBuilder, String> recipes, String path, RecipeBuilder builder) {
        put(recipes, builder, String.format("%s/%s", path, getDefaultRecipeId(builder.getResult())));
    }

    private static ShapedRecipeBuilder shaped(RecipeCategory category, ItemLike result) {
        return ShapedRecipeBuilder.shaped(category, result);
    }

    private static ShapedRecipeBuilder shaped(RecipeCategory category, ItemLike result, int count) {
        return ShapedRecipeBuilder.shaped(category, result, count);
    }

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemLike result) {
        return ShapelessRecipeBuilder.shapeless(category, result);
    }

    private static ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemLike result, int count) {
        return ShapelessRecipeBuilder.shapeless(category, result, count);
    }

    private static SimpleCookingRecipeBuilder smelting(Ingredient input, RecipeCategory category, ItemLike result, int time, float xp) {
        return SimpleCookingRecipeBuilder.smelting(input, category, result, xp, time);
    }

    private static SimpleCookingRecipeBuilder blasting(Ingredient input, RecipeCategory category, ItemLike result, int time, float xp) {
        return SimpleCookingRecipeBuilder.blasting(input, category, result, xp, time);
    }

    private static void smithingTransform(RecipeOutput recipeOutput, Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, ItemLike out, Consumer<SmithingTransformRecipeBuilder> unlocks) {
        smithingTransform(recipeOutput, template, base, addition, category, out, unlocks, getDefaultRecipeId(out));
    }

    private static void smithingTransform(RecipeOutput recipeOutput, String path, Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, ItemLike out, Consumer<SmithingTransformRecipeBuilder> unlocks) {
        smithingTransform(recipeOutput, path, template, base, addition, category, out, unlocks, getDefaultRecipeId(out));
    }

    private static void smithingTransform(RecipeOutput recipeOutput, String path, Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, ItemLike out, Consumer<SmithingTransformRecipeBuilder> unlocks, String id) {
        smithingTransform(recipeOutput, template, base, addition, category, out, unlocks, path + "/" + id);
    }

    private static void smithingTransform(RecipeOutput recipeOutput, Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, ItemLike out, Consumer<SmithingTransformRecipeBuilder> unlocks, String id) {
        SmithingTransformRecipeBuilder builder = SmithingTransformRecipeBuilder.smithing(template, base, addition, category, out.asItem());
        unlocks.accept(builder);
        builder.save(recipeOutput, LGM.resourceLocation(id));
    }


    private static SubmergingRecipeBuilder submerging(Ingredient input, ItemLike result) {
        return SubmergingRecipeBuilder.submerging(input, result);
    }

    public static SubmergingRecipeBuilder submerging(Ingredient input, ItemLike result, int count) {
        return SubmergingRecipeBuilder.submerging(input, result, count);
    }

    private static GrindingRecipeBuilder grinding(ItemLike result) {
        return GrindingRecipeBuilder.grinding(result);
    }

    public static GrindingRecipeBuilder grinding(ItemLike result, int count) {
        return GrindingRecipeBuilder.grinding(result, count);
    }

    private static String getDefaultRecipeId(ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath();
    }


}
