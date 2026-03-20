package net.i2mine.letsgomining.world.entity;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class EntityTypesLGM {
    public static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, LGM.MODID);

    public static final Supplier<EntityType<FlareProjectile>> FLARE = TYPES.register("flare", ()-> EntityType.Builder.<FlareProjectile>of((FlareProjectile::new), MobCategory.MISC).sized(0.1f, 0.1f).fireImmune().clientTrackingRange(1024).updateInterval(1).build("flare"));

    public static void register(IEventBus bus) {
        TYPES.register(bus);
    }
}
