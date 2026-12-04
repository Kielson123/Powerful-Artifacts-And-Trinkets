package com.kielson.datagen.translations;

import com.kielson.item.PowArtAndTrinItemGroups;
import com.kielson.item.PowArtAndTrinItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PowArtAndTrinPolishLangProvider extends FabricLanguageProvider {
    public PowArtAndTrinPolishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, "pl_pl", registryLookup);
    };

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider registryLookup, @NonNull TranslationBuilder translationBuilder) {
        translationBuilder.add(PowArtAndTrinItemGroups.POW_ART_AND_TRIN_KEY, "Powerful Artifacts & Trinkets");
        translationBuilder.add("item.modifiers.ring", "Gdy w miejscu na pierścień:");
        translationBuilder.add("item.modifiers.bracelet", "Gdy w miejscu na bransoletkę:");
        translationBuilder.add("item.modifiers.necklace", "Gdy w miejscu na naszyjnik:");
        translationBuilder.add("item.modifiers.jewelry", "Gdy w dowolnym miejscu na biżuterię:");

        translationBuilder.add(PowArtAndTrinItems.STONE_RING, "Kamienny pierścień");
        translationBuilder.add(PowArtAndTrinItems.COPPER_RING, "Miedziany pierścień");
        translationBuilder.add(PowArtAndTrinItems.IRON_RING, "Żelazny pierścień");
        translationBuilder.add(PowArtAndTrinItems.GOLDEN_RING, "Złoty pierścień");
        translationBuilder.add(PowArtAndTrinItems.NETHERITE_RING, "Netherytowy pierścień");

        translationBuilder.add(PowArtAndTrinItems.STONE_BRACELET, "Kamienna bransoletka");
        translationBuilder.add(PowArtAndTrinItems.COPPER_BRACELET, "Miedziana bransoletka");
        translationBuilder.add(PowArtAndTrinItems.IRON_BRACELET, "Żelazna bransoletka");
        translationBuilder.add(PowArtAndTrinItems.GOLDEN_BRACELET, "Złota bransoletka");
        translationBuilder.add(PowArtAndTrinItems.NETHERITE_BRACELET, "Netherytowa bransoletka");

        translationBuilder.add(PowArtAndTrinItems.STONE_NECKLACE, "Kamienny naszyjnik");
        translationBuilder.add(PowArtAndTrinItems.COPPER_NECKLACE, "Miedziany naszyjnik");
        translationBuilder.add(PowArtAndTrinItems.IRON_NECKLACE, "Żelazny naszyjnik");
        translationBuilder.add(PowArtAndTrinItems.GOLDEN_NECKLACE, "Złoty naszyjnik");
        translationBuilder.add(PowArtAndTrinItems.NETHERITE_NECKLACE, "Netherytowy naszyjnik");

        translationBuilder.add(PowArtAndTrinItems.RUBY, "Rubin");
        translationBuilder.add(PowArtAndTrinItems.PERIDOT, "Perydot");
        translationBuilder.add(PowArtAndTrinItems.TANZANITE, "Tanzanit");
        translationBuilder.add(PowArtAndTrinItems.SUNSTONE, "Kamień słoneczny");
        translationBuilder.add(PowArtAndTrinItems.AQUAMARINE, "Akwamaryn");
        translationBuilder.add(PowArtAndTrinItems.MALACHITE, "Malachit");
        translationBuilder.add(PowArtAndTrinItems.SAPPHIRE, "Szafir");
        translationBuilder.add(PowArtAndTrinItems.TOPAZ, "Topaz");
        translationBuilder.add(PowArtAndTrinItems.OPAL, "Opal");
    }
}
