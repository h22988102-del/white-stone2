
package com.origincraft.whitestone;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class WhiteStone implements ModInitializer {

    public static final String MOD_ID = "whitestone";

    public static final Identifier WHITE_STONE_ID =
            Identifier.of(MOD_ID, "white_stone");

    public static final Item WHITE_STONE = Registry.register(
            Registries.ITEM,
            WHITE_STONE_ID,
            new Item(new Item.Settings().registryKey(
                    RegistryKey.of(RegistryKeys.ITEM, WHITE_STONE_ID)
            ))
    );

    @Override
    public void onInitialize() {

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(entries -> entries.add(WHITE_STONE));

    }
}
