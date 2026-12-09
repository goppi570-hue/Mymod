package com.custommod.mod;

import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.world.item.CreativeModeTabs;

@Mod(CustomModMod.MOD_ID)
public final class CustomModMod {
    public static final String MOD_ID = "custommod";
    public CustomModMod() {
        var modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        
        modBus.register(this);
    }
    @SubscribeEvent
    public void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS || event.getTabKey() == CreativeModeTabs.COMBAT) event.accept(ModItems.GENERATED_ITEM);
        
    }
}
