package com.ny3a.cropsnhext.recipes;

import java.util.List;

import net.minecraft.item.Item;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

public final class CropsNHExtRecipes {

    public static final String GTNL_MOD_ID = "sciencenotleisure";

    private CropsNHExtRecipes() {}

    /** Registers machine recipes after the required mods and any installed integrations. */
    public static void register() {
        Item dragonHeart = GameRegistry.findItem(Mods.ModIDs.DRACONIC_EVOLUTION, "dragonHeart");
        List<FlowerRecipe> flowerRecipes = FlowerProcessingRecipes.recipes(dragonHeart != null);

        new ChemicalReactorRecipes().register(flowerRecipes, dragonHeart);
        FieldFlowerRecipes.registerDusts();
        IndustrialFlowerRecipes.register();
        FieldFlowerRecipes.registerLowVoltage();
        TwoFlowerRecipes.register();
        ApiaryFlowerRecipes.register();
        ThermalFlowerRecipes.register();
        HarvestDustRecipes.register();
        CompressorRecipes.register();
        PlasmaForgeRecipes.register();
        if (Loader.isModLoaded(GTNL_MOD_ID)) {
            new ShallowChemicalCouplingRecipes().register(flowerRecipes, dragonHeart);
        }
    }
}
