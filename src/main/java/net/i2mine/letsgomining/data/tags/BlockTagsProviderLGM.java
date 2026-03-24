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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class BlockTagsProviderLGM extends BlockTagsProvider {
    public BlockTagsProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, LGM.MODID, existingFileHelper);
    }

    //BREAKING
    private void mineableWithPickaxe(Tag<Block> tag) {
        //this.exampliteOres(tag);
        this.emberiumOres(tag);
        this.mortarStone(tag);
        tag.add(BlocksLGM.CAGE);
    }

    private void mineableWithAxe(Tag<Block> tag) {
        this.mortarWooden(tag);
    }

    private void needsStoneTool(Tag<Block> tag) {

    }

    private void needsIronTool(Tag<Block> tag) {
        //this.exampliteOres(tag);
    }

    private void needsDiamondTool(Tag<Block> tag) {
        this.emberiumOres(tag);
    }

    //ORES
    /*private void exampliteOres(Tag<Block> tag) {
        tag.add(BlocksLGM.EXAMPLITE_ORE);
        tag.add(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);
    }*/

    private void emberiumOres(Tag<Block> tag) {
        tag.add(BlocksLGM.EMBERIUM_ORE);
        tag.add(BlocksLGM.DEEPSLATE_EMBERIUM_ORE);
    }

    //ORE TAGS
    private void oresInGroundStone(Tag<Block> tag) {
        //tag.add(BlocksLGM.EXAMPLITE_ORE);
        tag.add(BlocksLGM.EMBERIUM_ORE);
    }

    private void oresInGroundDeepslate(Tag<Block> tag) {
        //tag.add(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);
        tag.add(BlocksLGM.DEEPSLATE_EMBERIUM_ORE);
    }

    private void ores(Tag<Block> tag) {
        //tag.addTag(BlockTagsLGM.C.ORES_EXAMPLITE);
        tag.addTag(BlockTagsLGM.C.ORES_EMBERIUM);
    }

    private void oreRatesSingular(Tag<Block> tag) {
        //tag.addTag(BlockTagsLGM.C.ORES_EXAMPLITE);
        tag.addTag(BlockTagsLGM.C.ORES_EMBERIUM);
    }

    private void overworldCarverReplaceables(Tag<Block> tag) {
        //tag.addTag(BlockTagsLGM.EXAMPLITE_ORES);
        tag.addTag(BlockTagsLGM.EMBERIUM_ORES);
    }

    //Entities
    private void snapsGoatHorn(Tag<Block> tag) {
        //tag.addTag(BlockTagsLGM.EXAMPLITE_ORES);
        tag.addTag(BlockTagsLGM.EMBERIUM_ORES);
    }

    //CUSTOM
    private void mortarWooden(Tag<Block> tag) {
        tag.add(BlocksLGM.OAK_MORTAR);
        tag.add(BlocksLGM.SPRUCE_MORTAR);
        tag.add(BlocksLGM.BIRCH_MORTAR);
        tag.add(BlocksLGM.JUNGLE_MORTAR);
        tag.add(BlocksLGM.ACACIA_MORTAR);
        tag.add(BlocksLGM.DARK_OAK_MORTAR);
        tag.add(BlocksLGM.MANGROVE_MORTAR);
        tag.add(BlocksLGM.CHERRY_MORTAR);
        tag.add(BlocksLGM.BAMBOO_MORTAR);
        tag.add(BlocksLGM.CRIMSON_MORTAR);
        tag.add(BlocksLGM.WARPED_MORTAR);
    }

    private void mortar(Tag<Block> tag) {
        this.mortarWooden(tag);
        this.mortarStone(tag);
    }

    private void mortarStone(Tag<Block> tag) {
        tag.add(BlocksLGM.STONE_MORTAR);
        tag.add(BlocksLGM.DEEPSLATE_MORTAR);
        tag.add(BlocksLGM.GRANITE_MORTAR);
        tag.add(BlocksLGM.DIORITE_MORTAR);
        tag.add(BlocksLGM.ANDESITE_MORTAR);
        tag.add(BlocksLGM.TUFF_MORTAR);
        tag.add(BlocksLGM.BLACKSTONE_MORTAR);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        //Breaking
        this.putTag(BlockTags.MINEABLE_WITH_PICKAXE, this::mineableWithPickaxe);
        this.putTag(BlockTags.MINEABLE_WITH_AXE, this::mineableWithAxe);
        this.putTag(BlockTags.NEEDS_STONE_TOOL, this::needsStoneTool);
        this.putTag(BlockTags.NEEDS_IRON_TOOL, this::needsIronTool);
        this.putTag(BlockTags.NEEDS_DIAMOND_TOOL, this::needsDiamondTool);
        //Ores
        //this.putTag(BlockTagsLGM.EXAMPLITE_ORES, this::exampliteOres);
        //this.putTag(BlockTagsLGM.C.ORES_EXAMPLITE, BlockTagsLGM.EXAMPLITE_ORES);
        this.putTag(BlockTagsLGM.EMBERIUM_ORES, this::emberiumOres);
        this.putTag(BlockTagsLGM.C.ORES_EMBERIUM, BlockTagsLGM.EMBERIUM_ORES);
        //Ore Tags
        this.putTag(Tags.Blocks.ORES_IN_GROUND_STONE, this::oresInGroundStone);
        this.putTag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE, this::oresInGroundDeepslate);
        this.putTag(Tags.Blocks.ORES, this::ores);
        this.putTag(Tags.Blocks.ORE_RATES_SINGULAR, this::oreRatesSingular);
        this.putTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES, this::overworldCarverReplaceables);
        //Entities
        this.putTag(BlockTags.SNAPS_GOAT_HORN, this::snapsGoatHorn);
        //CUSTOM
        this.putTag(BlockTagsLGM.MORTAR, this::mortar);
        this.putTag(BlockTagsLGM.MORTAR_STONE, this::mortarStone);
    }

    private void putTag(TagKey<Block> key, DeferredBlock<?> block) {
        this.putTag(key, block.get());
    }

    private void putTag(TagKey<Block> key, Block block) {
        this.tag(key).add(block);
    }

    private void putTag(TagKey<Block> key, TagKey<Block> tag) {
        this.tag(key).addTag(tag);
    }

    private void putTag(TagKey<Block> key, Tag.Consumer<Block> all) {
        Tag.of(this.tag(key), all).acceptAndSave();
    }
}