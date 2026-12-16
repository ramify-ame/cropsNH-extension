package com.ny3a.cropsnhext.recipes;

import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.blocks.CropsNHExtBlocks;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.TierEU;
import gregtech.api.recipe.RecipeMaps;

final class CompressorRecipes {

    private CompressorRecipes() {}

    static void register() {
        GTValues.RA.stdBuilder()
            .itemInputs(Materials.InfinityCatalyst.getIngots(9))
            .itemOutputs(new ItemStack(CropsNHExtBlocks.blockInfinityCatalyst))
            .duration(196)
            .eut(TierEU.RECIPE_UV)
            .addTo(RecipeMaps.compressorRecipes);
    }
}
