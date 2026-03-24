package net.i2mine.letsgomining.data.model;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.Objects;

public class ItemModelProviderLGM extends ItemModelProvider {
    public ItemModelProviderLGM(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, LGM.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        //this.basicItem(ItemsLGM.RAW_EXAMPLITE);
        //this.basicItem(ItemsLGM.EXAMPLITE_CRYSTAL);
        this.basicItem(ItemsLGM.EMBERIUM_INGOT);
        this.basicItem(ItemsLGM.EMBERIUM_INGOT_COLD);
        this.basicItem(ItemsLGM.EMBERIUM_INGOT_HOT);
        this.basicItem(ItemsLGM.RAW_EMBERIUM);
        this.handheldItem(ItemsLGM.WOODEN_PESTLE);
        this.handheldItem(ItemsLGM.STONE_PESTLE);
        this.basicItem(ItemsLGM.STONE_COMPOUND);
        this.handheldItem(ItemsLGM.WOODEN_HAMMER);
        this.handheldItem(ItemsLGM.STONE_HAMMER);
        this.handheldItem(ItemsLGM.IRON_HAMMER);
        this.handheldItem(ItemsLGM.GOLDEN_HAMMER);
        this.handheldItem(ItemsLGM.DIAMOND_HAMMER);
        this.handheldItem(ItemsLGM.NETHERITE_HAMMER);
        this.basicItem(ItemsLGM.FLARE_BULLET);
    }

    public void basicItem(DeferredItem<?> item) {
        this.basicItem(item.get());
    }

    public void handheldItem(DeferredItem<?> item) {
        this.handheldItem(item.get());
    }

    public ItemModelBuilder skipItem(DeferredItem<?> item) {
        return skipItem(item.get());
    }

    public ItemModelBuilder skipItem(Item item) {
        return skipItem(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)));
    }

    public ItemModelBuilder skipItem(ResourceLocation item) {
        return getBuilder(item.toString());
    }
}
