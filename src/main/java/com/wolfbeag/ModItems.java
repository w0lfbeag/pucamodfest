package com.wolfbeag;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import javax.print.DocFlavor;
import java.util.function.Function;

import static net.minecraft.core.Registry.register;


public class ModItems {

    public static final Item CAVE_SCRAP = register(
            ModItemIds.CAVE_SCRAP,
            Item::new,
            new Item.Properties()
    );

    public static final Item IRON_HORSESHOE = register(
            ModItemIds.IRON_HORSESHOE,
            Item::new,
            new Item.Properties()
    );

    public static final Item PUCA_AMULET = register(
            ModItemIds.PUCA_AMULET,
            Puca_amulet::new,
            new Item.Properties()
                    .durability(3)
                    .stacksTo(1)
    );

    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Pucamodfest.id("creative_tab")
    );

    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.IRON_HORSESHOE))
            .title(Component.translatable("creativeTab.puca"))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.CAVE_SCRAP);
                output.accept(ModItems.IRON_HORSESHOE);
                output.accept(ModItems.PUCA_AMULET);
            })
            .build();

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize(){
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);

    }
}
