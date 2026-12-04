package com.kielson.datagen;

import com.kielson.datagen.translations.PowArtAndTrinEnglishLangProvider;
import com.kielson.datagen.translations.PowArtAndTrinPolishLangProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.jspecify.annotations.NonNull;

public class PowArtAndTrinDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(@NonNull FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(PowArtAndTrinTagProvider::new);
		pack.addProvider(PowArtAndTrinModelProvider::new);
		pack.addProvider(PowArtAndTrinEnglishLangProvider::new);
		pack.addProvider(PowArtAndTrinPolishLangProvider::new);
	}
}
