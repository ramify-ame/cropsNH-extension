package com.ny3a.cropsnhext.crops;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

import com.gtnewhorizon.cropsnh.api.BlockWithMeta;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.ny3a.cropsnhext.CropsNHExt;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.GregTechAPI;
import gregtech.api.enums.Mods;

/** Defines the blocks accepted below crop sticks and in industrial farms. */
final class CropSubSoils {

    private CropSubSoils() {}

    static SubSoilRequirement forCrop(CropType type) {
        SubSoilRequirement soil = SubSoilRequirement.get(CropsNHExt.MODID + ":" + type.id + "Under");
        switch (type) {
            case CHROME:
            case ARSENIC:
            case GALLIUM:
                return soil.addOreDict("block" + type.material().mName);
            case TERRASTEEL:
                return soil.addBlock(block(Mods.ModIDs.BOTANIA, "storage", 1));
            case GAIA_SPIRIT:
            case KEVLAR:
                return soil.addBlock(new BlockWithMeta(GregTechAPI.sBlockFrames, type.material().mMetaItemSubID));
            case PRISMATIC:
                return soil.addBlock(block(Mods.ModIDs.BOTANIA, "livingrock", 0));
            case KNOWLEDGE:
                return soil.addBlock(new BlockWithMeta(Blocks.bookshelf, 0));
            case MYSTIC_ESSENCE:
                return soil.addBlock(block(Mods.ModIDs.THAUMCRAFT, "blockCrystal", 6));
            case MANYULLYN:
                return soil.addBlock(block(Mods.ModIDs.TINKER_CONSTRUCT, "MetalBlock", 2));
            case ENRICHED_FERTILIZER:
            case BEESWAX:
                return soil.addBlock(block(Mods.ModIDs.FORESTRY, "resourceStorage", 0));
            case FLUIX:
                return soil.addBlock(block(Mods.ModIDs.APPLIED_ENERGISTICS2, "tile.BlockFluix", 0));
            case CERTUS_QUARTZ:
                return soil.addBlock(block(Mods.ModIDs.APPLIED_ENERGISTICS2, "tile.BlockQuartz", 0));
            case RED_ALLOY:
                return soil.addBlock(block(Mods.ModIDs.GREG_TECH, "gt.blockmetal6", 1));
            case REDSTONE_ALLOY:
                return soil.addBlock(enderAlloyBlock(3));
            case ENERGETIC_ALLOY:
                return soil.addBlock(enderAlloyBlock(1));
            case VIBRANT_ALLOY:
                return soil.addBlock(enderAlloyBlock(2));
            case HONEY:
                return soil.addBlock(new BlockWithMeta(Blocks.hay_block, 0));
            case POLLEN:
                return soil.addBlock(new BlockWithMeta(Blocks.wool, 4));
            case PROPOLIS:
                return soil.addBlock(new BlockWithMeta(Blocks.planks, 0));
            case ROYAL_JELLY:
                return soil.addBlock(new BlockWithMeta(Blocks.gold_block, 0));
            case MAGNESIUM:
                return soil.addBlock(block(Mods.ModIDs.GREG_TECH, "gt.blockmetal4", 5));
            case DARK_STEEL:
                return soil.addBlock(enderAlloyBlock(6));
            case ENDERIUM:
                return soil.addBlock(block(Mods.ModIDs.GREG_TECH, "gt.blockmetal3", 1));
            case PYROTHEUM:
                return soil.addBlock(new BlockWithMeta(Blocks.obsidian, 0));
            case CRYOTHEUM:
                return soil.addBlock(new BlockWithMeta(Blocks.packed_ice, 0));
            default:
                return soil.addMaterial(type.material());
        }
    }

    static SubSoilRequirement withExtraBlock(CropType type, Block extraBlock) {
        SubSoilRequirement soil = forCrop(type);
        if (extraBlock != null) {
            soil.addBlock(new BlockWithMeta(extraBlock));
        }
        return soil;
    }

    private static BlockWithMeta enderAlloyBlock(int meta) {
        return block(Mods.ModIDs.ENDER_I_O, "blockIngotStorage", meta);
    }

    private static BlockWithMeta block(String modId, String name, int meta) {
        return new BlockWithMeta(GameRegistry.findBlock(modId, name), meta);
    }
}
