package net.i2mine.letsgomining.data.model;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class BlockStateProviderLGM extends BlockStateProvider {
    public BlockStateProviderLGM(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, LGM.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        this.blockWithItem(BlocksLGM.EXAMPLE_BLOCK);
        this.blockWithItem(BlocksLGM.EXAMPLITE_ORE);
        this.blockWithItem(BlocksLGM.DEEPSLATE_EXAMPLITE_ORE);

        this.blockWithItem(BlocksLGM.EMBERIUM_ORE);
        this.blockWithItem(BlocksLGM.DEEPSLATE_EMBERIUM_ORE);
        this.blockWithItem(BlocksLGM.EMBERIUM_ORE_COLD);
        this.blockWithItem(BlocksLGM.DEEPSLATE_EMBERIUM_ORE_COLD);
        this.blockWithItem(BlocksLGM.EMBERIUM_ORE_HOT);
        this.blockWithItem(BlocksLGM.DEEPSLATE_EMBERIUM_ORE_HOT);
    }

    private void blockWithItem(DeferredBlock<?> block) {
        this.simpleBlockWithItem(block.get(), this.cubeAll(block.get()));
    }
}
