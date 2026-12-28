package com.wolfbeag;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import javax.print.DocFlavor;
import java.util.function.Function;

import static net.minecraft.core.Registry.register;


public class ModItems {
    public static void initialize(){
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.)
    }
    public static final Item IRON_HORSESHOE = register(
            ModItemIds.IRON_HORSESHOE,
            Item::new,
            new Item.Properties()
    );

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
}
