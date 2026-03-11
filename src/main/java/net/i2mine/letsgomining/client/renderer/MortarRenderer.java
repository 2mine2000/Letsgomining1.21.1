package net.i2mine.letsgomining.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.i2mine.letsgomining.world.level.block.entity.MortarBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

public class MortarRenderer implements BlockEntityRenderer<MortarBlockEntity> {
    private final BlockEntityRendererProvider.Context context;
    public MortarRenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
    }

    @Override
    public void render(MortarBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        NonNullList<ItemStack> stacks = blockEntity.getItems();
        PoseStack f = new PoseStack();

    }

}
