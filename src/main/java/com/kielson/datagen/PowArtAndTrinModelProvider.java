package com.kielson.datagen;

import com.kielson.item.PowArtAndTrinItems;
import com.kielson.util.JewelryComponent;
import com.kielson.util.PowArtAndTrinComponents;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.renderer.item.properties.select.ComponentContents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class PowArtAndTrinModelProvider extends FabricModelProvider {
    public PowArtAndTrinModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockModelGenerators) {

    }

    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerators) {
        generateJewelryItem(PowArtAndTrinItems.STONE_RING, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.COPPER_RING, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.IRON_RING, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.GOLDEN_RING, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.NETHERITE_RING, itemModelGenerators);

        generateJewelryItem(PowArtAndTrinItems.STONE_BRACELET, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.COPPER_BRACELET, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.IRON_BRACELET, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.GOLDEN_BRACELET, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.NETHERITE_BRACELET, itemModelGenerators);

        generateJewelryItem(PowArtAndTrinItems.STONE_NECKLACE, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.COPPER_NECKLACE, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.IRON_NECKLACE, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.GOLDEN_NECKLACE, itemModelGenerators);
        generateJewelryItem(PowArtAndTrinItems.NETHERITE_NECKLACE, itemModelGenerators);

        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.RUBY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.PERIDOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.TANZANITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.SUNSTONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.AQUAMARINE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.MALACHITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.SAPPHIRE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.TOPAZ, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(PowArtAndTrinItems.OPAL, ModelTemplates.FLAT_ITEM);
    }

    private void generateJewelryItem(Item item, ItemModelGenerators itemModelGenerators){
        itemModelGenerators.itemModelOutput.accept(item, ItemModelUtils.select(
                new ComponentContents<>(PowArtAndTrinComponents.JEWELRY_COMPONENT),
                ItemModelUtils.when(new JewelryComponent("none"), ItemModelUtils.plainModel(itemModelGenerators.createFlatItemModel(
                        item,
                        "_empty",
                        ModelTemplates.FLAT_ITEM))),
                ItemModelUtils.when(new JewelryComponent("ruby"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_ruby").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_ruby")))),
                ItemModelUtils.when(new JewelryComponent("peridot"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_peridot").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_peridot")))),
                ItemModelUtils.when(new JewelryComponent("tanzanite"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_tanzanite").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_tanzanite")))),
                ItemModelUtils.when(new JewelryComponent("sunstone"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_sunstone").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_sunstone")))),
                ItemModelUtils.when(new JewelryComponent("aquamarine"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_aquamarine").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_aquamarine")))),
                ItemModelUtils.when(new JewelryComponent("malachite"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_malachite").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_malachite")))),
                ItemModelUtils.when(new JewelryComponent("sapphire"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_sapphire").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_sapphire")))),
                ItemModelUtils.when(new JewelryComponent("topaz"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_topaz").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_topaz")))),
                ItemModelUtils.when(new JewelryComponent("opal"), ItemModelUtils.plainModel(itemModelGenerators.generateLayeredItem(
                        TextureMapping.getItemTexture(item, "_opal").sprite(),
                        TextureMapping.getItemTexture(item),
                        TextureMapping.getItemTexture(item, "_opal"))))
            )
        );
    }
}
