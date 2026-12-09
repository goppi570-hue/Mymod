package com.example.vine;

import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;

public class VineSword extends ItemSword {
    public VineSword(ToolMaterial material) {
        super(material);
        this.setUnlocalizedName("vine_sword");
        this.setTextureName("vine_sword");
    }
}