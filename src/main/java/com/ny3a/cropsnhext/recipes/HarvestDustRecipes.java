package com.ny3a.cropsnhext.recipes;

import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.util.GTRecipeConstants.UniversalChemical;

import gregtech.api.enums.GTValues;

/** Converts single CropsNH harvests directly into dust in both chemical reactors. */
final class HarvestDustRecipes {

    static final int HARVEST_COUNT = 1;
    static final int DUST_COUNT = 3;
    static final int CIRCUIT = 5;
    static final int DURATION_TICKS = 24;

    private HarvestDustRecipes() {}

    static void register() {
        for (HarvestDust recipe : HarvestDust.values()) {
            GTValues.RA.stdBuilder()
                .itemInputs(recipe.harvest.get(HARVEST_COUNT))
                .circuit(CIRCUIT)
                .itemOutputs(recipe.dust(DUST_COUNT))
                .duration(DURATION_TICKS)
                .eut(RECIPE_LV)
                .addTo(UniversalChemical);
        }
    }
}
