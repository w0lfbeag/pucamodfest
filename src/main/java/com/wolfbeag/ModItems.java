package com.wolfbeag;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import javax.print.DocFlavor;
import java.util.function.Function;

import static net.minecraft.core.Registry.register;


public class ModItems {
    public static final Item IRON_HORSESHOE = register(
            ModItemIds.IRON_HORSESHOE,
            Item::new,
            new Item.Properties()
    );

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item.Properties itemFactory) {
        // Create the item instance
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
}
