package net.i2mine.letsgomining.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.entity.FlareProjectile;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class FlareRenderer extends EntityRenderer<FlareProjectile> {
    public FlareRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(FlareProjectile entity) {
        return LGM.resourceLocation("particle/flare.png");
    }

    @Override
    public void render(FlareProjectile entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {

    }
}
