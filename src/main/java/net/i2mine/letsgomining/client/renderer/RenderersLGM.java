package net.i2mine.letsgomining.client.renderer;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.level.block.entity.BlockEntityTypesLGM;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import java.util.function.Supplier;

@EventBusSubscriber(modid = LGM.MODID)
public class RenderersLGM {
    @SubscribeEvent
    public static void onBlockEntityRenderersRegistry(EntityRenderersEvent.RegisterRenderers event) {
        register(event, BlockEntityTypesLGM.MORTAR, MortarRenderer::new);
    }

    private static <T extends BlockEntity> void register(EntityRenderersEvent.RegisterRenderers event, Supplier<BlockEntityType<T>> blockEntity, BlockEntityRendererProvider<T> renderer) {
        event.registerBlockEntityRenderer(blockEntity.get(), renderer);
    }
}

