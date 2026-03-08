package net.i2mine.letsgomining.world.item;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;

public class ItemsLGM {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LGM.MODID);

    //ITEMS
    public static final DeferredItem<Item> EXAMPLE_ITEM = register("example_item", props -> props.food(food(f -> f.alwaysEdible().nutrition(1).saturationModifier(2f))));
    public static final DeferredItem<Item> RAW_EXAMPLITE = register("raw_examplite");
    public static final DeferredItem<Item> EXAMPLITE_CRYSTAL = register("examplite_crystal");
    public static final DeferredItem<Item> EMBERIUM_INGOT = register("emberium_ingot", Item.Properties::fireResistant);
    public static final DeferredItem<Item> EMBERIUM_INGOT_COLD = register("emberium_ingot_cold", Item.Properties::fireResistant);
    public static final DeferredItem<Item> EMBERIUM_INGOT_HOT = register("emberium_ingot_hot", Item.Properties::fireResistant);
    public static final DeferredItem<Item> RAW_EMBERIUM = register("raw_emberium", Item.Properties::fireResistant);

    //BLOCKS
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = registerBlock(BlocksLGM.EXAMPLE_BLOCK);
    public static final DeferredItem<BlockItem> EXAMPLITE_ORE = registerBlock(BlocksLGM.EXAMPLITE_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_EXAMPLITE_ORE = registerBlock(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);

    public static final DeferredItem<BlockItem> EMBERIUM_ORE = registerBlock(BlocksLGM.EMBERIUM_ORE, Item.Properties::fireResistant);
    public static final DeferredItem<BlockItem> DEEPSLATE_EMBERIUM_ORE = registerBlock(BlocksLGM.DEEPSLATE_EMBERIUM_ORE, Item.Properties::fireResistant);


    //CLEANER PROPERTIES

    private static FoodProperties food(Consumer<FoodProperties.Builder> props) {
        FoodProperties.Builder foodProps = new FoodProperties.Builder();
        props.accept(foodProps);
        return foodProps.build();
    }


    //REGISTRATION FUNCTIONS

    private static DeferredItem<Item> register(String id) {
        return ITEMS.registerSimpleItem(id);
    }

    private static DeferredItem<Item> register(String id, Item.Properties props) {
        return ITEMS.registerSimpleItem(id, props);
    }

    private static DeferredItem<Item> register(String id, Consumer<Item.Properties> props) {
        Item.Properties properties = new Item.Properties();
        props.accept(properties);
        return register(id, properties);
    }

    private static DeferredItem<BlockItem> registerBlock(String id, DeferredBlock<?> block, Consumer<Item.Properties> props) {
        Item.Properties properties = new Item.Properties();
        props.accept(properties);
        return ITEMS.registerSimpleBlockItem(id, block, properties);
    }

    private static DeferredItem<BlockItem> registerBlock(DeferredBlock<?> block, Consumer<Item.Properties> props) {
        Item.Properties properties = new Item.Properties();
        props.accept(properties);
        return ITEMS.registerSimpleBlockItem(block, properties);
    }

    private static DeferredItem<BlockItem> registerBlock(String id, DeferredBlock<?> block) {
        return ITEMS.registerSimpleBlockItem(id, block);
    }

    private static DeferredItem<BlockItem> registerBlock(DeferredBlock<?> block) {
        return ITEMS.registerSimpleBlockItem(block);
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
