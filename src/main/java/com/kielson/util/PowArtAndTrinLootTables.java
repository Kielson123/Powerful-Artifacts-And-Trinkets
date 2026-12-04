package com.kielson.util;

import com.kielson.item.PowArtAndTrinItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class PowArtAndTrinLootTables {

    public static void initialize() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) {
                return;
            }

            // Shipwrecks (6%)
            if (BuiltInLootTables.SHIPWRECK_TREASURE.equals(key)
                    || BuiltInLootTables.SHIPWRECK_SUPPLY.equals(key)
                    || BuiltInLootTables.SHIPWRECK_MAP.equals(key)) {
                addGemPool(tableBuilder, 0.06f, PowArtAndTrinItems.AQUAMARINE);
            }

            // Villages (5%)
            else if (BuiltInLootTables.VILLAGE_PLAINS_HOUSE.equals(key)
                    || BuiltInLootTables.VILLAGE_DESERT_HOUSE.equals(key)
                    || BuiltInLootTables.VILLAGE_SAVANNA_HOUSE.equals(key)
                    || BuiltInLootTables.VILLAGE_TAIGA_HOUSE.equals(key)
                    || BuiltInLootTables.VILLAGE_TOOLSMITH.equals(key)
                    || BuiltInLootTables.VILLAGE_WEAPONSMITH.equals(key)
                    || BuiltInLootTables.VILLAGE_ARMORER.equals(key)
                    || BuiltInLootTables.VILLAGE_TEMPLE.equals(key)) {
                addGemPool(tableBuilder, 0.05f, PowArtAndTrinItems.PERIDOT);
            }

            // Snowy Village (5%)
            else if (BuiltInLootTables.VILLAGE_SNOWY_HOUSE.equals(key)) {
                addGemPool(tableBuilder, 0.05f, PowArtAndTrinItems.SAPPHIRE, PowArtAndTrinItems.PERIDOT);
            }

            // Ruined Portal (7%)
            else if (BuiltInLootTables.RUINED_PORTAL.equals(key)) {
                addGemPool(tableBuilder, 0.07f, PowArtAndTrinItems.SUNSTONE);
            }

            // Ocean Ruins (7% small / 10% big)
            else if (BuiltInLootTables.UNDERWATER_RUIN_SMALL.equals(key)) {
                addGemPool(tableBuilder, 0.07f, PowArtAndTrinItems.AQUAMARINE, PowArtAndTrinItems.MALACHITE);
            } else if (BuiltInLootTables.UNDERWATER_RUIN_BIG.equals(key)) {
                addGemPool(tableBuilder, 0.10f, PowArtAndTrinItems.AQUAMARINE, PowArtAndTrinItems.MALACHITE);
            }

            // Mineshaft & Dungeon (8%)
            else if (BuiltInLootTables.ABANDONED_MINESHAFT.equals(key)) {
                addGemPool(tableBuilder, 0.08f, PowArtAndTrinItems.OPAL, PowArtAndTrinItems.RUBY);
            } else if (BuiltInLootTables.SIMPLE_DUNGEON.equals(key)) {
                addGemPool(tableBuilder, 0.08f, PowArtAndTrinItems.OPAL);
            }

            // Buried Treasure (12%)
            else if (BuiltInLootTables.BURIED_TREASURE.equals(key)) {
                addGemPool(tableBuilder, 0.12f, PowArtAndTrinItems.AQUAMARINE);
            }

            // Pillager Outpost (13%)
            else if (BuiltInLootTables.PILLAGER_OUTPOST.equals(key)) {
                addGemPool(tableBuilder, 0.13f, PowArtAndTrinItems.TANZANITE, PowArtAndTrinItems.PERIDOT);
            }

            // Jungle Temple (13%)
            else if (BuiltInLootTables.JUNGLE_TEMPLE.equals(key)) {
                addGemPool(tableBuilder, 0.13f, PowArtAndTrinItems.RUBY);
            }

            // Igloo (15%)
            else if (BuiltInLootTables.IGLOO_CHEST.equals(key)) {
                addGemPool(tableBuilder, 0.15f, PowArtAndTrinItems.SAPPHIRE, PowArtAndTrinItems.SUNSTONE);
            }

            // Nether Fortress (13%)
            else if (BuiltInLootTables.NETHER_BRIDGE.equals(key)) {
                addGemPool(tableBuilder, 0.13f, PowArtAndTrinItems.RUBY);
            }

            // Stronghold (15%)
            else if (BuiltInLootTables.STRONGHOLD_CORRIDOR.equals(key)
                    || BuiltInLootTables.STRONGHOLD_CROSSING.equals(key)
                    || BuiltInLootTables.STRONGHOLD_LIBRARY.equals(key)) {
                addGemPool(tableBuilder, 0.15f, PowArtAndTrinItems.OPAL);
            }

            // Bastion Remnant (14% standard / 20% treasure)
            else if (BuiltInLootTables.BASTION_OTHER.equals(key)
                    || BuiltInLootTables.BASTION_BRIDGE.equals(key)
                    || BuiltInLootTables.BASTION_HOGLIN_STABLE.equals(key)) {
                addGemPool(tableBuilder, 0.14f, PowArtAndTrinItems.SUNSTONE, PowArtAndTrinItems.PERIDOT, PowArtAndTrinItems.MALACHITE);
            } else if (BuiltInLootTables.BASTION_TREASURE.equals(key)) {
                addGemPool(tableBuilder, 0.20f, PowArtAndTrinItems.SUNSTONE, PowArtAndTrinItems.PERIDOT, PowArtAndTrinItems.MALACHITE);
            }

            // Trial Chambers (15% normal vault / 22% ominous vault)
            else if (BuiltInLootTables.TRIAL_CHAMBERS_REWARD.equals(key)) {
                addGemPool(tableBuilder, 0.15f, PowArtAndTrinItems.RUBY, PowArtAndTrinItems.TANZANITE, PowArtAndTrinItems.TOPAZ);
            } else if (BuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS.equals(key)) {
                addGemPool(tableBuilder, 0.22f, PowArtAndTrinItems.RUBY, PowArtAndTrinItems.TANZANITE, PowArtAndTrinItems.TOPAZ);
            }

            // Trail Ruins Archaeology (~18% weight in existing single-item pool: 3 / 15 = 20% or 2.6 -> weight 3 vs 12 vanilla entries)
            else if (BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_RARE.equals(key)) {
                tableBuilder.modifyPools(poolBuilder ->
                        poolBuilder.add(LootItem.lootTableItem(PowArtAndTrinItems.OPAL).setWeight(3))
                );
            }

            // Ancient City (22%)
            else if (BuiltInLootTables.ANCIENT_CITY.equals(key)) {
                addGemPool(tableBuilder, 0.22f, PowArtAndTrinItems.SAPPHIRE, PowArtAndTrinItems.TANZANITE);
            }

            // End City (24%)
            else if (BuiltInLootTables.END_CITY_TREASURE.equals(key)) {
                addGemPool(tableBuilder, 0.24f, PowArtAndTrinItems.SUNSTONE, PowArtAndTrinItems.TOPAZ);
            }

            // Woodland Mansion (40%)
            else if (BuiltInLootTables.WOODLAND_MANSION.equals(key)) {
                addGemPool(tableBuilder, 0.40f, PowArtAndTrinItems.PERIDOT, PowArtAndTrinItems.MALACHITE);
            }
        });
    }

    private static void addGemPool(LootTable.Builder tableBuilder, float chance, Item... gems) {
        LootPool.Builder pool = LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(chance));
        for (Item gem : gems) {
            pool.add(LootItem.lootTableItem(gem));
        }
        tableBuilder.withPool(pool);
    }
}
