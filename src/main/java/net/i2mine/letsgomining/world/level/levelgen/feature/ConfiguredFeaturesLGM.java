package net.i2mine.letsgomining.world.level.levelgen.feature;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.*;

public class ConfiguredFeaturesLGM {

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        OreConfiguredFeatures.bootstrap(context);
    }

    protected static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String key) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, LGM.resourceLocation(key));
    }

    protected static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> resourceKey, F feature, FC configuration) {
        context.register(resourceKey, new ConfiguredFeature<>(feature, configuration));
    }
}
