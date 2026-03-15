package net.i2mine.letsgomining.data.loot;

import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public class BlockLootProviderLGM extends BlockLootSubProvider {
    public BlockLootProviderLGM(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    private void selfDropping(Set<DeferredBlock<?>> blocks) {
        blocks.add(BlocksLGM.OAK_MORTAR);
        blocks.add(BlocksLGM.SPRUCE_MORTAR);
        blocks.add(BlocksLGM.BIRCH_MORTAR);
        blocks.add(BlocksLGM.JUNGLE_MORTAR);
        blocks.add(BlocksLGM.ACACIA_MORTAR);
        blocks.add(BlocksLGM.DARK_OAK_MORTAR);
        blocks.add(BlocksLGM.MANGROVE_MORTAR);
        blocks.add(BlocksLGM.CHERRY_MORTAR);
        blocks.add(BlocksLGM.BAMBOO_MORTAR);
        blocks.add(BlocksLGM.CRIMSON_MORTAR);
        blocks.add(BlocksLGM.WARPED_MORTAR);
        blocks.add(BlocksLGM.STONE_MORTAR);
        blocks.add(BlocksLGM.DEEPSLATE_MORTAR);
        blocks.add(BlocksLGM.GRANITE_MORTAR);
        blocks.add(BlocksLGM.DIORITE_MORTAR);
        blocks.add(BlocksLGM.ANDESITE_MORTAR);
        blocks.add(BlocksLGM.TUFF_MORTAR);
        blocks.add(BlocksLGM.BLACKSTONE_MORTAR);
    }

    private void advancedDrops(Map<DeferredBlock<?>, Function<Block, LootTable.Builder>> tables) {
        tables.put(BlocksLGM.EXAMPLITE_ORE, block -> createOreDrop(block, ItemsLGM.RAW_EXAMPLITE.get()));
        tables.put(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE, block -> createOreDrop(block, ItemsLGM.RAW_EXAMPLITE.get()));

        tables.put(BlocksLGM.EMBERIUM_ORE, block -> createOreDrop(block, ItemsLGM.RAW_EMBERIUM.get()));
        tables.put(BlocksLGM.DEEPSLATE_EMBERIUM_ORE, block -> createOreDrop(block, ItemsLGM.RAW_EMBERIUM.get()));
        tables.put(BlocksLGM.CAGE, this::createDoorTable);
    }

    @Override
    protected void generate() {
        Set<DeferredBlock<?>> selfDropping = new HashSet<>();
        this.selfDropping(selfDropping);
        for (DeferredBlock<?> block : selfDropping)
            this.dropSelf(block.get());

        Map<DeferredBlock<?>, Function<Block, LootTable.Builder>> advancedDrops = new HashMap<>();
        this.advancedDrops(advancedDrops);
        for (DeferredBlock<?> block : advancedDrops.keySet())
            this.add(block.get(), advancedDrops.get(block).apply(block.get()));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return BlocksLGM.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
