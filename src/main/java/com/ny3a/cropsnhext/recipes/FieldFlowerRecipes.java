package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.ARSENIC;
import static com.ny3a.cropsnhext.crops.CropType.CHROME;
import static com.ny3a.cropsnhext.crops.CropType.GALLIUM;
import static com.ny3a.cropsnhext.recipes.FlowerBatch.NO_CIRCUIT;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.enums.TierEU.RECIPE_MV;
import static gregtech.api.recipe.RecipeMaps.chemicalReactorRecipes;
import static gregtech.api.recipe.RecipeMaps.multiblockChemicalReactorRecipes;
import static gregtech.api.util.GTRecipeConstants.UniversalChemical;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.crops.CropType;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Materials;
import gregtech.api.util.GTRecipeBuilder;

/** Field flowers yield MV dusts or LV products in both chemical reactors. */
final class FieldFlowerRecipes {

    private static final int BATCH_SECONDS = 10;

    private FieldFlowerRecipes() {}

    static void registerDusts() {
        addDust(CHROME);
        addDust(ARSENIC);
        addDust(GALLIUM);
    }

    private static void addDust(CropType crop) {
        FlowerBatch.recipe(crop, RECIPE_MV, BATCH_SECONDS)
            .itemOutputs(
                crop.material()
                    .getDust(8))
            .addTo(UniversalChemical);
    }

    static void registerLowVoltage() {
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
            GTRecipeBuilder recipe = FlowerBatch.recipe(batch.crop, RECIPE_LV, BATCH_SECONDS)
                .itemOutputs(new ItemStack(output, batch.amount, batch.metadata(variant)));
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
