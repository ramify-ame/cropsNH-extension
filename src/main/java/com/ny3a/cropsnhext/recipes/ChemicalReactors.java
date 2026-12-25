package com.ny3a.cropsnhext.recipes;

import static gregtech.api.recipe.RecipeMaps.chemicalReactorRecipes;
import static gregtech.api.recipe.RecipeMaps.multiblockChemicalReactorRecipes;

import gregtech.api.util.GTRecipeBuilder;

/** Registers both reactor maps explicitly so circuits 10 and above also work in the large reactor. */
final class ChemicalReactors {

    private ChemicalReactors() {}

    static void addToBoth(GTRecipeBuilder recipe) {
        recipe.copy()
            .addTo(chemicalReactorRecipes);
        recipe.addTo(multiblockChemicalReactorRecipes);
    }
}
