package com.ny3a.cropsnhext.recipes;

import java.util.function.IntFunction;

import net.minecraft.item.ItemStack;

import bartworks.system.material.WerkstoffLoader;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;

/** Resolves full-size GregTech and BartWorks dusts during recipe registration. */
enum HarvestDust {

    ALUMINIUM(amount -> Materials.Aluminium.getDust(amount)),
    BANDED_IRON(amount -> Materials.BandedIron.getDust(amount)),
    BASALTIC_MINERAL_SAND(amount -> Materials.BasalticMineralSand.getDust(amount)),
    BAUXITE(amount -> Materials.Bauxite.getDust(amount)),
    BERYLLIUM(amount -> Materials.Beryllium.getDust(amount)),
    BROWN_LIMONITE(amount -> Materials.BrownLimonite.getDust(amount)),
    CASSITERITE(amount -> Materials.Cassiterite.getDust(amount)),
    CASSITERITE_SAND(amount -> Materials.CassiteriteSand.getDust(amount)),
    CHALCOPYRITE(amount -> Materials.Chalcopyrite.getDust(amount)),
    COAL(amount -> Materials.Coal.getDust(amount)),
    COBALTITE(amount -> Materials.Cobaltite.getDust(amount)),
    COPPER(amount -> Materials.Copper.getDust(amount)),
    DIAMOND(amount -> Materials.Diamond.getDust(amount)),
    EMERALD(amount -> Materials.Emerald.getDust(amount)),
    GALENA(amount -> Materials.Galena.getDust(amount)),
    GARNIERITE(amount -> Materials.Garnierite.getDust(amount)),
    GOLD(amount -> Materials.Gold.getDust(amount)),
    GRANITIC_MINERAL_SAND(amount -> Materials.GraniticMineralSand.getDust(amount)),
    GRAPHITE(amount -> Materials.Graphite.getDust(amount)),
    GROSSULAR(amount -> Materials.Grossular.getDust(amount)),
    IRON(amount -> Materials.Iron.getDust(amount)),
    LEAD(amount -> Materials.Lead.getDust(amount)),
    LIGNITE(amount -> Materials.Lignite.getDust(amount)),
    MAGNETITE(amount -> Materials.Magnetite.getDust(amount)),
    MALACHITE(amount -> Materials.Malachite.getDust(amount)),
    MANGANESE(amount -> Materials.Manganese.getDust(amount)),
    METEORIC_IRON(amount -> Materials.MeteoricIron.getDust(amount)),
    MICA(amount -> Materials.Mica.getDust(amount)),
    NICKEL(amount -> Materials.Nickel.getDust(amount)),
    PENTLANDITE(amount -> Materials.Pentlandite.getDust(amount)),
    PITCHBLENDE(amount -> Materials.Pitchblende.getDust(amount)),
    POWELLITE(amount -> Materials.Powellite.getDust(amount)),
    PYRITE(amount -> Materials.Pyrite.getDust(amount)),
    PYROLUSITE(amount -> Materials.Pyrolusite.getDust(amount)),
    SILVER(amount -> Materials.Silver.getDust(amount)),
    SPESSARTINE(amount -> Materials.Spessartine.getDust(amount)),
    SPHALERITE(amount -> Materials.Sphalerite.getDust(amount)),
    STIBNITE(amount -> Materials.Stibnite.getDust(amount)),
    SULFUR(amount -> Materials.Sulfur.getDust(amount)),
    TANTALITE(amount -> Materials.Tantalite.getDust(amount)),
    TETRAHEDRITE(amount -> Materials.Tetrahedrite.getDust(amount)),
    THORIANITE(amount -> WerkstoffLoader.Thorianit.get(OrePrefixes.dust, amount)),
    THORIUM(amount -> Materials.Thorium.getDust(amount)),
    TIN(amount -> Materials.Tin.getDust(amount)),
    URANINITE(amount -> Materials.Uraninite.getDust(amount)),
    URANIUM_235(amount -> Materials.Uranium235.getDust(amount)),
    URANIUM_238(amount -> Materials.Uranium.getDust(amount)),
    VANADIUM_MAGNETITE(amount -> Materials.VanadiumMagnetite.getDust(amount)),
    WULFENITE(amount -> Materials.Wulfenite.getDust(amount)),
    YELLOW_LIMONITE(amount -> Materials.YellowLimonite.getDust(amount)),
    ZINC(amount -> Materials.Zinc.getDust(amount));

    private final IntFunction<ItemStack> factory;

    HarvestDust(IntFunction<ItemStack> factory) {
        this.factory = factory;
    }

    ItemStack stack(int amount) {
        return factory.apply(amount);
    }
}
