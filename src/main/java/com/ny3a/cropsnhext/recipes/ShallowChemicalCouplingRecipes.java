package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.DRAGON_HEART_BOOST;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.MOLTEN;
import static gregtech.api.enums.VoltageIndex.LuV;
import static gregtech.api.enums.VoltageIndex.UHV;
import static gregtech.api.enums.VoltageIndex.ZPM;
import static gregtech.api.util.GTRecipeConstants.COIL_HEAT;

import com.ny3a.cropsnhext.crops.CropType;

import gregtech.api.recipe.RecipeMap;
import gregtech.api.util.GTRecipeBuilder;

final class ShallowChemicalCouplingRecipes extends FlowerProcessingRecipes {

    private static final int NAQUADAH_ALLOY_HEAT = 8_000;
    private static final int AWAKENED_DRACONIUM_HEAT = 10_800;

    ShallowChemicalCouplingRecipes() {
        super(12);
    }

    @Override
    RecipeMap<?> recipeMap() {
        return RecipeMap.ALL_RECIPE_MAPS.get("gtnl.recipe.shallow_chemical_coupling");
    }

    @Override
    int seconds(FlowerRecipe recipe) {
        CropType crop = recipe.crop;
        return crop == DRACONIUM || crop == AWAKENED_DRACONIUM || crop == BEDROCKIUM ? 5 : 10;
    }

    @Override
    int tier(FlowerRecipe recipe) {
        if (recipe.process == MOLTEN) {
            return recipe.crop == COSMIC_NEUTRONIUM ? UHV : ZPM;
        }
        return recipe.process == DRAGON_HEART_BOOST ? ZPM : LuV;
    }

    int heat(FlowerRecipe recipe) {
        return recipe.process == MOLTEN && recipe.crop == COSMIC_NEUTRONIUM ? AWAKENED_DRACONIUM_HEAT
            : NAQUADAH_ALLOY_HEAT;
    }

    @Override
    void applyRequirements(GTRecipeBuilder builder, FlowerRecipe recipe) {
        builder.metadata(COIL_HEAT, heat(recipe));
    }
}
