package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.MOLTEN;
import static gregtech.api.enums.VoltageIndex.IV;
import static gregtech.api.enums.VoltageIndex.LuV;
import static gregtech.api.enums.VoltageIndex.UHV;
import static gregtech.api.enums.VoltageIndex.ZPM;

import gregtech.api.enums.Materials;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMaps;
import gregtech.api.util.GTRecipeBuilder;

final class ChemicalReactorRecipes extends FlowerProcessingRecipes {

    ChemicalReactorRecipes() {
        super(8);
    }

    @Override
    RecipeMap<?> recipeMap() {
        return RecipeMaps.multiblockChemicalReactorRecipes;
    }

    @Override
    int seconds(FlowerRecipe recipe) {
        return recipe.boosted() ? 5 : 10;
    }

    @Override
    int tier(FlowerRecipe recipe) {
        if (recipe.process == MOLTEN) {
            return UHV;
        }
        if (recipe.boosted()) {
            return recipe.crop == DRACONIUM ? LuV : ZPM;
        }
        return recipe.crop == DRACONIUM || recipe.crop == BEDROCKIUM ? IV : LuV;
    }

    int acidAmount(FlowerRecipe recipe) {
        return recipe.process == MOLTEN ? 4_000 : 2_000;
    }

    @Override
    void applyRequirements(GTRecipeBuilder builder, FlowerRecipe recipe) {
        builder.fluidInputs(Materials.PhthalicAcid.getFluid(acidAmount(recipe)));
    }
}
