package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.recipes.HarvestDustBatch.FIRST_CIRCUIT;
import static gregtech.api.enums.TierEU.RECIPE_LV;

import gregtech.api.enums.GTValues;
import gregtech.api.util.GTRecipeBuilder;

/** Converts single CropsNH harvests directly into dust in both chemical reactors. */
final class HarvestDustRecipes {

    static final int HARVEST_COUNT = 1;
    static final int DUST_COUNT = 3;
    static final int DURATION_TICKS = 24;

    private HarvestDustRecipes() {}

    static void register() {
        for (HarvestDustBatch batch : HarvestDustBatch.values()) {
            for (int circuit = FIRST_CIRCUIT; circuit <= batch.lastCircuit(); circuit++) {
                GTRecipeBuilder recipe = GTValues.RA.stdBuilder()
                    .itemInputs(batch.harvest.get(HARVEST_COUNT))
                    .circuit(circuit)
                    .itemOutputs(
                        batch.output(circuit)
                            .stack(DUST_COUNT))
                    .duration(DURATION_TICKS)
                    .eut(RECIPE_LV);
                ChemicalReactors.addToBoth(recipe);
            }
        }
    }
}
