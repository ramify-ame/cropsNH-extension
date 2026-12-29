package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.CRYOTHEUM;
import static com.ny3a.cropsnhext.crops.CropType.PYROTHEUM;
import static gregtech.api.enums.TierEU.RECIPE_HV;

import com.ny3a.cropsnhext.crops.CropType;

/** Produces one full dust per four thermal flowers in both chemical reactors. */
final class ThermalFlowerRecipes {

    private ThermalFlowerRecipes() {}

    static void register() {
        addDust(PYROTHEUM);
        addDust(CRYOTHEUM);
    }

    private static void addDust(CropType crop) {
        ChemicalReactors.addToBoth(
            FlowerBatch.recipe(crop, RECIPE_HV, 10)
                .itemOutputs(
                    crop.material()
                        .getDust(1)));
    }
}
