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
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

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

    private void putTag(TagKey<Block> key, Consumer<Set<DeferredBlock<?>>> blocks) {
        IntrinsicTagAppender<Block> tag = tag(key);
        Set<DeferredBlock<?>> all = new HashSet<>();
        blocks.accept(all);
        for (DeferredBlock<?> block : all)
            tag.add(block.get());
    }

}
