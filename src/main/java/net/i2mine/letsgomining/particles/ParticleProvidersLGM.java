package net.i2mine.letsgomining.particles;

import net.i2mine.letsgomining.LGM;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = LGM.MODID)
public class ParticleProvidersLGM {
    @SubscribeEvent
    public static void onParticleProvidersRegistry(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ParticleTypesLGM.FLARE_SMOKE.get(), FlareSmokeParticle.Provider::new);
    }
}
