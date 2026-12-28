package com.wolfbeag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    public static final ResourceKey<Item> IRON_HORSESHOE = create("iron_horseshoe");
    public static final ResourceKey<Item> CAVE_SCRAP = create("cave_scrap");
    public static final ResourceKey<Item> PUCA_AMULET = create("puca_amulet");

    public static ResourceKey<Item> create(String name){
        return ResourceKey.create(Registries.ITEM, Pucamodfest.id(name));
    }

}
