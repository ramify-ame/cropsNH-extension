package com.ny3a.cropsnhext.integration;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import org.apache.logging.log4j.LogManager;

import com.ny3a.cropsnhext.CropsNHExt;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

/** Resolves Forestry products once, before any apiary flowers are registered. */
public enum ForestryProduct {

    HONEY_DROP("honeyDrop"),
    BEESWAX("beeswax"),
    POLLEN("pollen"),
    PROPOLIS("propolis"),
    ROYAL_JELLY("royalJelly");

    public static final int NORMAL_META = 0;
    private static boolean available;

    public final String itemName;
    private Item item;

    ForestryProduct(String itemName) {
        this.itemName = itemName;
    }

    /** Honey drops are registered by Apiculture, whereas beeswax also exists with Forestry core alone. */
    public static void init() {
        if (!Mods.Forestry.isModLoaded()) {
            return;
        }
        for (ForestryProduct product : values()) {
            product.item = GameRegistry.findItem(Mods.ModIDs.FORESTRY, product.itemName);
            if (product.item == null) {
                LogManager.getLogger(CropsNHExt.MODID)
                    .warn(
                        "Forestry:{} is unavailable. Skipping the apiary flowers and their recipes.",
                        product.itemName);
                return;
            }
        }
        available = true;
    }

    public static boolean isAvailable() {
        return available;
    }

    public ItemStack stack(int amount) {
        return new ItemStack(item, amount, NORMAL_META);
    }
}
