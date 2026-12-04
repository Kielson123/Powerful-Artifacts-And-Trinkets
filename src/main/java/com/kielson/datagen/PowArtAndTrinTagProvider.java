package com.kielson.datagen;

import com.kielson.PowArtAndTrinTags;
import com.kielson.item.PowArtAndTrinItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class PowArtAndTrinTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public PowArtAndTrinTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
        this.builder(PowArtAndTrinTags.RINGS)
                .add(PowArtAndTrinItems.STONE_RING.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.COPPER_RING.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.IRON_RING.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.GOLDEN_RING.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.NETHERITE_RING.builtInRegistryHolder().key());

        this.builder(PowArtAndTrinTags.BRACELETS)
                .add(PowArtAndTrinItems.STONE_BRACELET.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.COPPER_BRACELET.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.IRON_BRACELET.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.GOLDEN_BRACELET.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.NETHERITE_BRACELET.builtInRegistryHolder().key());

        this.builder(PowArtAndTrinTags.NECKLACES)
                .add(PowArtAndTrinItems.STONE_NECKLACE.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.COPPER_NECKLACE.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.IRON_NECKLACE.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.GOLDEN_NECKLACE.builtInRegistryHolder().key())
                .add(PowArtAndTrinItems.NETHERITE_NECKLACE.builtInRegistryHolder().key());
    }
}
