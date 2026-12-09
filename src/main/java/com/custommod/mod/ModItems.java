package com.custommod.mod;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CustomModMod.MOD_ID);
    public static final RegistryObject<Item> GENERATED_ITEM = ITEMS.register("generated_item", () -> new GeneratedItem(new Item.Properties().stacksTo(1)));
    private ModItems() { }
}
