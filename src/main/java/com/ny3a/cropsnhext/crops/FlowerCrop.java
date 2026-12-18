package com.ny3a.cropsnhext.crops;

import java.awt.Color;

import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.IPlantRenderShape;
import com.gtnewhorizon.cropsnh.api.ISeedShape;
import com.gtnewhorizon.cropsnh.api.PlantRenderShape;
import com.gtnewhorizon.cropsnh.api.SeedShape;
import com.gtnewhorizon.cropsnh.crops.abstracts.NHCropCard;
import com.ny3a.cropsnhext.CropsNHExt;

/** Shares seed appearance, plant textures and the flower drop across extension crops. */
abstract class FlowerCrop extends NHCropCard {

    private final String baseTexturePath;

    FlowerCrop(String id, int primaryColor, int secondaryColor, ItemStack flower) {
        super(id, new Color(primaryColor), new Color(secondaryColor));
        baseTexturePath = CropsNHExt.MODID + ":crops/" + id + "/";
        addDrop(flower, 10_000);
    }

    @Override
    public ISeedShape getSeedShape() {
        return SeedShape.magic;
    }

    @Override
    public boolean isSeedEnchanted() {
        return true;
    }

    @Override
    public IPlantRenderShape getRenderShape() {
        return PlantRenderShape.X;
    }

    @Override
    protected String getBaseTexturePath() {
        return baseTexturePath;
    }
}
