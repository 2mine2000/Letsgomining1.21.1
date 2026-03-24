package net.i2mine.letsgomining.world.level.levelgen;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.levelgen.placement.OrePlacedFeatures;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.ArrayList;
import java.util.List;

public class BiomeModifiersLGM {
    public static ResourceKey<BiomeModifier> GLOBAL_OVERWORLD_ORES = registerKey("global_overworld_ores");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        context.register(GLOBAL_OVERWORLD_ORES, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD), features(placedFeatures/*, OrePlacedFeatures.EXAMPLITE_ORE_KEY*/, OrePlacedFeatures.EMBERIUM_ORE_KEY) , GenerationStep.Decoration.UNDERGROUND_ORES
        ));
    }

    @SafeVarargs
    private static HolderSet.Direct<PlacedFeature> features(HolderGetter<PlacedFeature> features, ResourceKey<PlacedFeature>... keys) {
        List<Holder.Reference<PlacedFeature>> all = new ArrayList<>();
        for (ResourceKey<PlacedFeature> key : keys)
            all.add(features.getOrThrow(key));
        return HolderSet.direct(all);
    }

    private static ResourceKey<BiomeModifier> registerKey(String key) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, LGM.resourceLocation(key));
    }
}
