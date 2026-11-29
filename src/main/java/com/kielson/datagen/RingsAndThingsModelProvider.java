package com.kielson.datagen;

import com.kielson.item.RingsAndThingsItems;
import com.kielson.util.JewelryComponent;
import com.kielson.util.RingsAndThingsComponents;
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

public class RingsAndThingsModelProvider extends FabricModelProvider {
    public RingsAndThingsModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockModelGenerators) {

    }

    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerators) {
        generateJewelryItem(RingsAndThingsItems.STONE_RING, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.COPPER_RING, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.IRON_RING, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.GOLDEN_RING, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.NETHERITE_RING, itemModelGenerators);

        generateJewelryItem(RingsAndThingsItems.STONE_BRACELET, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.COPPER_BRACELET, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.IRON_BRACELET, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.GOLDEN_BRACELET, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.NETHERITE_BRACELET, itemModelGenerators);

        generateJewelryItem(RingsAndThingsItems.STONE_NECKLACE, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.COPPER_NECKLACE, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.IRON_NECKLACE, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.GOLDEN_NECKLACE, itemModelGenerators);
        generateJewelryItem(RingsAndThingsItems.NETHERITE_NECKLACE, itemModelGenerators);

        itemModelGenerators.generateFlatItem(RingsAndThingsItems.RUBY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.PERIDOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.TANZANITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.SUNSTONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.AQUAMARINE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.MALACHITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.SAPPHIRE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.TOPAZ, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RingsAndThingsItems.OPAL, ModelTemplates.FLAT_ITEM);
    }

    private void generateJewelryItem(Item item, ItemModelGenerators itemModelGenerators){
        itemModelGenerators.itemModelOutput.accept(item, ItemModelUtils.select(
                new ComponentContents<>(RingsAndThingsComponents.JEWELRY_COMPONENT),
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
