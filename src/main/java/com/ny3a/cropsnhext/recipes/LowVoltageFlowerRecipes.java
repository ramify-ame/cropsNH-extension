package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.init.CropsNHExtItems.flowers;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.FLOWERS_PER_BATCH;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.NO_CIRCUIT;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.recipe.RecipeMaps.chemicalReactorRecipes;
import static gregtech.api.recipe.RecipeMaps.multiblockChemicalReactorRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.util.GTRecipeBuilder;

/** Registers LV flower processing in both chemical reactors. */
final class LowVoltageFlowerRecipes {

    private LowVoltageFlowerRecipes() {}

    static void register() {
        for (FieldFlowerBatch batch : FieldFlowerBatch.values()) {
            if (batch.crop.isEnabled()) {
                registerBatch(batch);
            }
        }
    }

    /** Explicit maps keep circuits 10 through 16 available in the large reactor. */
    private static void registerBatch(FieldFlowerBatch batch) {
        Item output = GameRegistry.findItem(batch.modId, batch.itemName);
        for (int variant = 0; variant < batch.variants; variant++) {
            GTRecipeBuilder recipe = GTValues.RA.stdBuilder()
                .itemInputs(flowers(batch.crop, FLOWERS_PER_BATCH))
                .itemOutputs(new ItemStack(output, batch.amount, batch.metadata(variant)))
                .duration(10 * SECONDS)
                .eut(RECIPE_LV);
            int circuit = batch.circuit(variant);
            if (circuit != NO_CIRCUIT) {
                recipe.circuit(circuit);
            }
            if (batch.waterLitres > 0) {
                recipe.fluidInputs(Materials.Water.getFluid(batch.waterLitres));
            }
            recipe.copy()
                .addTo(chemicalReactorRecipes);
            recipe.addTo(multiblockChemicalReactorRecipes);
        }
    }
}
