package com.wolfbeag;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

import static net.minecraft.core.Registry.register;

public class ModItems {
    public static final ResourceKey<Item> SUSPICIOUS_SUBSTANCE = create("suspicious_substance");

    public static final Item SUSPICIOUS_SUBSTANCE = register(
            ModItemIds.SUSPICIOUS_SUBSTANCE,
            Item::new,
            new Item.Properties()
    );

    public static Item registerItem(ResourceKey<Item> itemKey, Function<Item.Properties, Item.Properties itemFactory) {
        // Create the item instance
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item
        register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
}
