package com.kielson.item;

import com.kielson.util.JewelryComponent;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;

import java.util.ArrayList;

import static com.kielson.PowArtAndTrin.MOD_ID;

public class PowArtAndTrinItemGroups {
    public static final ResourceKey<CreativeModeTab> POW_ART_AND_TRIN_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(MOD_ID, MOD_ID)
    );

    public static final CreativeModeTab POW_ART_AND_TRIN_TAB = FabricCreativeModeTab.builder()
            .icon(() -> JewelryComponent.setGem(new ItemStack(PowArtAndTrinItems.STONE_RING), JewelryComponent.Gem.PERIDOT))
            .title(Component.translatable("itemGroup." + MOD_ID))
            .displayItems((_, output) -> {

                for (Item gemItem : getGemItems()) {
                    output.accept(gemItem);
                }

                for(ItemStack itemStack : getJewelryStacks()){
                    output.accept(itemStack);
                }

            })
            .build();

    private static void addItemsToToolsAndUtilities() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content -> {

            for(ItemStack itemStack : getJewelryStacks()){
                content.insertAfter(Items.GOAT_HORN, itemStack);
            }

        });
    }

    private static void addItemsToIngredients() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(content -> {
            content.insertAfter(Items.EMERALD, getGemItems());
        });
    }

    private static Item[] getGemItems() {
        return new Item[]{
                PowArtAndTrinItems.RUBY,
                PowArtAndTrinItems.PERIDOT,
                PowArtAndTrinItems.TANZANITE,
                PowArtAndTrinItems.SUNSTONE,
                PowArtAndTrinItems.AQUAMARINE,
                PowArtAndTrinItems.MALACHITE,
                PowArtAndTrinItems.SAPPHIRE,
                PowArtAndTrinItems.TOPAZ,
                PowArtAndTrinItems.OPAL
        };
    }

    private static ArrayList<ItemStack> getJewelryStacks(){
        Item[][] jewelry = new Item[][]{
                {PowArtAndTrinItems.STONE_RING, PowArtAndTrinItems.COPPER_RING, PowArtAndTrinItems.IRON_RING, PowArtAndTrinItems.GOLDEN_RING, PowArtAndTrinItems.NETHERITE_RING},
                {PowArtAndTrinItems.STONE_BRACELET, PowArtAndTrinItems.COPPER_BRACELET, PowArtAndTrinItems.IRON_BRACELET, PowArtAndTrinItems.GOLDEN_BRACELET, PowArtAndTrinItems.NETHERITE_BRACELET},
                {PowArtAndTrinItems.STONE_NECKLACE, PowArtAndTrinItems.COPPER_NECKLACE, PowArtAndTrinItems.IRON_NECKLACE, PowArtAndTrinItems.GOLDEN_NECKLACE, PowArtAndTrinItems.NETHERITE_NECKLACE}
        };
        ArrayList<ItemStack> items = new ArrayList<>();
        for(int i = 0; i < 3; i++){
            for(JewelryComponent.Gem gem : JewelryComponent.Gem.values()){
                for(Item ringItem : jewelry[i]){
                    items.add(JewelryComponent.setGem(new ItemStack(ringItem), gem));
                }
            }
        }

        return items;
    }

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, POW_ART_AND_TRIN_KEY, POW_ART_AND_TRIN_TAB);
        addItemsToToolsAndUtilities();
        addItemsToIngredients();
    }
}
