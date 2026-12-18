package com.ny3a.cropsnhext.init;

import java.util.EnumMap;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.CropsNHExt;
import com.ny3a.cropsnhext.crops.CropType;

import cpw.mods.fml.common.registry.GameRegistry;

public final class CropsNHExtItems {

    public static final String TEST_FLOWER_ID = "flowerTest";
    private static final EnumMap<CropType, Item> FLOWERS = new EnumMap<>(CropType.class);
    private static Item testFlower;

    private CropsNHExtItems() {}

    /** Preserves the mineral flower registration order and appends the test flower. */
    public static void init() {
        for (CropType crop : CropType.values()) {
            FLOWERS.put(crop, registerFlower(crop.flowerName()));
        }
        testFlower = registerFlower(TEST_FLOWER_ID);
    }

    private static Item registerFlower(String name) {
        Item flower = new Item().setUnlocalizedName(CropsNHExt.MODID + "." + name)
            .setTextureName(CropsNHExt.MODID + ":" + name)
            .setCreativeTab(CreativeTabs.tabMaterials);
        GameRegistry.registerItem(flower, name);
        return flower;
    }

    public static ItemStack flowers(CropType crop, int count) {
        return new ItemStack(FLOWERS.get(crop), count);
    }

    public static ItemStack testFlower() {
        return new ItemStack(testFlower);
    }
}
