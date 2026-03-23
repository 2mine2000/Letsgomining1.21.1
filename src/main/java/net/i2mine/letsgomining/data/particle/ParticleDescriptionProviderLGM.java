package net.i2mine.letsgomining.data.particle;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.particles.ParticleTypesLGM;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.ParticleDescriptionProvider;

import java.util.function.Supplier;

public class ParticleDescriptionProviderLGM extends ParticleDescriptionProvider {
    public ParticleDescriptionProviderLGM(PackOutput output, ExistingFileHelper fileHelper) {
        super(output, fileHelper);
    }

    @Override
    protected void addDescriptions() {
        this.spriteSet(ParticleTypesLGM.FLARE_SMOKE, this.texture("flare_smoke"), 12);
    }

    private ResourceLocation texture(String path) {
        return LGM.resourceLocation(path);
    }

    private <T extends ParticleType<?>> void spriteSet(Supplier<T> type, ResourceLocation baseName, int numOfTextures) {
        this.spriteSet(type.get(), baseName, numOfTextures, false);
    }
}
