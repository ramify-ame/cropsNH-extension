package com.ny3a.cropsnhext.recipes;

import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.crops.CropType;
import com.ny3a.cropsnhext.init.CropsNHExtItems;

import gregtech.api.enums.GTValues;
import gregtech.api.util.GTRecipeBuilder;

/** Common inputs for chemical processing of four flowers. */
final class FlowerBatch {

    static final int FLOWERS_PER_BATCH = 4;
    static final int NO_CIRCUIT = 0;
    static final int NOT_CONSUMED = 0;

    private FlowerBatch() {}

    static ItemStack flowers(CropType crop) {
        return CropsNHExtItems.flowers(crop, FLOWERS_PER_BATCH);
    }

    static GTRecipeBuilder recipe(CropType crop, long voltage, int seconds) {
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop))
            .duration(seconds * SECONDS)
            .eut(voltage);
    }
}
