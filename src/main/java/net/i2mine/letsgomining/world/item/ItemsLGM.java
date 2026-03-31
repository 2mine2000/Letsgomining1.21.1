package net.i2mine.letsgomining.world.item;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class ItemsLGM {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LGM.MODID);

    //ITEMS
    //public static final DeferredItem<Item> RAW_EXAMPLITE = register("raw_examplite");
    //public static final DeferredItem<Item> EXAMPLITE_CRYSTAL = register("examplite_crystal");
    public static final DeferredItem<Item> EMBERIUM_INGOT = register("emberium_ingot", prop().fireResistant());
    public static final DeferredItem<Item> EMBERIUM_INGOT_COLD = register("emberium_ingot_cold", prop().fireResistant());
    public static final DeferredItem<Item> EMBERIUM_INGOT_HOT = register("emberium_ingot_hot", prop().fireResistant());
    public static final DeferredItem<Item> RAW_EMBERIUM = register("raw_emberium", prop().fireResistant());

    public static final DeferredItem<PestleItem> WOODEN_PESTLE = register("wooden_pestle", props->new PestleItem(Tiers.WOOD, props));
    public static final DeferredItem<PestleItem> STONE_PESTLE = register("stone_pestle", props->new PestleItem(Tiers.STONE, props, true));
    public static final DeferredItem<Item> STONE_COMPOUND = register("stone_compound");

    public static final DeferredItem<HammerItem> WOODEN_HAMMER = register("wooden_hammer", props->new HammerItem(Tiers.WOOD, props, 1.5f, -3f));
    public static final DeferredItem<HammerItem> STONE_HAMMER = register("stone_hammer", props->new HammerItem(Tiers.STONE, props, 1.5f, -3f));
    public static final DeferredItem<HammerItem> GOLDEN_HAMMER = register("golden_hammer", props->new HammerItem(Tiers.GOLD, props, 1.5f, -3f));
    public static final DeferredItem<HammerItem> IRON_HAMMER = register("iron_hammer", props->new HammerItem(Tiers.IRON, props, 1.5f, -3f));
    public static final DeferredItem<HammerItem> DIAMOND_HAMMER = register("diamond_hammer", props->new HammerItem(Tiers.DIAMOND, props, 1.5f, -3f));
    public static final DeferredItem<HammerItem> NETHERITE_HAMMER = register("netherite_hammer", props->new HammerItem(Tiers.NETHERITE, props, 1.5f, -3f));

    public static final DeferredItem<FlareGunItem> FLARE_GUN = register("flare_gun", FlareGunItem::new, prop().durability(64));
    public static final DeferredItem<SingleDyedItem> WHITE_FLARE_BULLET = register("white_flare_bullet", props->new SingleDyedItem(props, DyeColor.WHITE), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> LIGHT_GRAY_FLARE_BULLET = register("light_gray_flare_bullet", props->new SingleDyedItem(props, DyeColor.LIGHT_GRAY), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> GRAY_FLARE_BULLET = register("gray_flare_bullet", props->new SingleDyedItem(props, DyeColor.GRAY), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> BLACK_FLARE_BULLET = register("black_flare_bullet", props->new SingleDyedItem(props, DyeColor.BLACK), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> BROWN_FLARE_BULLET = register("brown_flare_bullet", props->new SingleDyedItem(props, DyeColor.BROWN), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> RED_FLARE_BULLET = register("flare_bullet", props->new SingleDyedItem(props, DyeColor.RED), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> ORANGE_FLARE_BULLET = register("orange_flare_bullet", props->new SingleDyedItem(props, DyeColor.ORANGE), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> YELLOW_FLARE_BULLET = register("yellow_flare_bullet", props->new SingleDyedItem(props, DyeColor.YELLOW), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> LIME_FLARE_BULLET = register("lime_flare_bullet", props->new SingleDyedItem(props, DyeColor.LIME), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> GREEN_FLARE_BULLET = register("green_flare_bullet", props->new SingleDyedItem(props, DyeColor.GREEN), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> CYAN_FLARE_BULLET = register("cyan_flare_bullet", props->new SingleDyedItem(props, DyeColor.CYAN), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> LIGHT_BLUE_FLARE_BULLET = register("light_blue_flare_bullet", props->new SingleDyedItem(props, DyeColor.LIGHT_BLUE), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> BLUE_FLARE_BULLET = register("blue_flare_bullet", props->new SingleDyedItem(props, DyeColor.BLUE), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> PURPLE_FLARE_BULLET = register("purple_flare_bullet", props->new SingleDyedItem(props, DyeColor.PURPLE), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> MAGENTA_FLARE_BULLET = register("magenta_flare_bullet", props->new SingleDyedItem(props, DyeColor.MAGENTA), prop().stacksTo(16));
    public static final DeferredItem<SingleDyedItem> PINK_FLARE_BULLET = register("pink_flare_bullet", props->new SingleDyedItem(props, DyeColor.PINK), prop().stacksTo(16));

    //BLOCKS
    //public static final DeferredItem<BlockItem> EXAMPLITE_ORE = registerBlock(BlocksLGM.EXAMPLITE_ORE);
    //public static final DeferredItem<BlockItem> DEEPSLATE_EXAMPLITE_ORE = registerBlock(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);

    public static final DeferredItem<BlockItem> EMBERIUM_ORE = registerBlock(BlocksLGM.EMBERIUM_ORE, prop().fireResistant());
    public static final DeferredItem<BlockItem> DEEPSLATE_EMBERIUM_ORE = registerBlock(BlocksLGM.DEEPSLATE_EMBERIUM_ORE, prop().fireResistant());

    public static final DeferredItem<BlockItem> OAK_MORTAR = registerBlock(BlocksLGM.OAK_MORTAR);
    public static final DeferredItem<BlockItem> SPRUCE_MORTAR = registerBlock(BlocksLGM.SPRUCE_MORTAR);
    public static final DeferredItem<BlockItem> BIRCH_MORTAR = registerBlock(BlocksLGM.BIRCH_MORTAR);
    public static final DeferredItem<BlockItem> JUNGLE_MORTAR = registerBlock(BlocksLGM.JUNGLE_MORTAR);
    public static final DeferredItem<BlockItem> ACACIA_MORTAR = registerBlock(BlocksLGM.ACACIA_MORTAR);
    public static final DeferredItem<BlockItem> DARK_OAK_MORTAR = registerBlock(BlocksLGM.DARK_OAK_MORTAR);
    public static final DeferredItem<BlockItem> MANGROVE_MORTAR = registerBlock(BlocksLGM.MANGROVE_MORTAR);
    public static final DeferredItem<BlockItem> CHERRY_MORTAR = registerBlock(BlocksLGM.CHERRY_MORTAR);
    public static final DeferredItem<BlockItem> BAMBOO_MORTAR = registerBlock(BlocksLGM.BAMBOO_MORTAR);
    public static final DeferredItem<BlockItem> CRIMSON_MORTAR = registerBlock(BlocksLGM.CRIMSON_MORTAR);
    public static final DeferredItem<BlockItem> WARPED_MORTAR = registerBlock(BlocksLGM.WARPED_MORTAR);
    public static final DeferredItem<BlockItem> STONE_MORTAR = registerBlock(BlocksLGM.STONE_MORTAR);
    public static final DeferredItem<BlockItem> DEEPSLATE_MORTAR = registerBlock(BlocksLGM.DEEPSLATE_MORTAR);
    public static final DeferredItem<BlockItem> GRANITE_MORTAR = registerBlock(BlocksLGM.GRANITE_MORTAR);
    public static final DeferredItem<BlockItem> DIORITE_MORTAR = registerBlock(BlocksLGM.DIORITE_MORTAR);
    public static final DeferredItem<BlockItem> ANDESITE_MORTAR = registerBlock(BlocksLGM.ANDESITE_MORTAR);
    public static final DeferredItem<BlockItem> TUFF_MORTAR = registerBlock(BlocksLGM.TUFF_MORTAR);
    public static final DeferredItem<BlockItem> BLACKSTONE_MORTAR = registerBlock(BlocksLGM.BLACKSTONE_MORTAR);

    public static final DeferredItem<CageItem> CAGE = registerBlock(BlocksLGM.CAGE, CageItem::new);


    //CLEANER PROPERTIES

    private static FoodProperties food(Consumer<FoodProperties.Builder> props) {
        FoodProperties.Builder foodProps = new FoodProperties.Builder();
        props.accept(foodProps);
        return foodProps.build();
    }

    private static Item.Properties prop() {
        return new Item.Properties();
    }


    //REGISTRATION FUNCTIONS

    private static DeferredItem<Item> register(String id) {
        return ITEMS.registerSimpleItem(id);
    }

    private static DeferredItem<Item> register(String id, Item.Properties props) {
        return ITEMS.registerSimpleItem(id, props);
    }

    private static <T extends Item> DeferredItem<T> register(String id, Function<Item.Properties, T> item) {
        return ITEMS.registerItem(id, item);
    }

    private static <T extends Item> DeferredItem<T> register(String id, Function<Item.Properties, T> item, Item.Properties props) {
        return ITEMS.registerItem(id, item, props);
    }

    private static <T extends Item> DeferredItem<T> register(String id, Supplier<T> item) {
        return ITEMS.register(id, item);
    }

    private static DeferredItem<BlockItem> registerBlock(String id, DeferredBlock<?> block, Item.Properties props) {
        return ITEMS.registerSimpleBlockItem(id, block, props);
    }

    private static DeferredItem<BlockItem> registerBlock(DeferredBlock<?> block, Item.Properties props) {
        return ITEMS.registerSimpleBlockItem(block, props);
    }

    private static DeferredItem<BlockItem> registerBlock(String id, DeferredBlock<?> block) {
        return ITEMS.registerSimpleBlockItem(id, block);
    }

    private static DeferredItem<BlockItem> registerBlock(DeferredBlock<?> block) {
        return ITEMS.registerSimpleBlockItem(block);
    }

    private static <T extends BlockItem> DeferredItem<T> registerBlock(DeferredBlock<?> block, BlockItemFactory<T> factory) {
        return registerBlock(block, factory, prop());
    }

    private static <T extends BlockItem> DeferredItem<T> registerBlock(DeferredBlock<?> block, BlockItemFactory<T> factory, Item.Properties props) {
        return registerBlock(block.unwrapKey().orElseThrow().location().getPath(), block, factory, props);
    }

    private static <T extends BlockItem> DeferredItem<T> registerBlock(String id, DeferredBlock<?> block, BlockItemFactory<T> factory) {
        return registerBlock(id, block, factory, prop());
    }

    private static <T extends BlockItem> DeferredItem<T> registerBlock(String id, DeferredBlock<?> block, BlockItemFactory<T> factory, Item.Properties props) {
        return register(id, ()-> factory.build(block.get(), props));
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }

    @FunctionalInterface
    public interface  BlockItemFactory<T> {
        T build(Block block, Item.Properties props);
    }
}
