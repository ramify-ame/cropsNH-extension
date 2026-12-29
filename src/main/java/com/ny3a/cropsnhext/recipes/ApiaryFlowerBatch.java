package com.ny3a.cropsnhext.recipes;

import com.ny3a.cropsnhext.crops.CropType;

/** Fixed yields and water inputs for the five single-product LV batches. */
enum ApiaryFlowerBatch {

    HONEY_DROPS(CropType.HONEY, 2, 0),
    BEESWAX(CropType.BEESWAX, 4, 0),
    POLLEN(CropType.POLLEN, 2, 0),
    PROPOLIS(CropType.PROPOLIS, 2, 0),
    ROYAL_JELLY(CropType.ROYAL_JELLY, 1, 250);

    final CropType crop;
    final int amount;
    final int waterLitres;

    ApiaryFlowerBatch(CropType crop, int amount, int waterLitres) {
        this.crop = crop;
        this.amount = amount;
        this.waterLitres = waterLitres;
    }
}
