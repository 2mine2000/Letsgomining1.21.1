package net.i2mine.letsgomining.world.item;

import net.i2mine.letsgomining.LGM;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CreativeModeTabsLGM {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LGM.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> LGM_TAB = register("lgm", ItemsLGM.EMBERIUM_INGOT, (parameters, output) -> {
        //output.accept(ItemsLGM.EXAMPLITE_ORE);
        //output.accept(ItemsLGM.DEEPSLATE_EXAMPLITE_ORE);
        //output.accept(ItemsLGM.RAW_EXAMPLITE);
        //output.accept(ItemsLGM.EXAMPLITE_CRYSTAL);
        output.accept(ItemsLGM.EMBERIUM_ORE);
        output.accept(ItemsLGM.DEEPSLATE_EMBERIUM_ORE);
        output.accept(ItemsLGM.RAW_EMBERIUM);
        output.accept(ItemsLGM.EMBERIUM_INGOT_COLD);
        output.accept(ItemsLGM.EMBERIUM_INGOT);
        output.accept(ItemsLGM.EMBERIUM_INGOT_HOT);

        output.accept(ItemsLGM.OAK_MORTAR);
        output.accept(ItemsLGM.SPRUCE_MORTAR);
        output.accept(ItemsLGM.BIRCH_MORTAR);
        output.accept(ItemsLGM.JUNGLE_MORTAR);
        output.accept(ItemsLGM.ACACIA_MORTAR);
        output.accept(ItemsLGM.DARK_OAK_MORTAR);
        output.accept(ItemsLGM.MANGROVE_MORTAR);
        output.accept(ItemsLGM.CHERRY_MORTAR);
        output.accept(ItemsLGM.BAMBOO_MORTAR);
        output.accept(ItemsLGM.CRIMSON_MORTAR);
        output.accept(ItemsLGM.WARPED_MORTAR);
        output.accept(ItemsLGM.STONE_MORTAR);
        output.accept(ItemsLGM.DEEPSLATE_MORTAR);
        output.accept(ItemsLGM.GRANITE_MORTAR);
        output.accept(ItemsLGM.DIORITE_MORTAR);
        output.accept(ItemsLGM.ANDESITE_MORTAR);
        output.accept(ItemsLGM.TUFF_MORTAR);
        output.accept(ItemsLGM.BLACKSTONE_MORTAR);

        output.accept(ItemsLGM.WOODEN_PESTLE);
        output.accept(ItemsLGM.STONE_PESTLE);
        output.accept(ItemsLGM.STONE_COMPOUND);

        output.accept(ItemsLGM.CAGE);

        output.accept(ItemsLGM.WOODEN_HAMMER);
        output.accept(ItemsLGM.STONE_HAMMER);
        output.accept(ItemsLGM.IRON_HAMMER);
        output.accept(ItemsLGM.GOLDEN_HAMMER);
        output.accept(ItemsLGM.DIAMOND_HAMMER);
        output.accept(ItemsLGM.NETHERITE_HAMMER);

        output.accept(ItemsLGM.FLARE_GUN);
        output.accept(ItemsLGM.WHITE_FLARE_BULLET);
        output.accept(ItemsLGM.LIGHT_GRAY_FLARE_BULLET);
        output.accept(ItemsLGM.GRAY_FLARE_BULLET);
        output.accept(ItemsLGM.BLACK_FLARE_BULLET);
        output.accept(ItemsLGM.BROWN_FLARE_BULLET);
        output.accept(ItemsLGM.RED_FLARE_BULLET);
        output.accept(ItemsLGM.ORANGE_FLARE_BULLET);
        output.accept(ItemsLGM.YELLOW_FLARE_BULLET);
        output.accept(ItemsLGM.LIME_FLARE_BULLET);
        output.accept(ItemsLGM.GREEN_FLARE_BULLET);
        output.accept(ItemsLGM.CYAN_FLARE_BULLET);
        output.accept(ItemsLGM.LIGHT_BLUE_FLARE_BULLET);
        output.accept(ItemsLGM.BLUE_FLARE_BULLET);
        output.accept(ItemsLGM.PURPLE_FLARE_BULLET);
        output.accept(ItemsLGM.MAGENTA_FLARE_BULLET);
        output.accept(ItemsLGM.PINK_FLARE_BULLET);
    });


    //ADD TO EXISTING TABS

    public static void addBuildingBlocks(BuildCreativeModeTabContentsEvent event) {

    }


    //REGISTRATION FUNCTIONS

    private static DeferredHolder<CreativeModeTab, CreativeModeTab> register(String id, ItemLike icon, CreativeModeTab.DisplayItemsGenerator content) {
        return register(id, () -> new ItemStack(icon), content);
    }

    private static DeferredHolder<CreativeModeTab, CreativeModeTab> register(String id, Supplier<ItemStack> icon, CreativeModeTab.DisplayItemsGenerator content) {
        return CREATIVE_MODE_TABS.register(id, () -> CreativeModeTab.builder()
                .icon(icon)
                .title(Component.translatable(String.format("itemGroup.%s.%s", LGM.MODID, id)))
                .displayItems(content)
                .build());
    }

    public static void register(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
    }
}
