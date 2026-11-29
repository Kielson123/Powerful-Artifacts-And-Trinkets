package com.kielson.util;

import com.kielson.item.RingsAndThingsItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class RingsAndThingsLootTables {

    public static void initialize() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) {
                return;
            }

            // Shipwrecks (6%)
            if (BuiltInLootTables.SHIPWRECK_TREASURE.equals(key)
                    || BuiltInLootTables.SHIPWRECK_SUPPLY.equals(key)
                    || BuiltInLootTables.SHIPWRECK_MAP.equals(key)) {
                addGemPool(tableBuilder, 0.06f, RingsAndThingsItems.AQUAMARINE);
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
                addGemPool(tableBuilder, 0.05f, RingsAndThingsItems.PERIDOT);
            }

            // Snowy Village (5%)
            else if (BuiltInLootTables.VILLAGE_SNOWY_HOUSE.equals(key)) {
                addGemPool(tableBuilder, 0.05f, RingsAndThingsItems.SAPPHIRE, RingsAndThingsItems.PERIDOT);
            }

            // Ruined Portal (7%)
            else if (BuiltInLootTables.RUINED_PORTAL.equals(key)) {
                addGemPool(tableBuilder, 0.07f, RingsAndThingsItems.SUNSTONE);
            }

            // Ocean Ruins (7% small / 10% big)
            else if (BuiltInLootTables.UNDERWATER_RUIN_SMALL.equals(key)) {
                addGemPool(tableBuilder, 0.07f, RingsAndThingsItems.AQUAMARINE, RingsAndThingsItems.MALACHITE);
            } else if (BuiltInLootTables.UNDERWATER_RUIN_BIG.equals(key)) {
                addGemPool(tableBuilder, 0.10f, RingsAndThingsItems.AQUAMARINE, RingsAndThingsItems.MALACHITE);
            }

            // Mineshaft & Dungeon (8%)
            else if (BuiltInLootTables.ABANDONED_MINESHAFT.equals(key)) {
                addGemPool(tableBuilder, 0.08f, RingsAndThingsItems.OPAL, RingsAndThingsItems.RUBY);
            } else if (BuiltInLootTables.SIMPLE_DUNGEON.equals(key)) {
                addGemPool(tableBuilder, 0.08f, RingsAndThingsItems.OPAL);
            }

            // Buried Treasure (12%)
            else if (BuiltInLootTables.BURIED_TREASURE.equals(key)) {
                addGemPool(tableBuilder, 0.12f, RingsAndThingsItems.AQUAMARINE);
            }

            // Pillager Outpost (13%)
            else if (BuiltInLootTables.PILLAGER_OUTPOST.equals(key)) {
                addGemPool(tableBuilder, 0.13f, RingsAndThingsItems.TANZANITE, RingsAndThingsItems.PERIDOT);
            }

            // Jungle Temple (13%)
            else if (BuiltInLootTables.JUNGLE_TEMPLE.equals(key)) {
                addGemPool(tableBuilder, 0.13f, RingsAndThingsItems.RUBY);
            }

            // Igloo (15%)
            else if (BuiltInLootTables.IGLOO_CHEST.equals(key)) {
                addGemPool(tableBuilder, 0.15f, RingsAndThingsItems.SAPPHIRE, RingsAndThingsItems.SUNSTONE);
            }

            // Nether Fortress (13%)
            else if (BuiltInLootTables.NETHER_BRIDGE.equals(key)) {
                addGemPool(tableBuilder, 0.13f, RingsAndThingsItems.RUBY);
            }

            // Stronghold (15%)
            else if (BuiltInLootTables.STRONGHOLD_CORRIDOR.equals(key)
                    || BuiltInLootTables.STRONGHOLD_CROSSING.equals(key)
                    || BuiltInLootTables.STRONGHOLD_LIBRARY.equals(key)) {
                addGemPool(tableBuilder, 0.15f, RingsAndThingsItems.OPAL);
            }

            // Bastion Remnant (14% standard / 20% treasure)
            else if (BuiltInLootTables.BASTION_OTHER.equals(key)
                    || BuiltInLootTables.BASTION_BRIDGE.equals(key)
                    || BuiltInLootTables.BASTION_HOGLIN_STABLE.equals(key)) {
                addGemPool(tableBuilder, 0.14f, RingsAndThingsItems.SUNSTONE, RingsAndThingsItems.PERIDOT, RingsAndThingsItems.MALACHITE);
            } else if (BuiltInLootTables.BASTION_TREASURE.equals(key)) {
                addGemPool(tableBuilder, 0.20f, RingsAndThingsItems.SUNSTONE, RingsAndThingsItems.PERIDOT, RingsAndThingsItems.MALACHITE);
            }

            // Trial Chambers (15% normal vault / 22% ominous vault)
            else if (BuiltInLootTables.TRIAL_CHAMBERS_REWARD.equals(key)) {
                addGemPool(tableBuilder, 0.15f, RingsAndThingsItems.RUBY, RingsAndThingsItems.TANZANITE, RingsAndThingsItems.TOPAZ);
            } else if (BuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS.equals(key)) {
                addGemPool(tableBuilder, 0.22f, RingsAndThingsItems.RUBY, RingsAndThingsItems.TANZANITE, RingsAndThingsItems.TOPAZ);
            }

            // Trail Ruins Archaeology (~18% weight in existing single-item pool: 3 / 15 = 20% or 2.6 -> weight 3 vs 12 vanilla entries)
            else if (BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_RARE.equals(key)) {
                tableBuilder.modifyPools(poolBuilder ->
                        poolBuilder.add(LootItem.lootTableItem(RingsAndThingsItems.OPAL).setWeight(3))
                );
            }

            // Ancient City (22%)
            else if (BuiltInLootTables.ANCIENT_CITY.equals(key)) {
                addGemPool(tableBuilder, 0.22f, RingsAndThingsItems.SAPPHIRE, RingsAndThingsItems.TANZANITE);
            }

            // End City (24%)
            else if (BuiltInLootTables.END_CITY_TREASURE.equals(key)) {
                addGemPool(tableBuilder, 0.24f, RingsAndThingsItems.SUNSTONE, RingsAndThingsItems.TOPAZ);
            }

            // Woodland Mansion (40%)
            else if (BuiltInLootTables.WOODLAND_MANSION.equals(key)) {
                addGemPool(tableBuilder, 0.40f, RingsAndThingsItems.PERIDOT, RingsAndThingsItems.MALACHITE);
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
