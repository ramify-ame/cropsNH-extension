package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropType.ARSENIC;
import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.CHROME;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.GAIA_SPIRIT;
import static com.ny3a.cropsnhext.crops.CropType.GALLIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.KEVLAR;
import static com.ny3a.cropsnhext.crops.CropType.KNOWLEDGE;
import static com.ny3a.cropsnhext.crops.CropType.MANYULLYN;
import static com.ny3a.cropsnhext.crops.CropType.MYSTIC_ESSENCE;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.PRISMATIC;
import static com.ny3a.cropsnhext.crops.CropType.TERRASTEEL;

import net.minecraft.block.Block;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;
import com.ny3a.cropsnhext.blocks.CropsNHExtBlocks;
import com.ny3a.cropsnhext.config.CropsNHExtConfig;
import com.ny3a.cropsnhext.init.CropsNHExtItems;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

/** Registers crop cards in numeric ID order and declares their parents. */
public final class CropExtender {

    private static TestCrop testCrop;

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

        testCrop = new TestCrop(CropsNHExtItems.testFlower());
        CropRegistry.instance.register(testCrop);
        registerResourceCrops(infinityCatalyst);
    }

    /** Makes the test seed visible after CropsNH has generated its machine recipe listings. */
    public static void showTestCrop() {
        testCrop.showInCreativeTab();
    }

    private static void registerResourceCrops(MineralCrop infinityCatalyst) {
        registerCross(CHROME, CropsNHCrops.RedStraw, CropsNHCrops.Rubyne);
        registerCross(ARSENIC, CropsNHCrops.Galvania, CropsNHCrops.Argentia);
        registerCross(GALLIUM, CropsNHCrops.Galvania, CropsNHCrops.Thiosulfine);
        registerCross(TERRASTEEL, CropsNHCrops.Steeleafranks, CropsNHCrops.MagicalNightshade);
        registerCross(GAIA_SPIRIT, CropsNHCrops.StarWart, CropsNHCrops.MagicalNightshade);
        registerCross(KEVLAR, CropsNHCrops.OilBerry, infinityCatalyst);
        registerCross(PRISMATIC, CropsNHCrops.FloweringVine, CropsNHCrops.Papyrus);
        registerCross(KNOWLEDGE, CropsNHCrops.Papyrus, CropsNHCrops.Hemp);
        registerCross(MYSTIC_ESSENCE, CropsNHCrops.ManaBean, CropsNHCrops.EssenceOreBerry);
        registerCross(MANYULLYN, CropsNHCrops.CobaltOreBerry, CropsNHCrops.ArditeOreBerry);
    }

    private static void registerCross(CropType type, ICropCard first, ICropCard second) {
        if (type.isEnabled()) {
            CropBreeding.withSubSoil(registerCard(type), first, second);
        }
    }

    private static MineralCrop registerCard(CropType type) {
        return registerCard(type, null);
    }

    private static MineralCrop registerCard(CropType type, Block extraSubSoil) {
        int growthDuration = CropsNHExtConfig.getGrowthDuration(type);
        MineralCrop crop = new MineralCrop(
            type,
            growthDuration,
            CropsNHExtItems.flowers(type, 1),
            CropSubSoils.forCrop(type, extraSubSoil));
        CropRegistry.instance.register(crop);
        return crop;
    }
}
