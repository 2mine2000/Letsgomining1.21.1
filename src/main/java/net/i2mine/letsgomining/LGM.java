package net.i2mine.letsgomining;

import com.mojang.logging.LogUtils;
import net.i2mine.letsgomining.particles.ParticleTypesLGM;
import net.i2mine.letsgomining.tags.ItemTagsLGM;
import net.i2mine.letsgomining.world.entity.EntityTypesLGM;
import net.i2mine.letsgomining.world.item.CreativeModeTabsLGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.item.crafting.RecipesLGM;
import net.i2mine.letsgomining.world.level.block.BlocksLGM;
import net.i2mine.letsgomining.world.level.block.entity.BlockEntityTypesLGM;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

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
        BlockEntityTypesLGM.register(modEventBus);
        EntityTypesLGM.register(modEventBus);
        ParticleTypesLGM.register(modEventBus);

        // Note that this is necessary if and only if we want *this* class (LGM) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, ConfigLGM.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        //LOGGER.info("HELLO FROM COMMON SETUP");

        /*if (ConfigLGM.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }*/

        //LOGGER.info("{}{}", ConfigLGM.MAGIC_NUMBER_INTRODUCTION.get(), ConfigLGM.MAGIC_NUMBER.getAsInt());

        //ConfigLGM.ITEM_STRINGS.get().forEach((input) -> LOGGER.info("ITEM >> {}", input));
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
            CreativeModeTabsLGM.addBuildingBlocks(event);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        //LOGGER.info("HELLO from server starting");
    }

    @SubscribeEvent
    public void onTooltipGathering(ItemTooltipEvent event) {
        if (BuiltInRegistries.ITEM.getOrCreateTag(ItemTagsLGM.UNUSED).contains(event.getItemStack().getItemHolder())) {
            event.getToolTip().add(Component.translatable("item.lgm.unused.tooltip").withStyle(ChatFormatting.RED));
        }
    }

    public static ResourceLocation resourceLocation(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    public static boolean isInTag(Fluid fluid, TagKey<Fluid> tag) {
        return BuiltInRegistries.FLUID.getOrCreateTag(tag).stream().anyMatch(fluidHolder -> fluidHolder.value() == fluid);
    }
}
