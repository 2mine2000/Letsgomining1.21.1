package net.i2mine.letsgomining.data.tags;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ItemTagsProviderLGM extends ItemTagsProvider {
    public ItemTagsProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, LGM.MODID, existingFileHelper);
    }

    private void putTag(TagKey<Item> key, Consumer<Set<DeferredItem<?>>> items) {
        IntrinsicTagAppender<Item> tag = tag(key);
        Set<DeferredItem<?>> all = new HashSet<>();
        items.accept(all);
        for (DeferredItem<?> block : all)
            tag.add(block.get());
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

    }
}
