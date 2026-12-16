package com.ny3a.cropsnhext.crops;

import java.awt.Color;

import net.minecraft.item.ItemStack;
import net.minecraftforge.common.BiomeDictionary;

import com.gtnewhorizon.cropsnh.api.IPlantRenderShape;
import com.gtnewhorizon.cropsnh.api.ISeedShape;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.api.PlantRenderShape;
import com.gtnewhorizon.cropsnh.api.SeedShape;
import com.gtnewhorizon.cropsnh.crops.abstracts.NHCropCard;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.gtnewhorizon.cropsnh.farming.requirements.growth.MachineOnlyGrowthRequirement;
import com.ny3a.cropsnhext.CropsNHExt;

/** Shared mineral crop behavior with the growth duration fixed at registration. */
final class MineralCrop extends NHCropCard {

    private static final MachineOnlyGrowthRequirement MACHINE_ONLY = new MachineOnlyGrowthRequirement();

    final CropType type;
    private final ISoilList soil;
    private final int growthDuration;
    private final String baseTexturePath;

    MineralCrop(CropType type, int growthDuration, ItemStack flower, SubSoilRequirement subSoil) {
        super(type.id, new Color(type.primaryColor), new Color(type.secondaryColor));
        this.type = type;
        this.soil = type.soil();
        this.growthDuration = growthDuration;
        this.baseTexturePath = CropsNHExt.MODID + ":crops/" + internalId + "/";

        addLikedBiomes(BiomeDictionary.Type.END, BiomeDictionary.Type.DRY);
        addDrop(flower, 10_000);
        addSubSoilRequirement(subSoil);
        addGrowthRequirement(MACHINE_ONLY);
        addDuplicationCatalyst("dust" + type.material().mName, 1);
    }

    @Override
    public int getTier() {
        return 15;
    }

    @Override
    public int getMachineBreedingRecipeTier() {
        return type.breedingTier;
    }

    @Override
    public int getMinSeedBedTier() {
        return type.seedBedTier;
    }

    @Override
    public ISoilList getSoilTypes() {
        return soil;
    }

    @Override
    public int getGrowthDuration() {
        return growthDuration;
    }

    @Override
    public String getCreator() {
        return "ny3a";
    }

    @Override
    public ISeedShape getSeedShape() {
        return SeedShape.magic;
    }

    @Override
    public IPlantRenderShape getRenderShape() {
        return PlantRenderShape.X;
    }

    @Override
    public boolean isSeedEnchanted() {
        return true;
    }

    @Override
    protected String getBaseTexturePath() {
        return baseTexturePath;
    }
}
