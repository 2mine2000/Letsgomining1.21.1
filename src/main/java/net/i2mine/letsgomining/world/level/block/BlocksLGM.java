package net.i2mine.letsgomining.world.level.block;

import net.i2mine.letsgomining.LGM;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public class BlocksLGM {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LGM.MODID);

    //public static final DeferredBlock<Block> EXAMPLITE_ORE = registerCopy("examplite_ore", Blocks.IRON_ORE);
    //public static final DeferredBlock<Block> DEEPSLATE_EXAMPLITE_ORE = registerCopy("deepslate_examplite_ore", Blocks.DEEPSLATE_IRON_ORE);

    public static final DeferredBlock<Block> EMBERIUM_ORE = registerCopy("emberium_ore", Blocks.GOLD_ORE);
    public static final DeferredBlock<Block> DEEPSLATE_EMBERIUM_ORE = registerCopy("deepslate_emberium_ore", Blocks.DEEPSLATE_GOLD_ORE);

    public static final DeferredBlock<MortarBlock> OAK_MORTAR = registerCopy("oak_mortar", MortarBlock::new, Blocks.OAK_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> SPRUCE_MORTAR = registerCopy("spruce_mortar", MortarBlock::new, Blocks.SPRUCE_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> BIRCH_MORTAR = registerCopy("birch_mortar", MortarBlock::new, Blocks.BIRCH_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> JUNGLE_MORTAR = registerCopy("jungle_mortar", MortarBlock::new, Blocks.JUNGLE_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> ACACIA_MORTAR = registerCopy("acacia_mortar", MortarBlock::new, Blocks.ACACIA_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> DARK_OAK_MORTAR = registerCopy("dark_oak_mortar", MortarBlock::new, Blocks.DARK_OAK_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> MANGROVE_MORTAR = registerCopy("mangrove_mortar", MortarBlock::new, Blocks.MANGROVE_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> CHERRY_MORTAR = registerCopy("cherry_mortar", MortarBlock::new, Blocks.CHERRY_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> BAMBOO_MORTAR = registerCopy("bamboo_mortar", MortarBlock::new, Blocks.BAMBOO_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> CRIMSON_MORTAR = registerCopy("crimson_mortar", MortarBlock::new, Blocks.CRIMSON_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> WARPED_MORTAR = registerCopy("warped_mortar", MortarBlock::new, Blocks.WARPED_PLANKS, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> STONE_MORTAR = registerCopy("stone_mortar", p->new MortarBlock(p, true), Blocks.STONE, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> DEEPSLATE_MORTAR = registerCopy("deepslate_mortar", p->new MortarBlock(p, true), Blocks.STONE, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> GRANITE_MORTAR = registerCopy("granite_mortar", p->new MortarBlock(p, true), Blocks.GRANITE, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> DIORITE_MORTAR = registerCopy("diorite_mortar", p->new MortarBlock(p, true), Blocks.DIORITE, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> ANDESITE_MORTAR = registerCopy("andesite_mortar", p->new MortarBlock(p, true), Blocks.ANDESITE, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> TUFF_MORTAR = registerCopy("tuff_mortar", p->new MortarBlock(p, true), Blocks.ANDESITE, props->props.forceSolidOn().noOcclusion());
    public static final DeferredBlock<MortarBlock> BLACKSTONE_MORTAR = registerCopy("blackstone_mortar", p->new MortarBlock(p, true), Blocks.ANDESITE, props->props.forceSolidOn().noOcclusion());

    public static final DeferredBlock<CageBlock> CAGE = registerCopy("cage", CageBlock::new, Blocks.IRON_BARS, props-> props.noOcclusion().noLootTable());

    //CLEANER PROPERTIES

    private static ToIntFunction<BlockState> light(int level) {
        return (state)->level;
    }

    private static BlockBehaviour.Properties prop() {
        return BlockBehaviour.Properties.of();
    }

    private static BlockBehaviour.Properties propCopy(BlockBehaviour b) {
        return BlockBehaviour.Properties.ofFullCopy(b);
    }

    private static BlockBehaviour.Properties propCopy(DeferredBlock<?> b) {
        return BlockBehaviour.Properties.ofFullCopy(b.get());
    }


    //REGISTRATION FUNCTIONS

    private static DeferredBlock<Block> register(String id) {
        return BLOCKS.registerSimpleBlock(id);
    }

    private static DeferredBlock<Block> register(String id, BlockBehaviour.Properties props) {
        return BLOCKS.registerSimpleBlock(id, props);
    }

    private static <T extends Block> DeferredBlock<T> register(String id, Function<BlockBehaviour.Properties, T> block) {
        return BLOCKS.registerBlock(id, block);
    }

    private static <T extends Block> DeferredBlock<T> register(String id, Function<BlockBehaviour.Properties, T> block, BlockBehaviour.Properties props) {
        return BLOCKS.registerBlock(id, block, props);
    }

    private static DeferredBlock<Block> registerCopy(String id, DeferredBlock<?> copy) {
        return registerCopy(id, copy.get());
    }

    private static DeferredBlock<Block> registerCopy(String id, DeferredBlock<?> copy, Consumer<BlockBehaviour.Properties> then) {
        return registerCopy(id, copy.get(), then);
    }

    private static DeferredBlock<Block> registerCopy(String id, Block copy) {
        return register(id, propCopy(copy));
    }

    private static DeferredBlock<Block> registerCopy(String id, Block copy, Consumer<BlockBehaviour.Properties> then) {
        BlockBehaviour.Properties props = propCopy(copy);
        then.accept(props);
        return register(id, props);
    }

    private static <T extends Block> DeferredBlock<T> registerCopy(String id, Function<BlockBehaviour.Properties, T> block, DeferredBlock<?> copy) {
        return registerCopy(id, block, copy.get());
    }

    private static <T extends Block> DeferredBlock<T> registerCopy(String id, Function<BlockBehaviour.Properties, T> block, DeferredBlock<?> copy, Consumer<BlockBehaviour.Properties> then) {
        return registerCopy(id, block, copy.get(), then);
    }

    private static <T extends Block> DeferredBlock<T> registerCopy(String id, Function<BlockBehaviour.Properties, T> block, Block copy) {
        return register(id, block, propCopy(copy));
    }

    private static <T extends Block> DeferredBlock<T> registerCopy(String id, Function<BlockBehaviour.Properties, T> block, Block copy, Consumer<BlockBehaviour.Properties> then) {
        BlockBehaviour.Properties props = propCopy(copy);
        then.accept(props);
        return register(id, block, props);
    }


    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
