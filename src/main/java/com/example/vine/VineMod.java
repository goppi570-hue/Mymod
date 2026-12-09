package com.example.vine;

import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod(modid = "vinemod", name = "Vine Mod", version = "1.0")
public class VineMod {
    public static Item vineSword;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        vineSword = new VineSword(ToolMaterial.IRON);
        GameRegistry.registerItem(vineSword, "vine_sword");
    }
}