package com.kielson;

import com.kielson.item.PowArtAndTrinItemGroups;
import com.kielson.item.PowArtAndTrinItems;
import com.kielson.util.PowArtAndTrinComponents;
import com.kielson.util.PowArtAndTrinLootTables;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PowArtAndTrin implements ModInitializer {
	public static final String MOD_ID = "powerful_artifacts_and_trinkets";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		PowArtAndTrinItems.initialize();
		PowArtAndTrinComponents.initialize();
		PowArtAndTrinItemGroups.initialize();
		PowArtAndTrinTags.initialize();
		PowArtAndTrinLootTables.initialize();
	}
}