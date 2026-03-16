package net.i2mine.letsgomining.world.level.block.entity;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.function.Supplier;

public class BlockEntityTypesLGM {
    public static final DeferredRegister<BlockEntityType<?>> TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, LGM.MODID);

    public static final Supplier<BlockEntityType<MortarBlockEntity>> MORTAR = register("mortar", MortarBlockEntity::new,
            BlocksLGM.OAK_MORTAR,
            BlocksLGM.SPRUCE_MORTAR,
            BlocksLGM.BIRCH_MORTAR,
            BlocksLGM.JUNGLE_MORTAR,
            BlocksLGM.ACACIA_MORTAR,
            BlocksLGM.DARK_OAK_MORTAR,
            BlocksLGM.MANGROVE_MORTAR,
            BlocksLGM.CHERRY_MORTAR,
            BlocksLGM.BAMBOO_MORTAR,
            BlocksLGM.CRIMSON_MORTAR,
            BlocksLGM.WARPED_MORTAR,
            BlocksLGM.STONE_MORTAR,
            BlocksLGM.DEEPSLATE_MORTAR,
            BlocksLGM.GRANITE_MORTAR,
            BlocksLGM.DIORITE_MORTAR,
            BlocksLGM.ANDESITE_MORTAR,
            BlocksLGM.TUFF_MORTAR,
            BlocksLGM.BLACKSTONE_MORTAR
    );

    public static final Supplier<BlockEntityType<CageBlockEntity>> CAGE = register("cage", CageBlockEntity::new, BlocksLGM.CAGE);

    private static <T extends BlockEntity> Supplier<BlockEntityType<T>> register(String id, BlockEntityType.BlockEntitySupplier<T> factory, DeferredBlock<?>... blocks) {
        return TYPES.register(id, ()-> BlockEntityType.Builder.of(factory, Arrays.stream(blocks).map(DeferredHolder::get).toArray(Block[]::new)).build(null));
    }

    public static void register(IEventBus bus) {
        TYPES.register(bus);
    }
}
