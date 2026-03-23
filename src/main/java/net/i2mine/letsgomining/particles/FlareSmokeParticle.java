package net.i2mine.letsgomining.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ColorParticleOption;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FlareSmokeParticle extends CampfireSmokeParticle {
    protected FlareSmokeParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, float red, float green, float blue) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed, true);
        this.setColor(red, green, blue);
        this.scale(3f);
        this.setSize(0.99f, 0.99f);
        this.lifetime = this.random.nextInt(50) + 750 ;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<ColorParticleOption> {
        SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public @Nullable Particle createParticle(ColorParticleOption type, @NotNull ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            FlareSmokeParticle flareSmokeParticle = new FlareSmokeParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, type.getRed(), type.getGreen(), type.getBlue());
            flareSmokeParticle.pickSprite(this.sprites);
            return flareSmokeParticle;
        }
    }


}
