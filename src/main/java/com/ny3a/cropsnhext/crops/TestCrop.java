package com.ny3a.cropsnhext.crops;

import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.CropsNHExt;

/** A farmland crop for observing growth and harvest without crossing or breeding. */
final class TestCrop extends FlowerCrop {

    static final String ID = "testSeed";

    TestCrop(ItemStack flower) {
        super(ID, 0x00CDB0, 0xCEFCE7, flower);
    }

    @Override
    public String getCreator() {
        return CropsNHExt.NAME;
    }

    @Override
    public float getCrossingThreshold() {
        return -1.0F;
    }

    @Override
    public float getBreedingThreshold() {
        return -1.0F;
    }
}
