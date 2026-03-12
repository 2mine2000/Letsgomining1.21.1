package net.i2mine.letsgomining.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.i2mine.letsgomining.world.level.block.entity.MortarBlockEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class MortarRenderer implements BlockEntityRenderer<MortarBlockEntity> {
    private final ItemRenderer itemRenderer;
    public MortarRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(MortarBlockEntity blockEntity, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        NonNullList<ItemStack> stacks = blockEntity.getItems();
        NonNullList<Vec3> poses = blockEntity.getItemsRenderPose();
        for (int i = 0; i < stacks.size(); i++)
            this.renderItem(blockEntity, poseStack, bufferSource, stacks.get(i), poses.get(i));
    }

    private void renderItem(MortarBlockEntity blockEntity, PoseStack poseStack, MultiBufferSource bufferSource, ItemStack stack, Vec3 renderPose) {
        Level level = blockEntity.getLevel();

        poseStack.pushPose();

        poseStack.translate(renderPose.x, 0.25f, renderPose.y);
        poseStack.scale(0.25f, 0.25f, 0.25f);
        poseStack.mulPose(Axis.YP.rotationDegrees((float) renderPose.z));

        this.itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED, getLightLevel(level,
                blockEntity.getBlockPos()), OverlayTexture.NO_OVERLAY, poseStack, bufferSource, level, 1);
        poseStack.popPose();
    }

    private int getLightLevel(Level level, BlockPos pos) {
        if (level == null) return 7;
        int bLight = level.getBrightness(LightLayer.BLOCK, pos);
        int sLight = level.getBrightness(LightLayer.SKY, pos);
        return LightTexture.pack(bLight, sLight);
    }

}
