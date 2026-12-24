package com.ny3a.cropsnhext.crops;

import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.gtnewhorizon.cropsnh.farming.requirements.growth.MachineOnlyGrowthRequirement;
import com.ny3a.cropsnhext.crops.CropType.Cultivation;

/** Applies the registered soil, growth and duplication rules for each resource flower. */
final class MineralCrop extends FlowerCrop {

    private static final MachineOnlyGrowthRequirement MACHINE_ONLY = new MachineOnlyGrowthRequirement();
    private static final float ABOVE_FULL_GROWTH = 2.0F;

    final CropType type;
    private final ISoilList soil;
    private final int growthDuration;

    MineralCrop(CropType type, int growthDuration, ItemStack flower, SubSoilRequirement subSoil) {
        super(type.id, type.primaryColor, type.secondaryColor, flower);
        this.type = type;
        this.soil = type.soil();
        this.growthDuration = growthDuration;

        addLikedBiomes(type.likedBiomes);
        addSubSoilRequirement(subSoil);
        if (type.cultivation != Cultivation.FIELD) {
            addGrowthRequirement(MACHINE_ONLY);
        }
        if (type.hasMaterial()) {
            addDuplicationCatalyst("dust" + type.material().mName, 1);
        }
    }

    /** Crop sticks cap growth at 1, while the seed generator rejects negative thresholds. */
    @Override
    public float getCrossingThreshold() {
        return type.cultivation == Cultivation.INDUSTRIAL ? ABOVE_FULL_GROWTH : super.getCrossingThreshold();
    }

    @Override
    public float getBreedingThreshold() {
        return type.cultivation == Cultivation.INDUSTRIAL ? -1.0F : super.getBreedingThreshold();
    }

    @Override
    public int getTier() {
        return type.tier;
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
}
