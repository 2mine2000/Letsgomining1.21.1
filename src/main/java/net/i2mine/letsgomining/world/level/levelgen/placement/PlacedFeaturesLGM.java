package net.i2mine.letsgomining.world.level.levelgen.placement;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.List;

public class PlacedFeaturesLGM {

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        OrePlacedFeatures.bootstrap(context, configuredFeatures);
    }

    protected static ResourceKey<PlacedFeature> registerKey(String key) {
        return ResourceKey.create(Registries.PLACED_FEATURE, LGM.resourceLocation(key));
    }

    protected static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> resourceKey, Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(resourceKey, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
