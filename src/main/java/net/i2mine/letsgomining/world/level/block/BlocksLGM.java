package net.i2mine.letsgomining.world.level.block;

import net.i2mine.letsgomining.LGM;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;

public class BlocksLGM {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LGM.MODID);

    public static final DeferredBlock<Block> EXAMPLE_BLOCK = registerCopy("example_block", Blocks.STONE);
    public static final DeferredBlock<Block> EXAMPLITE_ORE = registerCopy("examplite_ore", Blocks.IRON_ORE);
    public static final DeferredBlock<Block> DEEPSLATE_EXAMPLITE_ORE = registerCopy("deepslate_examplite_ore", Blocks.DEEPSLATE_IRON_ORE);

    public static final DeferredBlock<Block> EMBERIUM_ORE = registerCopy("emberium_ore", Blocks.GOLD_ORE);
    public static final DeferredBlock<Block> DEEPSLATE_EMBERIUM_ORE = registerCopy("deepslate_emberium_ore", Blocks.DEEPSLATE_GOLD_ORE);
    public static final DeferredBlock<Block> EMBERIUM_ORE_COLD = registerCopy("emberium_ore_cold", Blocks.GOLD_ORE);
    public static final DeferredBlock<Block> DEEPSLATE_EMBERIUM_ORE_COLD = registerCopy("deepslate_emberium_ore_cold", Blocks.DEEPSLATE_GOLD_ORE);
    public static final DeferredBlock<Block> EMBERIUM_ORE_HOT = registerCopy("emberium_ore_hot", Blocks.GOLD_ORE);
    public static final DeferredBlock<Block> DEEPSLATE_EMBERIUM_ORE_HOT = registerCopy("deepslate_emberium_ore_hot", Blocks.DEEPSLATE_GOLD_ORE);


    //REGISTRATION FUNCTIONS

    private static DeferredBlock<Block> register(String id) {
        return BLOCKS.registerSimpleBlock(id);
    }

    private static DeferredBlock<Block> register(String id, BlockBehaviour.Properties props) {
        return BLOCKS.registerSimpleBlock(id, props);
    }

    private static DeferredBlock<Block> register(String id, Consumer<BlockBehaviour.Properties> props) {
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of();
        props.accept(properties);
        return register(id, properties);
    }

    private static <T extends Block> DeferredBlock<Block> registerCopy(String id, DeferredBlock<?> block) {
        return registerCopy(id, block.get());
    }

    private static DeferredBlock<Block> registerCopy(String id, DeferredBlock<?> block, Consumer<BlockBehaviour.Properties> then) {
        return registerCopy(id, block.get(), then);
    }

    private static DeferredBlock<Block> registerCopy(String id, Block block) {
        return register(id, BlockBehaviour.Properties.ofFullCopy(block));
    }

    private static DeferredBlock<Block> registerCopy(String id, Block block, Consumer<BlockBehaviour.Properties> then) {
        BlockBehaviour.Properties props = BlockBehaviour.Properties.ofFullCopy(block);
        then.accept(props);
        return register(id, props);
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
