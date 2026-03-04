package net.i2mine.letsgomining.data;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.levelgen.BiomeModifiersLGM;
import net.i2mine.letsgomining.world.level.levelgen.feature.ConfiguredFeaturesLGM;
import net.i2mine.letsgomining.world.level.levelgen.placement.PlacedFeaturesLGM;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class DatapackProviderLGM extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ConfiguredFeaturesLGM::bootstrap)
            .add(Registries.PLACED_FEATURE, PlacedFeaturesLGM::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, BiomeModifiersLGM::bootstrap);

    public DatapackProviderLGM(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(LGM.MODID));
    }
}
