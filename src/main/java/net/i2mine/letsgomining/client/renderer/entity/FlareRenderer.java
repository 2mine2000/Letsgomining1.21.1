package net.i2mine.letsgomining.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.entity.FlareProjectile;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

public class FlareRenderer extends EntityRenderer<FlareProjectile> {
    private static final ResourceLocation TEXTURE = LGM.resourceLocation("textures/entity/flare.png");

    public FlareRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull FlareProjectile entity) {
        return TEXTURE;
    }

    public int deathDuration() {
        return 30;
    }

    @Override
    public void render(@NotNull FlareProjectile entity, float entityYaw, float partialTick, PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        System.out.println(packedLight);
        poseStack.pushPose();

        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());

        float scale = (float)(0.2 * Math.sqrt(entity.distanceToSqr(this.entityRenderDispatcher.camera.getPosition())));

        int finalTime = entity.getLifetime() - entity.getMaxLifetime() + this.deathDuration();
        if (finalTime > 0) {
            scale *= 1f - ((float) finalTime) / this.deathDuration();
        }

        poseStack.scale(scale, scale, scale);

        VertexConsumer vertex = buffer.getBuffer(RenderType.entityCutout(TEXTURE));
        Matrix4f matrix = poseStack.last().pose();

        int color = entity.getColor();

        float r = ((color >> 16) & 0xFF) / 255f;
        float g = ((color >> 8) & 0xFF) / 255f;
        float b = (color & 0xFF) / 255f;

        vertex.addVertex(matrix, -0.5f, -0.5f, 0).setUv(0, 1).setLight(0xF000F0)
                .setColor(r, g, b, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);
        vertex.addVertex(matrix, 0.5f, -0.5f, 0).setUv(1, 1).setLight(0xF000F0)
                .setColor(r, g, b, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);
        vertex.addVertex(matrix, 0.5f, 0.5f, 0).setUv(1, 0).setLight(0xF000F0)
                .setColor(r, g, b, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);
        vertex.addVertex(matrix, -0.5f, 0.5f, 0).setUv(0, 0).setLight(0xF000F0)
                .setColor(r, g, b, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);

        poseStack.popPose();

        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }
}
