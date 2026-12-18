package com.ny3a.cropsnhext.crops;

import net.minecraft.item.ItemStack;
import net.minecraftforge.common.BiomeDictionary;

import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.gtnewhorizon.cropsnh.farming.requirements.growth.MachineOnlyGrowthRequirement;

/** Shared mineral crop behavior with the growth duration fixed at registration. */
final class MineralCrop extends FlowerCrop {

    private static final MachineOnlyGrowthRequirement MACHINE_ONLY = new MachineOnlyGrowthRequirement();

    final CropType type;
    private final ISoilList soil;
    private final int growthDuration;

    MineralCrop(CropType type, int growthDuration, ItemStack flower, SubSoilRequirement subSoil) {
        super(type.id, type.primaryColor, type.secondaryColor, flower);
        this.type = type;
        this.soil = type.soil();
        this.growthDuration = growthDuration;

        addLikedBiomes(BiomeDictionary.Type.END, BiomeDictionary.Type.DRY);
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
}
