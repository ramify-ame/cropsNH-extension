package com.ny3a.cropsnhext.init;

import java.util.EnumMap;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.CropsNHExt;
import com.ny3a.cropsnhext.crops.CropType;

import cpw.mods.fml.common.registry.GameRegistry;

public final class CropsNHExtItems {

    private static final EnumMap<CropType, Item> FLOWERS = new EnumMap<>(CropType.class);

    private CropsNHExtItems() {}

    /** Registers flowers in declaration order, with Infinity before Infinity Catalyst. */
    public static void init() {
        for (CropType crop : CropType.values()) {
            String name = crop.flowerName();
            Item flower = new Item().setUnlocalizedName(CropsNHExt.MODID + "." + name)
                .setTextureName(CropsNHExt.MODID + ":" + name)
                .setCreativeTab(CreativeTabs.tabMaterials);
            GameRegistry.registerItem(flower, name);
            FLOWERS.put(crop, flower);
        }
    }

    public static ItemStack flowers(CropType crop, int count) {
        return new ItemStack(FLOWERS.get(crop), count);
    }
}
