package net.i2mine.letsgomining.world.level.levelgen.placement;

import net.i2mine.letsgomining.world.level.levelgen.feature.OreConfiguredFeatures;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class OrePlacedFeatures {
    //public static final ResourceKey<PlacedFeature> EXAMPLITE_ORE_KEY = PlacedFeaturesLGM.registerKey("examplite_ore");
    public static final ResourceKey<PlacedFeature> EMBERIUM_ORE_KEY = PlacedFeaturesLGM.registerKey("emberium_ore");


    protected static void bootstrap(BootstrapContext<PlacedFeature> context, HolderGetter<ConfiguredFeature<?, ?>> cfs) {
        //register(context, cfs, EXAMPLITE_ORE_KEY, OreConfiguredFeatures.EXAMPLITE_ORE_KEY, commonOreTriangle(4, VerticalAnchor.absolute(-56), VerticalAnchor.absolute(32)));
        register(context, cfs, EMBERIUM_ORE_KEY, OreConfiguredFeatures.EMBERIUM_ORE_KEY, commonOreTriangle(4, VerticalAnchor.aboveBottom(-32), VerticalAnchor.aboveBottom(32)));
    }


    private static List<PlacementModifier> orePlacement(PlacementModifier countPlacement, PlacementModifier heightRange) {
        return List.of(countPlacement, InSquarePlacement.spread(), heightRange, BiomeFilter.biome());
    }

    private static List<PlacementModifier> commonOre(int count, PlacementModifier heightRange) {
        return orePlacement(CountPlacement.of(count), heightRange);
    }

    private static List<PlacementModifier> rareOre(int chance, PlacementModifier heightRange) {
        return orePlacement(RarityFilter.onAverageOnceEvery(chance), heightRange);
    }

    private static List<PlacementModifier> commonOre(int count, HeightProvider height) {
        return orePlacement(CountPlacement.of(count), HeightRangePlacement.of(height));
    }

    private static List<PlacementModifier> rareOre(int chance, HeightProvider height) {
        return orePlacement(RarityFilter.onAverageOnceEvery(chance), HeightRangePlacement.of(height));
    }

    private static List<PlacementModifier> commonOreTriangle(int count, VerticalAnchor min, VerticalAnchor max) {
        return commonOre(count, HeightRangePlacement.triangle(min, max));
    }

    private static List<PlacementModifier> rareOreTriangle(int chance, VerticalAnchor min, VerticalAnchor max) {
        return rareOre(chance, HeightRangePlacement.triangle(min, max));
    }

    private static List<PlacementModifier> commonOreUniform(int count, VerticalAnchor min, VerticalAnchor max) {
        return commonOre(count, HeightRangePlacement.uniform(min, max));
    }

    private static List<PlacementModifier> rareOreUniform(int chance, VerticalAnchor min, VerticalAnchor max) {
        return rareOre(chance, HeightRangePlacement.uniform(min, max));
    }

    private static void register(BootstrapContext<PlacedFeature> context, HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures, ResourceKey<PlacedFeature> key, ResourceKey<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> modifiers) {
        PlacedFeaturesLGM.register(context, key, configuredFeatures.getOrThrow(feature), modifiers);
    }
}
