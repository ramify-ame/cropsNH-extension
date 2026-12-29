package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropExtender.registerCard;
import static com.ny3a.cropsnhext.crops.CropType.BEESWAX;
import static com.ny3a.cropsnhext.crops.CropType.HONEY;
import static com.ny3a.cropsnhext.crops.CropType.POLLEN;
import static com.ny3a.cropsnhext.crops.CropType.PROPOLIS;
import static com.ny3a.cropsnhext.crops.CropType.ROYAL_JELLY;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;

/** Registers the four field flowers and their machine-bred Royal Jelly descendant. */
final class ApiaryCropRegistration {

    private ApiaryCropRegistration() {}

    static void register() {
        if (!HONEY.isEnabled()) {
            return;
        }

        MineralCrop honey = registerCard(HONEY);
        MineralCrop beeswax = registerCard(BEESWAX);
        MineralCrop pollen = registerCard(POLLEN);
        MineralCrop propolis = registerCard(PROPOLIS);
        MineralCrop royalJelly = registerCard(ROYAL_JELLY);

        CropBreeding.withSubSoil(honey, CropsNHCrops.SugarCane, CropsNHCrops.Dandelion);
        CropBreeding.withSubSoil(beeswax, honey, CropsNHCrops.OxeyeDaisy);
        CropBreeding.withSubSoil(pollen, beeswax, CropsNHCrops.Dandelion);
        CropBreeding.withSubSoil(propolis, beeswax, CropsNHCrops.StickyCane);
        CropBreeding.withSubSoilReplacement(royalJelly, honey, pollen, ROYAL_JELLY.apiaryProduct.stack(1));
    }
}
