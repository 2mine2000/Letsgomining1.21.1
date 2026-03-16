package net.i2mine.letsgomining.world.level.event;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.CageItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

@EventBusSubscriber(modid = LGM.MODID)
public class EntitySpawnEvents {
    @SubscribeEvent
    public static void onItemEntitySpawn(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof ItemEntity entity) {
            ItemStack stack = entity.getItem();
            if (stack.getItem() instanceof CageItem && stack.has(DataComponents.ENTITY_DATA)) {
                entity.setUnlimitedLifetime();
            }
        }
    }
}
