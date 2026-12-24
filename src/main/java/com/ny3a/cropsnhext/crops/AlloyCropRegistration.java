package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropExtender.registerCard;
import static com.ny3a.cropsnhext.crops.CropType.ENERGETIC_ALLOY;
import static com.ny3a.cropsnhext.crops.CropType.REDSTONE_ALLOY;
import static com.ny3a.cropsnhext.crops.CropType.RED_ALLOY;
import static com.ny3a.cropsnhext.crops.CropType.VIBRANT_ALLOY;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;

/** Registers each alloy flower as the parent of the next cross. */
final class AlloyCropRegistration {

    private AlloyCropRegistration() {}

    static void register() {
        MineralCrop redAlloy = registerCard(RED_ALLOY);
        CropBreeding.withSubSoil(redAlloy, CropsNHCrops.Malaxia, CropsNHCrops.RedStraw);
        if (REDSTONE_ALLOY.isEnabled()) {
            registerEnderAlloys(redAlloy);
        }
    }

    private static void registerEnderAlloys(MineralCrop redAlloy) {
        MineralCrop redstoneAlloy = registerCard(REDSTONE_ALLOY);
        MineralCrop energeticAlloy = registerCard(ENERGETIC_ALLOY);
        MineralCrop vibrantAlloy = registerCard(VIBRANT_ALLOY);

        CropBreeding.withSubSoil(redstoneAlloy, CropsNHCrops.RedStraw, redAlloy);
        CropBreeding.withSubSoil(energeticAlloy, redstoneAlloy, CropsNHCrops.Blazereed);
        CropBreeding.withSubSoil(vibrantAlloy, energeticAlloy, CropsNHCrops.Enderbloom);
    }
}
