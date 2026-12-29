package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropExtender.registerCard;
import static com.ny3a.cropsnhext.crops.CropType.DARK_STEEL;
import static com.ny3a.cropsnhext.crops.CropType.ENDERIUM;
import static com.ny3a.cropsnhext.crops.CropType.MAGNESIUM;
import static com.ny3a.cropsnhext.crops.CropType.REDSTONE_ALLOY;
import static com.ny3a.cropsnhext.crops.CropType.VIBRANT_ALLOY;

import java.util.EnumMap;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;

/** Magnesium has its own parents and stays available without the Ender IO alloys. */
final class MetalCropRegistration {

    private MetalCropRegistration() {}

    static void register(EnumMap<CropType, MineralCrop> alloyParents) {
        CropBreeding.withSubSoil(registerCard(MAGNESIUM), CropsNHCrops.Bauxia, CropsNHCrops.Olivia);
        if (DARK_STEEL.isEnabled()) {
            CropBreeding
                .withSubSoil(registerCard(DARK_STEEL), alloyParents.get(REDSTONE_ALLOY), CropsNHCrops.Ferrofern);
        }
        if (ENDERIUM.isEnabled()) {
            CropBreeding.withSubSoil(registerCard(ENDERIUM), alloyParents.get(VIBRANT_ALLOY), CropsNHCrops.Enderbloom);
        }
    }
}
