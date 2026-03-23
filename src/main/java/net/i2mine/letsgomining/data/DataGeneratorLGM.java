package net.i2mine.letsgomining.data;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.data.loot.BlockLootProviderLGM;
import net.i2mine.letsgomining.data.model.BlockStateProviderLGM;
import net.i2mine.letsgomining.data.model.ItemModelProviderLGM;
import net.i2mine.letsgomining.data.particle.ParticleDescriptionProviderLGM;
import net.i2mine.letsgomining.data.recipe.RecipeProviderLGM;
import net.i2mine.letsgomining.data.tags.BlockTagsProviderLGM;
import net.i2mine.letsgomining.data.tags.ItemTagsProviderLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = LGM.MODID)
public class DataGeneratorLGM {

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(BlockLootProviderLGM::new, LootContextParamSets.BLOCK)), lookupProvider));

        generator.addProvider(event.includeServer(), new RecipeProviderLGM(output, lookupProvider));

        BlockTagsProvider blockTagsProvider = new BlockTagsProviderLGM(output, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTagsProvider);
        generator.addProvider(event.includeServer(), new ItemTagsProviderLGM(output, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));

        generator.addProvider(event.includeClient(), new ItemModelProviderLGM(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new BlockStateProviderLGM(output, existingFileHelper));

        generator.addProvider(event.includeClient(), new ParticleDescriptionProviderLGM(output, existingFileHelper));

        generator.addProvider(event.includeServer(), new DatapackProviderLGM(output, lookupProvider));
    }
}
