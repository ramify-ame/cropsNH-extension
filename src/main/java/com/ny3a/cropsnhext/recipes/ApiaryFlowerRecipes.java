package com.ny3a.cropsnhext.recipes;

import static gregtech.api.enums.TierEU.RECIPE_LV;

import com.ny3a.cropsnhext.integration.ForestryProduct;

import gregtech.api.enums.Materials;
import gregtech.api.util.GTRecipeBuilder;

/** Extracts Forestry products from four flowers in either chemical reactor. */
final class ApiaryFlowerRecipes {

    private ApiaryFlowerRecipes() {}

    static void register() {
        if (!ForestryProduct.isAvailable()) {
            return;
        }
        for (ApiaryFlowerBatch batch : ApiaryFlowerBatch.values()) {
            GTRecipeBuilder recipe = FlowerBatch.recipe(batch.crop, RECIPE_LV, 10)
                .itemOutputs(batch.crop.apiaryProduct.stack(batch.amount));
            if (batch.waterLitres > 0) {
                recipe.fluidInputs(Materials.Water.getFluid(batch.waterLitres));
            }
            ChemicalReactors.addToBoth(recipe);
        }
    }
}
