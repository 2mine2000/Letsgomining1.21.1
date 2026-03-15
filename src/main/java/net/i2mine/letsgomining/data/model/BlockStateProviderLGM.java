package net.i2mine.letsgomining.data.model;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.i2mine.letsgomining.world.level.block.CageBlock;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.MultiPartBlockStateBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class BlockStateProviderLGM extends BlockStateProvider {
    public BlockStateProviderLGM(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, LGM.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        this.blockWithItem(BlocksLGM.EXAMPLITE_ORE);
        this.blockWithItem(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);

        this.customModelBlockWithItem(BlocksLGM.OAK_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.SPRUCE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.BIRCH_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.JUNGLE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.ACACIA_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.DARK_OAK_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.MANGROVE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.CHERRY_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.BAMBOO_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.CRIMSON_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.WARPED_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.STONE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.DEEPSLATE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.GRANITE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.DIORITE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.ANDESITE_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.TUFF_MORTAR);
        this.customModelBlockWithItem(BlocksLGM.BLACKSTONE_MORTAR);

        this.blockWithItem(BlocksLGM.EMBERIUM_ORE);
        this.blockWithItem(BlocksLGM.DEEPSLATE_EMBERIUM_ORE);

        this.cageBlock(BlocksLGM.CAGE);
    }

    private void blockWithItem(DeferredBlock<?> block) {
        this.simpleBlockWithItem(block.get(), this.cubeAll(block.get()));
    }

    private void customModelBlock(DeferredBlock<?> block) {
        this.simpleBlock(block.get(), models().getExistingFile(ResourceLocation.parse(block.getRegisteredName())));
    }

    private void customModelBlock(DeferredBlock<?> block, String path) {
        ResourceLocation location = ResourceLocation.parse(block.getRegisteredName());
        this.simpleBlock(block.get(), models().getExistingFile(
                ResourceLocation.fromNamespaceAndPath(location.getNamespace(), path + "/" + location.getPath())));
    }

    private void customModelBlockWithItem(DeferredBlock<?> block) {
        this.simpleBlockWithItem(block.get(), models().getExistingFile(ResourceLocation.parse(block.getRegisteredName())));
    }

    private void customModelBlockWithItem(DeferredBlock<?> block, String path) {
        ResourceLocation location = ResourceLocation.parse(block.getRegisteredName());
        this.simpleBlockWithItem(block.get(), models().getExistingFile(
                ResourceLocation.fromNamespaceAndPath(location.getNamespace(), path + "/" + location.getPath())));
    }

    private void cageBlock(DeferredBlock<?> block) {
        ResourceLocation location = ResourceLocation.parse(block.getRegisteredName());
        String namespace = location.getNamespace();
        String path = location.getPath();

        MultiPartBlockStateBuilder builder = this.getMultipartBuilder(block.get());
        builder.part().modelFile(this.getModel(namespace, path + "_lower")).addModel().condition(CageBlock.HALF, DoubleBlockHalf.LOWER);
        builder.part().modelFile(this.getModel(namespace, path + "_lower_plate")).addModel().condition(CageBlock.HALF, DoubleBlockHalf.LOWER).condition(CageBlock.DOWN, false);
        ModelFile barsLower = this.getModel(namespace, path + "_lower_bars");
        builder.part().modelFile(barsLower).addModel().condition(CageBlock.HALF, DoubleBlockHalf.LOWER).condition(CageBlock.NORTH, false);
        builder.part().modelFile(barsLower).rotationY(90).addModel().condition(CageBlock.HALF, DoubleBlockHalf.LOWER).condition(CageBlock.EAST, false);
        builder.part().modelFile(barsLower).rotationY(180).addModel().condition(CageBlock.HALF, DoubleBlockHalf.LOWER).condition(CageBlock.SOUTH, false);
        builder.part().modelFile(barsLower).rotationY(270).addModel().condition(CageBlock.HALF, DoubleBlockHalf.LOWER).condition(CageBlock.WEST, false);

        builder.part().modelFile(this.getModel(namespace, path + "_upper")).addModel().condition(CageBlock.HALF, DoubleBlockHalf.UPPER);
        builder.part().modelFile(this.getModel(namespace, path + "_upper_plate")).addModel().condition(CageBlock.HALF, DoubleBlockHalf.UPPER).condition(CageBlock.UP, false);
        ModelFile barsUpper = this.getModel(namespace, path + "_upper_bars");
        builder.part().modelFile(barsUpper).addModel().condition(CageBlock.HALF, DoubleBlockHalf.UPPER).condition(CageBlock.NORTH, false);
        builder.part().modelFile(barsUpper).rotationY(90).addModel().condition(CageBlock.HALF, DoubleBlockHalf.UPPER).condition(CageBlock.EAST, false);
        builder.part().modelFile(barsUpper).rotationY(180).addModel().condition(CageBlock.HALF, DoubleBlockHalf.UPPER).condition(CageBlock.SOUTH, false);
        builder.part().modelFile(barsUpper).rotationY(270).addModel().condition(CageBlock.HALF, DoubleBlockHalf.UPPER).condition(CageBlock.WEST, false);
    }

    private ModelFile getModel(String namespace, String path) {
        return this.getModel(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    private ModelFile getModel(ResourceLocation location) {
        return this.models().getExistingFile(location);
    }
}
