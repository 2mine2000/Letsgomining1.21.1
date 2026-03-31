package net.i2mine.letsgomining.data.tags;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.tags.ItemTagsLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ItemTagsProviderLGM extends ItemTagsProvider {
    public ItemTagsProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, LGM.MODID, existingFileHelper);
    }

    //UNUSED
    private void unused(Tag<Item> tag) {
        this.ingotsEmberium(tag);
    }

    //ORES
    /*private void exampliteOres(Tag<Item> tag) {
        tag.add(ItemsLGM.EXAMPLITE_ORE);
        tag.add(ItemsLGM.DEEPSLATE_EXAMPLITE_ORE);
    }*/

    private void emberiumOres(Tag<Item> tag) {
        tag.add(ItemsLGM.EMBERIUM_ORE);
        tag.add(ItemsLGM.DEEPSLATE_EMBERIUM_ORE);
    }

    //ORE TAGS
    private void oresInGroundStone(Tag<Item> tag) {
        //tag.add(ItemsLGM.EXAMPLITE_ORE);
        tag.add(ItemsLGM.EMBERIUM_ORE);
    }

    private void oresInGroundDeepslate(Tag<Item> tag) {
        //tag.add(ItemsLGM.DEEPSLATE_EXAMPLITE_ORE);
        tag.add(ItemsLGM.DEEPSLATE_EMBERIUM_ORE);
    }

    private void ores(Tag<Item> tag) {
        //tag.addTag(ItemTagsLGM.EXAMPLITE_ORES);
        tag.addTag(ItemTagsLGM.EMBERIUM_ORES);
    }

    private void oreRateSingular(Tag<Item> tag) {
        //tag.addTag(ItemTagsLGM.EXAMPLITE_ORES);
        tag.addTag(ItemTagsLGM.EMBERIUM_ORES);
    }

    //RAW MATERIALS
    private void rawMaterials(Tag<Item> tag) {
        //tag.addTag(ItemTagsLGM.C.RAW_MATERIALS_EXAMPLITE);
        tag.addTag(ItemTagsLGM.C.RAW_MATERIALS_EMBERIUM);
    }

    //RESOURCE MATERIALS
    private void gems(Tag<Item> tag) {
        //tag.addTag(ItemTagsLGM.C.GEMS_EXAMPLITE);
    }

    private void ingotsEmberium(Tag<Item> tag) {
        tag.add(ItemsLGM.EMBERIUM_INGOT);
        tag.add(ItemsLGM.EMBERIUM_INGOT_COLD);
        tag.add(ItemsLGM.EMBERIUM_INGOT_HOT);
    }

    private void ingots(Tag<Item> tag) {
        tag.addTag(ItemTagsLGM.C.INGOTS_EMBERIUM);
    }

    //ENCHANTS
    private void enchantableVanishing(Tag<Item> tag) {
        this.pestle(tag);
        this.hammer(tag);
        tag.add(ItemsLGM.FLARE_GUN);
    }

    private void enchantableDurability(Tag<Item> tag) {
        this.pestle(tag);
        this.hammer(tag);
        tag.add(ItemsLGM.FLARE_GUN);
    }

    private void enchantableMining(Tag<Item> tag) {
        this.hammer(tag);
    }

    private void enchantableMiningLoot(Tag<Item> tag) {
        this.hammer(tag);
    }

    private void enchantables(Tag<Item> tag) {
        this.pestle(tag);
        this.hammer(tag);
        tag.add(ItemsLGM.FLARE_GUN);
    }

    //TOOLS
    private void pestle(Tag<Item> tag) {
        tag.add(ItemsLGM.WOODEN_PESTLE);
        this.pestleStone(tag);
    }

    private void pestleStone(Tag<Item> tag){
        tag.add(ItemsLGM.STONE_PESTLE);
    }

    private void hammer(Tag<Item> tag) {
        tag.add(ItemsLGM.WOODEN_HAMMER);
        tag.add(ItemsLGM.STONE_HAMMER);
        tag.add(ItemsLGM.IRON_HAMMER);
        tag.add(ItemsLGM.GOLDEN_HAMMER);
        tag.add(ItemsLGM.DIAMOND_HAMMER);
        tag.add(ItemsLGM.NETHERITE_HAMMER);
    }

    //TOOLS PLUS
    private void toolsMiningTool(Tag<Item> tag) {
        this.hammer(tag);
    }

    private void clusterMaxHarvestables(Tag<Item> tag) {
        this.hammer(tag);
    }

    private void breaksDecoratedPots(Tag<Item> tag) {
        this.hammer(tag);
    }

    private void tools(Tag<Item> tag) {
        tag.addTag(ItemTagsLGM.C.TOOLS_PESTLE);
        tag.addTag(ItemTagsLGM.C.TOOLS_HAMMER);
    }

    //CUSTOM
    private void mortar(Tag<Item> tag) {
        tag.add(ItemsLGM.OAK_MORTAR);
        tag.add(ItemsLGM.SPRUCE_MORTAR);
        tag.add(ItemsLGM.BIRCH_MORTAR);
        tag.add(ItemsLGM.JUNGLE_MORTAR);
        tag.add(ItemsLGM.ACACIA_MORTAR);
        tag.add(ItemsLGM.DARK_OAK_MORTAR);
        tag.add(ItemsLGM.MANGROVE_MORTAR);
        tag.add(ItemsLGM.CHERRY_MORTAR);
        tag.add(ItemsLGM.BAMBOO_MORTAR);
        tag.add(ItemsLGM.CRIMSON_MORTAR);
        tag.add(ItemsLGM.WARPED_MORTAR);
        this.mortarStone(tag);
    }

    private void mortarStone(Tag<Item> tag) {
        tag.add(ItemsLGM.STONE_MORTAR);
        tag.add(ItemsLGM.DEEPSLATE_MORTAR);
        tag.add(ItemsLGM.GRANITE_MORTAR);
        tag.add(ItemsLGM.DIORITE_MORTAR);
        tag.add(ItemsLGM.ANDESITE_MORTAR);
        tag.add(ItemsLGM.TUFF_MORTAR);
        tag.add(ItemsLGM.BLACKSTONE_MORTAR);
    }

    private void flareBullet(Tag<Item> tag) {
        tag.add(ItemsLGM.WHITE_FLARE_BULLET);
        tag.add(ItemsLGM.LIGHT_GRAY_FLARE_BULLET);
        tag.add(ItemsLGM.GRAY_FLARE_BULLET);
        tag.add(ItemsLGM.BLACK_FLARE_BULLET);
        tag.add(ItemsLGM.BROWN_FLARE_BULLET);
        tag.add(ItemsLGM.RED_FLARE_BULLET);
        tag.add(ItemsLGM.ORANGE_FLARE_BULLET);
        tag.add(ItemsLGM.YELLOW_FLARE_BULLET);
        tag.add(ItemsLGM.LIME_FLARE_BULLET);
        tag.add(ItemsLGM.GREEN_FLARE_BULLET);
        tag.add(ItemsLGM.CYAN_FLARE_BULLET);
        tag.add(ItemsLGM.LIGHT_BLUE_FLARE_BULLET);
        tag.add(ItemsLGM.BLUE_FLARE_BULLET);
        tag.add(ItemsLGM.PURPLE_FLARE_BULLET);
        tag.add(ItemsLGM.MAGENTA_FLARE_BULLET);
        tag.add(ItemsLGM.PINK_FLARE_BULLET);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        //Unused
        this.putTag(ItemTagsLGM.UNUSED, this::unused);
        //Ores
        //this.putTag(ItemTagsLGM.EXAMPLITE_ORES, this::exampliteOres);
        //this.putTag(ItemTagsLGM.C.ORES_EXAMPLITE, ItemTagsLGM.EXAMPLITE_ORES);
        this.putTag(ItemTagsLGM.EMBERIUM_ORES, this::emberiumOres);
        this.putTag(ItemTagsLGM.C.ORES_EMBERIUM, ItemTagsLGM.EMBERIUM_ORES);
        //Ore Tags
        this.putTag(Tags.Items.ORES_IN_GROUND_STONE, this::oresInGroundStone);
        this.putTag(Tags.Items.ORES_IN_GROUND_DEEPSLATE, this::oresInGroundDeepslate);
        this.putTag(Tags.Items.ORES, this::ores);
        this.putTag(Tags.Items.ORE_RATES_SINGULAR, this::oreRateSingular);
        //Raw Materials
        //this.putTag(ItemTagsLGM.C.RAW_MATERIALS_EXAMPLITE, ItemsLGM.RAW_EXAMPLITE);
        this.putTag(ItemTagsLGM.C.RAW_MATERIALS_EMBERIUM, ItemsLGM.RAW_EMBERIUM);
        this.putTag(Tags.Items.RAW_MATERIALS, this::rawMaterials);
        //Resource Materials
        //this.putTag(ItemTagsLGM.C.GEMS_EXAMPLITE, ItemsLGM.EXAMPLITE_CRYSTAL);
        this.putTag(Tags.Items.GEMS, this::gems);
        this.putTag(ItemTagsLGM.C.INGOTS_EMBERIUM, this::ingotsEmberium);
        this.putTag(Tags.Items.INGOTS, this::ingots);
        //Enchants
        this.putTag(ItemTags.VANISHING_ENCHANTABLE, this::enchantableVanishing);
        this.putTag(ItemTags.DURABILITY_ENCHANTABLE, this::enchantableDurability);
        this.putTag(ItemTags.MINING_ENCHANTABLE, this::enchantableMining);
        this.putTag(ItemTags.MINING_LOOT_ENCHANTABLE, this::enchantableMiningLoot);
        this.putTag(Tags.Items.ENCHANTABLES, this::enchantables);
        //Tools
        this.putTag(ItemTagsLGM.PESTLE, this::pestle);
        this.putTag(ItemTagsLGM.PESTLE_STONE, this::pestleStone);
        this.putTag(ItemTagsLGM.C.TOOLS_PESTLE, ItemTagsLGM.PESTLE);
        this.putTag(ItemTagsLGM.HAMMER, this::hammer);
        this.putTag(ItemTagsLGM.C.TOOLS_HAMMER, ItemTagsLGM.HAMMER);
        //Tools Plus
        this.putTag(Tags.Items.MINING_TOOL_TOOLS, this::toolsMiningTool);
        this.putTag(ItemTags.CLUSTER_MAX_HARVESTABLES, this::clusterMaxHarvestables);
        this.putTag(ItemTags.BREAKS_DECORATED_POTS, this::breaksDecoratedPots);
        this.putTag(Tags.Items.TOOLS, this::tools);
        //Custom
        this.putTag(ItemTagsLGM.MORTAR, this::mortar);
        this.putTag(ItemTagsLGM.MORTAR_STONE, this::mortarStone);
        this.putTag(ItemTagsLGM.FLARE_BULLET, this::flareBullet);
    }

    private void putTag(TagKey<Item> key, ItemLike item) {
        this.tag(key).add(item.asItem());
    }

    private void putTag (TagKey<Item> key, TagKey<Item> tag) {
        this.tag(key).addTag(tag);
    }

    private void putTag(TagKey<Item> key, Tag.Consumer<Item> all) {
        Tag.of(this.tag(key), all).acceptAndSave();
    }
}
