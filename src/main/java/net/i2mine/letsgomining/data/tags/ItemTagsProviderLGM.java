package net.i2mine.letsgomining.data.tags;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.tags.BlockTagsLGM;
import net.i2mine.letsgomining.tags.ItemTagsLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.references.Items;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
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
    private void exampliteOres(Set<DeferredItem<?>> items) {
        items.add(ItemsLGM.EXAMPLITE_ORE);
        items.add(ItemsLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    private void oresInGroundStone(Set<DeferredItem<?>> items) {
        items.add(ItemsLGM.EXAMPLITE_ORE);
    }

    private void oresInGroundDeepslate(Set<DeferredItem<?>> items) {
        items.add(ItemsLGM.DEEPSLATE_EXAMPLITE_ORE);
    }

    private void ores(Set<DeferredItem<?>> items) {
        this.exampliteOres(items);
    }

    private void oreRateSingular(Set<DeferredItem<?>> items) {
        this.exampliteOres(items);
    }

    //RAW MATERIALS
    private void rawMaterialsExamplite(Set<DeferredItem<?>> items) {
        items.add(ItemsLGM.RAW_EXAMPLITE);
    }

    private void rawMaterials(Set<DeferredItem<?>> items) {
        this.rawMaterialsExamplite(items);
    }

    //RESOURCE MATERIALS
    private void gemsExamplite(Set<DeferredItem<?>> items) {
        items.add(ItemsLGM.EXAMPLITE_CRYSTAL);
    }

    private void gems(Set<DeferredItem<?>> items) {
        this.gemsExamplite(items);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        //Ores
        this.putTag(ItemTagsLGM.EXAMPLITE_ORES, this::exampliteOres);
        this.putTag(ItemTagsLGM.C.ORES_EXAMPLITE, this::exampliteOres);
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

    private void putTag(TagKey<Item> key, Consumer<Set<DeferredItem<?>>> items) {
        IntrinsicTagAppender<Item> tag = tag(key);
        Set<DeferredItem<?>> all = new HashSet<>();
        items.accept(all);
        for (DeferredItem<?> block : all)
            tag.add(block.get());
    }
}
