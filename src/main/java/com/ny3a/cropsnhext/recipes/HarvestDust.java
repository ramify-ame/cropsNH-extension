package com.ny3a.cropsnhext.recipes;

import java.util.function.Supplier;

import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;

import gregtech.api.enums.Materials;

/** Maps CropsNH harvests to dusts, resolving GregTech materials during recipe registration. */
enum HarvestDust {

    COPPER(CropsNHItemList.copponFiber, () -> Materials.Copper),
    ZINC(CropsNHItemList.galvaniaLeaf, () -> Materials.Zinc),
    MICA(CropsNHItemList.micadiaFlower, () -> Materials.Mica),
    NICKEL(CropsNHItemList.nickelbackLeaf, () -> Materials.Nickel),
    MANGANESE(CropsNHItemList.pyrolusiumLeaf, () -> Materials.Manganese),
    PITCHBLENDE(CropsNHItemList.reactoriaLeaf, () -> Materials.Pitchblende),
    TIN(CropsNHItemList.tineTwig, () -> Materials.Tin),
    LEAD(CropsNHItemList.plumbiliaLeaf, () -> Materials.Lead),
    IRON(CropsNHItemList.ferrofernLeaf, () -> Materials.Iron),
    SILVER(CropsNHItemList.argentiaLeaf, () -> Materials.Silver),
    GOLD(CropsNHItemList.auroniaLeaf, () -> Materials.Gold);

    final CropsNHItemList harvest;
    private final Supplier<Materials> material;

    HarvestDust(CropsNHItemList harvest, Supplier<Materials> material) {
        this.harvest = harvest;
        this.material = material;
    }

    ItemStack dust(int amount) {
        return material.get()
            .getDust(amount);
    }
}
