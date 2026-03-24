package net.i2mine.letsgomining.world.level.levelgen.feature;

import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class OreConfiguredFeatures {
    //public static final ResourceKey<ConfiguredFeature<?, ?>> EXAMPLITE_ORE_KEY = ConfiguredFeaturesLGM.registerKey("examplite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> EMBERIUM_ORE_KEY = ConfiguredFeaturesLGM.registerKey("emberium_ore");


    protected static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = match(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = match(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        /*register(context, EXAMPLITE_ORE_KEY, targetDefaultDB(Map.of(
                stoneReplaceables, BlocksLGM.EXAMPLITE_ORE,
                deepslateReplaceables, BlocksLGM.DEEPSLATE_EXAMPLITE_ORE)), 5);*/

        register(context, EMBERIUM_ORE_KEY, targetDefaultDB(Map.of(
                stoneReplaceables, BlocksLGM.EMBERIUM_ORE,
                deepslateReplaceables, BlocksLGM.DEEPSLATE_EMBERIUM_ORE)), 4);
    }


    private static RuleTest match(TagKey<Block> tag) {
        return new TagMatchTest(tag);
    }

    private static RuleTest match(Block block) {
        return new BlockMatchTest(block);
    }

    private static RuleTest match(DeferredBlock<?> block) {
        return match(block.get());
    }

    private static List<OreConfiguration.TargetBlockState> target(Map<RuleTest, BlockState> targets) {
        List<OreConfiguration.TargetBlockState> all = new ArrayList<>();
        for (RuleTest ruleTest : targets.keySet())
            all.add(target(ruleTest, targets.get(ruleTest)));
        return all;
    }

    private static List<OreConfiguration.TargetBlockState> target(Set<RuleTest> ruleTests, BlockState state) {
        List<OreConfiguration.TargetBlockState> all = new ArrayList<>();
        for (RuleTest ruleTest : ruleTests)
            all.add(target(ruleTest, state));
        return all;
    }

    private static OreConfiguration.TargetBlockState target(RuleTest ruleTest, BlockState state) {
        return OreConfiguration.target(ruleTest, state);
    }

    private static List<OreConfiguration.TargetBlockState> targetDefault(Map<RuleTest, Block> targets) {
        List<OreConfiguration.TargetBlockState> all = new ArrayList<>();
        for (RuleTest ruleTest : targets.keySet())
            all.add(targetDefault(ruleTest, targets.get(ruleTest)));
        return all;
    }

    private static List<OreConfiguration.TargetBlockState> targetDefault(Set<RuleTest> ruleTests, Block block) {
        return target(ruleTests, block.defaultBlockState());
    }

    private static OreConfiguration.TargetBlockState targetDefault(RuleTest ruleTest, Block block) {
        return target(ruleTest, block.defaultBlockState());
    }

    private static List<OreConfiguration.TargetBlockState> targetDefaultDB(Map<RuleTest, DeferredBlock<?>> targets) {
        List<OreConfiguration.TargetBlockState> all = new ArrayList<>();
        for (RuleTest ruleTest : targets.keySet())
            all.add(targetDefault(ruleTest, targets.get(ruleTest).get()));
        return all;
    }

    private static List<OreConfiguration.TargetBlockState> targetDefault(Set<RuleTest> ruleTests, DeferredBlock<?> block) {
        return targetDefault(ruleTests, block.get());
    }

    private static OreConfiguration.TargetBlockState targetDefault(RuleTest ruleTest, DeferredBlock<?> block) {
        return targetDefault(ruleTest, block.get());
    }


    private static void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, List<OreConfiguration.TargetBlockState> targets, int size, float discardChanceOnAirExposure) {
        ConfiguredFeaturesLGM.register(context, key, Feature.ORE, new OreConfiguration(targets, size, discardChanceOnAirExposure));
    }

    private static void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, List<OreConfiguration.TargetBlockState> targets, int size) {
        register(context, key, targets, size, 0.0f);
    }
}
