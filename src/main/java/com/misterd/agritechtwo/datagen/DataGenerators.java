package com.misterd.agritechtwo.datagen;

import com.misterd.agritechtwo.AgritechTwo;
import com.misterd.agritechtwo.datagen.custom.ATBlockTagProvider;
import com.misterd.agritechtwo.datagen.custom.ATLootTableProvider;
import com.misterd.agritechtwo.datagen.custom.ATModelProvider;
import com.misterd.agritechtwo.datagen.custom.ATRecipeProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = AgritechTwo.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.lootTable(new LootTableProvider.SubProviderEntry(ATLootTableProvider::new, LootContextParamSets.BLOCK)).recipe(ATRecipeProvider::new);
    }

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.addProvider(ATBlockTagProvider::new);
        event.addProvider(ATModelProvider::new);
    }

    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        event.addProvider(ATBlockTagProvider::new);
        event.addProvider(ATModelProvider::new);
    }
}