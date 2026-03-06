package net.i2mine.letsgomining.data.tags;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.tags.ItemTagsLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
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

public class ItemTagsProviderLGM extends ItemTagsProvider {
    public ItemTagsProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, LGM.MODID, existingFileHelper);
    }

    //ORES
    private void exampliteOres(Set<ItemLike> items) {
        items.add(ItemsLGM.EXAMPLITE_ORE);
        items.add(ItemsLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    private void oresInGroundStone(Set<ItemLike> items) {
        items.add(ItemsLGM.EXAMPLITE_ORE);
    }

    private void oresInGroundDeepslate(Set<ItemLike> items) {
        items.add(ItemsLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    private void ores(Set<TagKey<Item>> tags) {
        tags.add(ItemTagsLGM.EXAMPLITE_ORES);
    }

    private void oreRateSingular(Set<TagKey<Item>> tags) {
        tags.add(ItemTagsLGM.EXAMPLITE_ORES);
    }

    //RAW MATERIALS
    private void rawMaterialsExamplite(Set<ItemLike> items) {
        items.add(ItemsLGM.RAW_EXAMPLITE);
    }

    private void rawMaterials(Set<TagKey<Item>> tags) {
        tags.add(ItemTagsLGM.C.RAW_MATERIALS_EXAMPLITE);
    }

    //RESOURCE MATERIALS
    private void gemsExamplite(Set<ItemLike> items) {
        items.add(ItemsLGM.EXAMPLITE_CRYSTAL);
    }

    private void gems(Set<TagKey<Item>> tags) {
        tags.add(ItemTagsLGM.C.GEMS_EXAMPLITE);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        //Ores
        this.putTag(ItemTagsLGM.EXAMPLITE_ORES, this::exampliteOres);
        this.putTag(ItemTagsLGM.C.ORES_EXAMPLITE, (TagConsumer) tags->tags.add(ItemTagsLGM.EXAMPLITE_ORES));
        this.putTag(Tags.Items.ORES_IN_GROUND_STONE, this::oresInGroundStone);
        this.putTag(Tags.Items.ORES_IN_GROUND_DEEPSLATE, this::oresInGroundDeepslate);
        this.putTag(Tags.Items.ORES, this::ores);
        this.putTag(Tags.Items.ORE_RATES_SINGULAR, this::oreRateSingular);
        //Raw Materials
        this.putTag(ItemTagsLGM.C.RAW_MATERIALS_EXAMPLITE, this::rawMaterialsExamplite);
        this.putTag(Tags.Items.RAW_MATERIALS, this::rawMaterials);
        //Resource Materials
        this.putTag(ItemTagsLGM.C.GEMS_EXAMPLITE, this::gemsExamplite);
        this.putTag(Tags.Items.GEMS, this::gems);

    }

    private void putTag(TagKey<Item> key, ItemConsumer items) {
        Set<ItemLike> all = new HashSet<>();
        items.accept(all);
        putTag(key, all, Set.of());
    }

    private void putTag(TagKey<Item> key, TagConsumer tags) {
        Set<TagKey<Item>> all = new HashSet<>();
        tags.accept(all);
        putTag(key, Set.of(), all);
    }

    private void putTag(TagKey<Item> key, BothConsumer both) {
        Set<ItemLike> items = new HashSet<>();
        Set<TagKey<Item>> tags = new HashSet<>();
        both.accept(items, tags);
        putTag(key, items, tags);
    }

    private void putTag(TagKey<Item> key, Set<ItemLike> blocks, Set<TagKey<Item>> tags) {
        IntrinsicTagAppender<Item> tag = tag(key);
        for (TagKey<Item> tagKey : tags)
            tag.addTag(tagKey);
        for (ItemLike item : blocks)
            tag.add(item.asItem());
    }

    @FunctionalInterface
    public interface ItemConsumer extends Consumer<Set<ItemLike>> {}

    @FunctionalInterface
    public interface TagConsumer extends Consumer<Set<TagKey<Item>>> {}

    @FunctionalInterface
    public interface BothConsumer {
        void accept(Set<ItemLike> items, Set<TagKey<Item>> tags);
    }
}
