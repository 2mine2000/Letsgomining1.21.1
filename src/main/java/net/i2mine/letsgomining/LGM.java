package net.i2mine.letsgomining;

import com.mojang.logging.LogUtils;
import net.i2mine.letsgomining.data.recipe.RecipesLGM;
import net.i2mine.letsgomining.world.item.CreativeModeTabsLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.item.crafting.SubmergingInput;
import net.i2mine.letsgomining.world.item.crafting.SubmergingRecipe;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import org.slf4j.Logger;

import java.util.Optional;

@Mod(LGM.MODID)
public class LGM {
    public static final String MODID = "lgm";
    public static final Logger LOGGER = LogUtils.getLogger();

    public LGM(IEventBus modEventBus, ModContainer modContainer) {

        modEventBus.addListener(this::commonSetup);

        BlocksLGM.register(modEventBus);
        ItemsLGM.register(modEventBus);
        CreativeModeTabsLGM.register(modEventBus);

        RecipesLGM.register(modEventBus);

        // Note that this is necessary if and only if we want *this* class (LGM) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
            CreativeModeTabsLGM.addBuildingBlocks(event);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }

    @SubscribeEvent
    public void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof ItemEntity itemEntity) {
            Level level = itemEntity.level();

            if (level.isClientSide) return;

            BlockPos pos = itemEntity.blockPosition();

            ItemStack stack = itemEntity.getItem();
            FluidState fluidState = level.getFluidState(pos);

            CompoundTag tag = itemEntity.getPersistentData();

            if (fluidState.isEmpty()) {
                if (tag.contains("SubmergingRecipeProgress")) {
                    this.replaceItem(itemEntity, stack, level);
                }
                return;
            }

            RecipeManager recipeManager = level.getRecipeManager();
            Optional<RecipeHolder<SubmergingRecipe>> optionalRecipeHolder = recipeManager.getRecipeFor(RecipesLGM.SUBMERGING.get(), new SubmergingInput(stack, fluidState.getType()), level);

            if (optionalRecipeHolder.isPresent()) {
                itemEntity.setUnlimitedLifetime();

                RecipeHolder<SubmergingRecipe> recipeHolder = optionalRecipeHolder.get();
                SubmergingRecipe recipe = recipeHolder.value();

                int progress = tag.getInt("SubmergingRecipeProgress");

                String id = recipeHolder.id().toString();
                if (!tag.contains("SubmergingCurrentRecipe") || !tag.getString("SubmergingCurrentRecipe").equals(id)) {
                    tag.putString("SubmergingCurrentRecipe", id);
                    progress = 0;
                }

                progress++;

                if (progress >= recipe.time()) {
                    ItemStack result = recipe.output().copy();
                    result.setCount(stack.getCount());
                    this.replaceItem(itemEntity, result, level);
                    System.out.println(optionalRecipeHolder.get().id());
                }else tag.putInt("SubmergingRecipeProgress", progress);

            }else if (tag.contains("SubmergingRecipeProgress") || tag.contains("SubmergingCurrentRecipe")){
                this.replaceItem(itemEntity, stack, level);
            }
        }
    }

    private void replaceItem(ItemEntity entity, ItemStack stack, Level level) {
        entity.remove(Entity.RemovalReason.KILLED);
        level.addFreshEntity(new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack, 0, 0, 0));
    }

    public static ResourceLocation resourceLocation(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
