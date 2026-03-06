package net.i2mine.letsgomining.data.tags;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.tags.BlockTagsLGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class BlockTagsProviderLGM extends BlockTagsProvider {
    public BlockTagsProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, LGM.MODID, existingFileHelper);
    }

    //BREAKING
    private void mineableWithPickaxe(Set<DeferredBlock<?>> blocks) {
        blocks.add(BlocksLGM.EXAMPLE_BLOCK);
        blocks.add(BlocksLGM.EXAMPLITE_ORE);
        blocks.add(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    private void needsStoneTools(Set<DeferredBlock<?>> blocks) {
        blocks.add(BlocksLGM.EXAMPLE_BLOCK);
    }

    private void needsIronTools(Set<DeferredBlock<?>> blocks) {
        blocks.add(BlocksLGM.EXAMPLITE_ORE);
        blocks.add(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    //ORES
    private void exampliteOres(Set<DeferredBlock<?>> blocks) {
        blocks.add(BlocksLGM.EXAMPLITE_ORE);
        blocks.add(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    private void oresInGroundStone(Set<DeferredBlock<?>> blocks) {
        blocks.add(BlocksLGM.EXAMPLITE_ORE);
    }

    private void oresInGroundDeepslate(Set<DeferredBlock<?>> blocks) {
        blocks.add(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    private void ores(Set<DeferredBlock<?>> blocks) {
        this.exampliteOres(blocks);
    }

    private void oreRatesSingular(Set<DeferredBlock<?>> blocks) {
        this.exampliteOres(blocks);
    }

    private void overworldCarverReplaceables(Set<DeferredBlock<?>> blocks) {
        this.exampliteOres(blocks);
    }

    //Entities
    private void snapsGoatHorn(Set<DeferredBlock<?>> blocks) {
        this.exampliteOres(blocks);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        //Breaking
        this.putTag(BlockTags.MINEABLE_WITH_PICKAXE, this::mineableWithPickaxe);
        this.putTag(BlockTags.NEEDS_STONE_TOOL, this::needsStoneTools);
        this.putTag(BlockTags.NEEDS_IRON_TOOL, this::needsIronTools);
        //Ores
        this.putTag(BlockTagsLGM.EXAMPLITE_ORES, this::exampliteOres);
        this.putTag(BlockTagsLGM.C.ORES_EXAMPLITE, this::exampliteOres);
        this.putTag(Tags.Blocks.ORES_IN_GROUND_STONE, this::oresInGroundStone);
        this.putTag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE, this::oresInGroundDeepslate);
        this.putTag(Tags.Blocks.ORES, this::ores);
        this.putTag(Tags.Blocks.ORE_RATES_SINGULAR, this::oreRatesSingular);
        this.putTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES, this::overworldCarverReplaceables);
        //Entities
        this.putTag(BlockTags.SNAPS_GOAT_HORN, this::snapsGoatHorn);
    }

    private void putTag(TagKey<Block> key, BlockDefConsumer blocks) {
        Set<Block> all = new HashSet<>();
        blocks.build(all);
        putTag(key, all, Set.of());
    }

    private void putTag(TagKey<Block> key, BlockConsumer blocks) {
        Set<Block> all = new HashSet<>();
        blocks.accept(all);
        putTag(key, all, Set.of());
    }

    private void putTag(TagKey<Block> key, TagConsumer tags) {
        Set<TagKey<Block>> all = new HashSet<>();
        tags.accept(all);
        putTag(key, Set.of(), all);
    }

    private void putTag(TagKey<Block> key, BothConsumer both) {
        Set<Block> blocks = new HashSet<>();
        Set<TagKey<Block>> tags = new HashSet<>();
        both.accept(blocks, tags);
        putTag(key, blocks, tags);
    }

    private void putTag(TagKey<Block> key, BothDefConsumer both) {
        Set<Block> blocks = new HashSet<>();
        Set<TagKey<Block>> tags = new HashSet<>();
        both.build(blocks, tags);
        putTag(key, blocks, tags);
    }

    private void putTag(TagKey<Block> key, Set<? extends Block> blocks, Set<TagKey<Block>> tags) {
        IntrinsicTagAppender<Block> tag = tag(key);
        for (TagKey<Block> tagKey : tags)
            tag.addTag(tagKey);
        for (Block block : blocks)
            tag.add(block);
    }

    @FunctionalInterface
    public interface BlockConsumer extends Consumer<Set<? extends Block>> {}

    @FunctionalInterface
    public interface BlockDefConsumer extends Consumer<Set<DeferredBlock<?>>> {
        default void build(Set<Block> blocks) {
            Set<DeferredBlock<?>> deferredBlocks = new HashSet<>();
            this.accept(deferredBlocks);
            blocks.addAll(deferredBlocks.stream().map(DeferredHolder::get).toList());
        }
    }

    @FunctionalInterface
    public interface TagConsumer extends Consumer<Set<TagKey<Block>>> {}

    @FunctionalInterface
    public interface BothConsumer {
        void accept(Set<? extends Block> blocks, Set<TagKey<Block>> tags);
    }

    @FunctionalInterface
    public interface BothDefConsumer {
        void accept(Set<DeferredBlock<?>> blocks, Set<TagKey<Block>> tags);

        default void build(Set<Block> blocks, Set<TagKey<Block>> tags) {
            Set<DeferredBlock<?>> deferredBlocks = new HashSet<>();
            this.accept(deferredBlocks, tags);
            blocks.addAll(deferredBlocks.stream().map(DeferredHolder::get).toList());
        }
    }
}
