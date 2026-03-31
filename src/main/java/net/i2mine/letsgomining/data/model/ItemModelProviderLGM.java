package net.i2mine.letsgomining.data.model;

import net.i2mine.letsgomining.LGM;
import net.i2mine.letsgomining.world.item.ItemsLGM;
import net.i2mine.letsgomining.world.item.SingleDyedItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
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

        this.flareBullet(ItemsLGM.WHITE_FLARE_BULLET);
        this.flareBullet(ItemsLGM.LIGHT_GRAY_FLARE_BULLET);
        this.flareBullet(ItemsLGM.GRAY_FLARE_BULLET);
        this.flareBullet(ItemsLGM.BLACK_FLARE_BULLET);
        this.flareBullet(ItemsLGM.BROWN_FLARE_BULLET);
        this.flareBullet(ItemsLGM.RED_FLARE_BULLET);
        this.flareBullet(ItemsLGM.ORANGE_FLARE_BULLET);
        this.flareBullet(ItemsLGM.YELLOW_FLARE_BULLET);
        this.flareBullet(ItemsLGM.LIME_FLARE_BULLET);
        this.flareBullet(ItemsLGM.GREEN_FLARE_BULLET);
        this.flareBullet(ItemsLGM.CYAN_FLARE_BULLET);
        this.flareBullet(ItemsLGM.LIGHT_BLUE_FLARE_BULLET);
        this.flareBullet(ItemsLGM.BLUE_FLARE_BULLET);
        this.flareBullet(ItemsLGM.PURPLE_FLARE_BULLET);
        this.flareBullet(ItemsLGM.MAGENTA_FLARE_BULLET);
        this.flareBullet(ItemsLGM.PINK_FLARE_BULLET);
    }

    public void basicItem(DeferredItem<?> item) {
        this.basicItem(item.get());
    }

    public void handheldItem(DeferredItem<?> item) {
        this.handheldItem(item.get());
    }

    public void texturedItem(DeferredItem<?> item, String texture) {
        this.texturedItem(this.itemId(item), texture);
    }

    public void packedItem(DeferredItem<?> item, String folders) {
        String id = this.itemId(item);
        this.texturedItem(id, String.format("%s/%s", folders, id));
    }

    public void texturedItem(String id, String texture) {
        this.getBuilder(id).parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", LGM.resourceLocation("item/" + texture));
    }

    //Prefabs
    public void flareBullet(DeferredItem<SingleDyedItem> item) {
        this.texturedItem(item, "flare_bullet/" + item.get().getColor().getName());
    }

    public String itemId(DeferredItem<?> item) {
        return BuiltInRegistries.ITEM.getKey(item.get()).toString();
    }
}
