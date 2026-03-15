package net.i2mine.letsgomining.world.level.event;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.CageItem;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = LGM.MODID)
public class InteractionEvents {
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        Entity entity = event.getTarget();
        Player player = event.getEntity();
        Level level = event.getLevel();
        ItemStack stack = event.getItemStack();

        if (entity instanceof LivingEntity living && stack.getItem() instanceof CageItem cage) {
            cancelIfNecessary(event, cage.onEntityInteraction(level, player, living, stack));
        }
    }

    private static void cancelIfNecessary(PlayerInteractEvent.EntityInteract event, InteractionResult result) {
        if (result.consumesAction()) {
            event.setCancellationResult(result);
            event.setCanceled(true);
        }
    }
}
