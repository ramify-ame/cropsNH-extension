package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;

import net.minecraft.block.Block;

import com.gtnewhorizon.cropsnh.api.BlockWithMeta;
import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.ny3a.cropsnhext.CropsNHExt;
import com.ny3a.cropsnhext.blocks.CropsNHExtBlocks;
import com.ny3a.cropsnhext.config.CropsNHExtConfig;
import com.ny3a.cropsnhext.init.CropsNHExtItems;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

/** Registers crop cards in numeric ID order, then declares their machine crosses. */
public final class CropExtender {

    private CropExtender() {}

    /** Runs after the built-in mutations and before CropsNH creates the machine recipes. */
    public static void register() {
        Block bedrockiumBlock = GameRegistry.findBlock(Mods.ModIDs.EXTRA_UTILITIES, "block_bedrockium");
        Block catalystBlock = CropsNHExtBlocks.blockInfinityCatalyst;

        MineralCrop neutronium = registerCard(NEUTRONIUM);
        MineralCrop cosmicNeutronium = registerCard(COSMIC_NEUTRONIUM);
        MineralCrop infinityCatalyst = registerCard(INFINITY_CATALYST, catalystBlock);
        MineralCrop infinity = registerCard(INFINITY);
        MineralCrop draconium = registerCard(DRACONIUM);
        MineralCrop awakenedDraconium = registerCard(AWAKENED_DRACONIUM);
        MineralCrop bedrockium = registerCard(BEDROCKIUM, bedrockiumBlock);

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
    }

    /** Registers the test crop after CropsNH has generated its machine recipe listings. */
    public static void registerTestCrop() {
        CropRegistry.instance.register(new TestCrop(CropsNHExtItems.testFlower()));
    }

    private static MineralCrop registerCard(CropType type) {
        return registerCard(type, null);
    }

    private static MineralCrop registerCard(CropType type, Block extraSubSoil) {
        SubSoilRequirement subSoil = SubSoilRequirement.get(CropsNHExt.MODID + ":" + type.id + "Under")
            .addMaterial(type.material());
        if (extraSubSoil != null) {
            subSoil.addBlock(new BlockWithMeta(extraSubSoil));
        }

        int growthDuration = CropsNHExtConfig.getGrowthDuration(type);
        MineralCrop crop = new MineralCrop(type, growthDuration, CropsNHExtItems.flowers(type, 1), subSoil);
        CropRegistry.instance.register(crop);
        return crop;
    }
}
