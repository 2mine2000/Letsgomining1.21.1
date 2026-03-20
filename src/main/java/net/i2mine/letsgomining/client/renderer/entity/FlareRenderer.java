package net.i2mine.letsgomining.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.entity.FlareProjectile;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

public class FlareRenderer extends EntityRenderer<FlareProjectile> {
    private static final ResourceLocation TEXTURE = LGM.resourceLocation("textures/particle/flare.png");

    public FlareRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull FlareProjectile entity) {
        return TEXTURE;
    }

    public int deathDuration() {
        return 12;
    }

    @Override
    public void render(@NotNull FlareProjectile entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();

        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());

        float scale = (float)(0.15 * Math.sqrt(entity.distanceToSqr(this.entityRenderDispatcher.camera.getPosition())));

        int finalTime = entity.getLifetime() - entity.getMaxLifetime() + this.deathDuration();
        if (finalTime > 0) {
            scale *= 1f - ((float) finalTime) / this.deathDuration();
        }

        poseStack.scale(scale, scale, scale);

        VertexConsumer vertex = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));
        Matrix4f matrix = poseStack.last().pose();

        vertex.addVertex(matrix, -0.5f, -0.5f, 0).setUv(0, 1).setLight(packedLight)
                .setColor(1f, 1f, 1f, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);
        vertex.addVertex(matrix, 0.5f, -0.5f, 0).setUv(1, 1).setLight(packedLight)
                .setColor(1f, 1f, 1f, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);
        vertex.addVertex(matrix, 0.5f, 0.5f, 0).setUv(1, 0).setLight(packedLight)
                .setColor(1f, 1f, 1f, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);
        vertex.addVertex(matrix, -0.5f, 0.5f, 0).setUv(0, 0).setLight(packedLight)
                .setColor(1f, 1f, 1f, 1f).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0);

        poseStack.popPose();

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
