package com.ny3a.cropsnhext.crops;

import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.CropsNHExt;

/** A farmland crop for observing growth and harvest without crossing or breeding. */
final class TestCrop extends FlowerCrop {

    static final String ID = "testSeed";
    private boolean hidden = true;

    TestCrop(ItemStack flower) {
        super(ID, 0x00CDB0, 0xCEFCE7, flower);
    }

    void showInCreativeTab() {
        hidden = false;
    }

    @Override
    public boolean hideFromNEI() {
        return hidden;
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
