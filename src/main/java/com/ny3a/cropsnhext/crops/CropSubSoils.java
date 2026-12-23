package com.ny3a.cropsnhext.crops;

import net.minecraft.block.Block;

import com.gtnewhorizon.cropsnh.api.BlockWithMeta;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.ny3a.cropsnhext.CropsNHExt;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.GregTechAPI;
import gregtech.api.enums.Mods;

/** Defines the blocks accepted below crop sticks and in industrial farms. */
final class CropSubSoils {

    private CropSubSoils() {}

    static SubSoilRequirement forCrop(CropType type, Block extraBlock) {
        SubSoilRequirement soil = SubSoilRequirement.get(CropsNHExt.MODID + ":" + type.id + "Under");
        switch (type) {
            case CHROME:
            case ARSENIC:
            case GALLIUM:
                return soil.addOreDict("block" + type.material().mName);
            case TERRASTEEL:
                return soil.addBlock(new BlockWithMeta(GameRegistry.findBlock(Mods.ModIDs.BOTANIA, "storage"), 1));
            case GAIA_SPIRIT:
            case KEVLAR:
                return soil.addBlock(new BlockWithMeta(GregTechAPI.sBlockFrames, type.material().mMetaItemSubID));
            default:
                soil.addMaterial(type.material());
                if (extraBlock != null) {
                    soil.addBlock(new BlockWithMeta(extraBlock));
                }
                return soil;
        }
    }
}
