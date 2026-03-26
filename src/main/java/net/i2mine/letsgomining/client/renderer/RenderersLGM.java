package net.i2mine.letsgomining.client.renderer;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.client.renderer.block.MortarRenderer;
import net.i2mine.letsgomining.client.renderer.entity.FlareRenderer;
import net.i2mine.letsgomining.world.entity.EntityTypesLGM;
import net.i2mine.letsgomining.world.level.block.entity.BlockEntityTypesLGM;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import java.util.function.Supplier;

@EventBusSubscriber(modid = LGM.MODID, value = Dist.CLIENT)
public class RenderersLGM {
    @SubscribeEvent
    public static void onBlockEntityRenderersRegistry(EntityRenderersEvent.RegisterRenderers event) {
        register(event, BlockEntityTypesLGM.MORTAR, MortarRenderer::new);
    }

    @SubscribeEvent
    public static void onEntityRenderersRegistry(FMLClientSetupEvent event) {
        register(EntityTypesLGM.FLARE, FlareRenderer::new);
    }

    private static <T extends BlockEntity> void register(EntityRenderersEvent.RegisterRenderers event, Supplier<BlockEntityType<T>> blockEntity, BlockEntityRendererProvider<T> renderer) {
        event.registerBlockEntityRenderer(blockEntity.get(), renderer);
    }

    private static <T extends Entity> void register(Supplier<EntityType<T>> type, EntityRendererProvider<T> renderer) {
        EntityRenderers.register(type.get(), renderer);
    }
}

