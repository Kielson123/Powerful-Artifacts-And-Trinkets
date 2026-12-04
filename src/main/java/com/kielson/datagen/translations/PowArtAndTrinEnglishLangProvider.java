package com.kielson.datagen.translations;

import com.kielson.item.PowArtAndTrinItemGroups;
import com.kielson.item.PowArtAndTrinItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PowArtAndTrinEnglishLangProvider extends FabricLanguageProvider {
    public PowArtAndTrinEnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, "en_us", registryLookup);
    };

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider registryLookup, @NonNull TranslationBuilder translationBuilder) {
        translationBuilder.add(PowArtAndTrinItemGroups.POW_ART_AND_TRIN_KEY, "Powerful Artifacts & Trinkets");
        translationBuilder.add("item.modifiers.ring", "When in Ring Slot:");
        translationBuilder.add("item.modifiers.bracelet", "When in Bracelet Slot:");
        translationBuilder.add("item.modifiers.necklace", "When in Necklace Slot:");
        translationBuilder.add("item.modifiers.jewelry", "When in Jewelry Slot:");

        translationBuilder.add(PowArtAndTrinItems.STONE_RING, "Stone Ring");
        translationBuilder.add(PowArtAndTrinItems.COPPER_RING, "Copper Ring");
        translationBuilder.add(PowArtAndTrinItems.IRON_RING, "Iron Ring");
        translationBuilder.add(PowArtAndTrinItems.GOLDEN_RING, "Golden Ring");
        translationBuilder.add(PowArtAndTrinItems.NETHERITE_RING, "Netherite Ring");

        translationBuilder.add(PowArtAndTrinItems.STONE_BRACELET, "Stone Bracelet");
        translationBuilder.add(PowArtAndTrinItems.COPPER_BRACELET, "Copper Bracelet");
        translationBuilder.add(PowArtAndTrinItems.IRON_BRACELET, "Iron Bracelet");
        translationBuilder.add(PowArtAndTrinItems.GOLDEN_BRACELET, "Golden Bracelet");
        translationBuilder.add(PowArtAndTrinItems.NETHERITE_BRACELET, "Netherite Bracelet");

        translationBuilder.add(PowArtAndTrinItems.STONE_NECKLACE, "Stone Necklace");
        translationBuilder.add(PowArtAndTrinItems.COPPER_NECKLACE, "Copper Necklace");
        translationBuilder.add(PowArtAndTrinItems.IRON_NECKLACE, "Iron Necklace");
        translationBuilder.add(PowArtAndTrinItems.GOLDEN_NECKLACE, "Golden Necklace");
        translationBuilder.add(PowArtAndTrinItems.NETHERITE_NECKLACE, "Netherite Necklace");

        translationBuilder.add(PowArtAndTrinItems.RUBY, "Ruby");
        translationBuilder.add(PowArtAndTrinItems.PERIDOT, "Peridot");
        translationBuilder.add(PowArtAndTrinItems.TANZANITE, "Tanzanite");
        translationBuilder.add(PowArtAndTrinItems.SUNSTONE, "Sunstone");
        translationBuilder.add(PowArtAndTrinItems.AQUAMARINE, "Aquamarine");
        translationBuilder.add(PowArtAndTrinItems.MALACHITE, "Malachite");
        translationBuilder.add(PowArtAndTrinItems.SAPPHIRE, "Sapphire");
        translationBuilder.add(PowArtAndTrinItems.TOPAZ, "Topaz");
        translationBuilder.add(PowArtAndTrinItems.OPAL, "Opal");
    }
}
