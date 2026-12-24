package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropExtender.registerCard;
import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;

import net.minecraft.block.Block;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.ny3a.cropsnhext.blocks.CropsNHExtBlocks;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

/** Registers the original seven cards in save order and their 64-block crosses. */
final class BulkCropRegistration {

    private BulkCropRegistration() {}

    /** Returns the parent needed by the Kevlar cross. */
    static MineralCrop register() {
        Block catalystBlock = CropsNHExtBlocks.blockInfinityCatalyst;
        Block bedrockiumBlock = GameRegistry.findBlock(Mods.ModIDs.EXTRA_UTILITIES, "block_bedrockium");

        MineralCrop neutronium = registerCard(NEUTRONIUM);
        MineralCrop cosmicNeutronium = registerCard(COSMIC_NEUTRONIUM);
        MineralCrop infinityCatalyst = registerWithExtraBlock(INFINITY_CATALYST, catalystBlock);
        MineralCrop infinity = registerCard(INFINITY);
        MineralCrop draconium = registerCard(DRACONIUM);
        MineralCrop awakenedDraconium = registerCard(AWAKENED_DRACONIUM);
        MineralCrop bedrockium = registerWithExtraBlock(BEDROCKIUM, bedrockiumBlock);

        CropBreeding.withMaterial(neutronium, CropsNHCrops.Diareed, CropsNHCrops.Iridine);
        CropBreeding.withMaterial(draconium, CropsNHCrops.Iridine, CropsNHCrops.Platina);
        CropBreeding.withMaterial(awakenedDraconium, draconium, CropsNHCrops.GodOfThunder);
        CropBreeding.withBlock(infinityCatalyst, cosmicNeutronium, neutronium, catalystBlock, 0);

        Block avaritiaResource = GameRegistry.findBlock(Mods.ModIDs.AVARITIA, "Resource_Block");
        if (avaritiaResource != null) {
            CropBreeding.withBlock(cosmicNeutronium, neutronium, CropsNHCrops.Stargatium, avaritiaResource, 0);
            CropBreeding.withBlock(infinity, cosmicNeutronium, infinityCatalyst, avaritiaResource, 1);
        }
        if (bedrockiumBlock != null) {
            CropBreeding.withBlock(bedrockium, CropsNHCrops.Diareed, CropsNHCrops.StoneLily, bedrockiumBlock, 0);
        }
        return infinityCatalyst;
    }

    private static MineralCrop registerWithExtraBlock(CropType type, Block block) {
        return registerCard(type, CropSubSoils.withExtraBlock(type, block));
    }
}
