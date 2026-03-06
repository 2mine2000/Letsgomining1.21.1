package net.i2mine.letsgomining.world.level.event;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.crafting.RecipesLGM;
import net.i2mine.letsgomining.world.item.crafting.SubmergingInput;
import net.i2mine.letsgomining.world.item.crafting.SubmergingRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import java.util.Optional;

@EventBusSubscriber(modid = LGM.MODID)
public class SubmergingRecipeExecutor {
    @SubscribeEvent
    public static void onEntityTickPost(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof ItemEntity itemEntity)
            handleSubmergingRecipe(itemEntity.level(), itemEntity);
    }

    private static void handleSubmergingRecipe(Level level, ItemEntity itemEntity) {
        if (level.isClientSide || !itemEntity.isInFluidType()) return;

        BlockPos pos = itemEntity.blockPosition();
        ItemStack stack = itemEntity.getItem();
        FluidState fluidState = level.getFluidState(pos);
        CompoundTag tag = itemEntity.getPersistentData();

        if (fluidState.isEmpty()) {
            if (tag.contains("SubmergingRecipeProgress"))
                replaceItem(itemEntity, stack, level);
            return;
        }

        RecipeManager recipeManager = level.getRecipeManager();
        Fluid fluid = fluidState.getType();
        Optional<RecipeHolder<SubmergingRecipe>> optionalRecipeHolder = recipeManager.getRecipeFor(RecipesLGM.SUBMERGING.get(), new SubmergingInput(stack, fluid), level);

        if (optionalRecipeHolder.isPresent())
            updateRecipeState((ServerLevel) level, optionalRecipeHolder.get(), itemEntity, stack, tag, fluid);
        else if (tag.contains("SubmergingRecipeProgress") || tag.contains("SubmergingCurrentRecipe"))
            replaceItem(itemEntity, stack, level);

    }

    private static void updateRecipeState(ServerLevel level, RecipeHolder<SubmergingRecipe> recipeHolder, ItemEntity itemEntity, ItemStack stack, CompoundTag tag, Fluid fluid) {
        itemEntity.setUnlimitedLifetime();

        int progress = tag.getInt("SubmergingRecipeProgress");
        RandomSource random = level.getRandom();

        String id = recipeHolder.id().toString();
        if (!tag.contains("SubmergingCurrentRecipe") || !tag.getString("SubmergingCurrentRecipe").equals(id)) {
            tag.putString("SubmergingCurrentRecipe", id);
            sendPrettyFluidParticles(level, random, fluid, itemEntity, 7);
            playFluidSound(level, itemEntity, fluid, 0.6f);
            progress = 0;
        }
        progress++;
        SubmergingRecipe recipe = recipeHolder.value();

        if (progress >= recipe.time())
            craft(level, random, recipe, itemEntity, stack, fluid);
        else {
            tag.putInt("SubmergingRecipeProgress", progress);
            if (random.nextFloat() < 0.1) {
                sendPrettyFluidParticles(level, random, fluid, itemEntity, 3);
                level.playSound(null, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(),
                        LGM.isInTag(fluid, FluidTags.LAVA) ? SoundEvents.POINTED_DRIPSTONE_DRIP_LAVA_INTO_CAULDRON : SoundEvents.POINTED_DRIPSTONE_DRIP_WATER_INTO_CAULDRON,
                        SoundSource.BLOCKS, 1, random.nextFloat()/5 + 0.75f);

            }
        }
    }

    private static void craft(ServerLevel level, RandomSource random, SubmergingRecipe recipe, ItemEntity itemEntity, ItemStack stack, Fluid fluid) {
        ItemStack result = recipe.output().copy();
        int inputCount = stack.getCount();
        int recipeRestCount = inputCount % recipe.inputCount();

        int recipeOutputCount = 0;
        int resultStackCount = result.getCount();
        float proba = recipe.successProbability();
        for (int i = 0; i < inputCount/recipe.inputCount(); i++) {
            if (random.nextFloat() < proba)
                recipeOutputCount += resultStackCount;
        }

        sendPrettyFluidParticles(level, random, fluid, itemEntity, 5);
        playFluidSound(level, itemEntity, fluid, 1.75f);

        int currentCount = recipeOutputCount;
        while (currentCount > 0) {
            if (currentCount > 64) {
                summonItem(itemEntity, new ItemStack(result.getItem(), 64), level);
                currentCount-=64;
            }else {
                replaceItem(itemEntity, new ItemStack(result.getItem(), currentCount), level);
                currentCount = 0;
            }
        }
        if (recipeRestCount > 0) {
            stack.setCount(recipeRestCount);
            summonItem(itemEntity, stack, level);
        }
    }

    private static void sendPrettyFluidParticles(ServerLevel level, RandomSource random, Fluid fluid, ItemEntity entity, int count) {
        ParticleOptions particle = fluid.defaultFluidState().getDripParticle();
        if (particle == null) return;
        float width = entity.getBbWidth() * 1.1f;
        float height = entity.getBbHeight() * 1.1f;

        for (int i = 0; i < count; i++)
            level.sendParticles(particle, entity.getX() - width/2 + random.nextFloat()*width, entity.getY() + height/3*2 + random.nextFloat()*height/2, entity.getZ() - width/2 + random.nextFloat()*width, 1, 0, 0, 0, 0);
    }

    private static void playFluidSound(Level level, ItemEntity entity, Fluid fluid, float pitch) {
        SoundEvent soundEvent = fluid.getPickupSound().orElse(SoundEvents.BUCKET_FILL);
        level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), soundEvent, SoundSource.BLOCKS, 1, pitch);
    }

    private static void summonItem(ItemEntity base, ItemStack stack, Level level) {
        Vec3 delta = base.getDeltaMovement();
        level.addFreshEntity(new ItemEntity(level, base.getX(), base.getY(), base.getZ(), stack, delta.x, delta.y, delta.z));
    }

    private static void replaceItem(ItemEntity entity, ItemStack stack, Level level) {
        entity.remove(Entity.RemovalReason.KILLED);
        summonItem(entity, stack, level);
    }
}
