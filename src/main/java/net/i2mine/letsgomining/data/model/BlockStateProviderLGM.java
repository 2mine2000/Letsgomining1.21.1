package net.i2mine.letsgomining.data.model;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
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
    }

    private void blockWithItem(DeferredBlock<?> block) {
        this.simpleBlockWithItem(block.get(), this.cubeAll(block.get()));
    }

    private void customModelBlockWithItem(DeferredBlock<?> block) {
        this.simpleBlockWithItem(block.get(), models().getExistingFile(ResourceLocation.parse(block.getRegisteredName())));
    }

    private void customModelBlockWithItem(DeferredBlock<?> block, String path) {
        ResourceLocation location = ResourceLocation.parse(block.getRegisteredName());
        this.simpleBlockWithItem(block.get(), models().getExistingFile(
                ResourceLocation.fromNamespaceAndPath(location.getNamespace(), path + "/" + location.getPath())));
    }
}
