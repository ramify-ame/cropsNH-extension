package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropExtender.registerCard;
import static com.ny3a.cropsnhext.crops.CropType.CRYOTHEUM;
import static com.ny3a.cropsnhext.crops.CropType.PYROTHEUM;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.api.ICropCard;

/** The breeder consumes one full dust in addition to the thermal crop's sub-soil. */
final class ThermalCropRegistration {

    private ThermalCropRegistration() {}

    static void register() {
        registerCross(PYROTHEUM, CropsNHCrops.Blazereed, CropsNHCrops.Thiosulfine);
        registerCross(CRYOTHEUM, CropsNHCrops.Lazulia, CropsNHCrops.AzureBluet);
    }

    private static void registerCross(CropType type, ICropCard first, ICropCard second) {
        CropBreeding.withSubSoilAndSample(
            registerCard(type),
            first,
            second,
            type.material()
                .getDust(1));
    }
}
