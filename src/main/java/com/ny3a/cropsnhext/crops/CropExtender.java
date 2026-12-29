package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropType.ARSENIC;
import static com.ny3a.cropsnhext.crops.CropType.CERTUS_QUARTZ;
import static com.ny3a.cropsnhext.crops.CropType.CHROME;
import static com.ny3a.cropsnhext.crops.CropType.ENRICHED_FERTILIZER;
import static com.ny3a.cropsnhext.crops.CropType.FLUIX;
import static com.ny3a.cropsnhext.crops.CropType.GAIA_SPIRIT;
import static com.ny3a.cropsnhext.crops.CropType.GALLIUM;
import static com.ny3a.cropsnhext.crops.CropType.KEVLAR;
import static com.ny3a.cropsnhext.crops.CropType.KNOWLEDGE;
import static com.ny3a.cropsnhext.crops.CropType.MANYULLYN;
import static com.ny3a.cropsnhext.crops.CropType.MYSTIC_ESSENCE;
import static com.ny3a.cropsnhext.crops.CropType.PRISMATIC;
import static com.ny3a.cropsnhext.crops.CropType.TERRASTEEL;

import java.util.EnumMap;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.ny3a.cropsnhext.config.CropsNHExtConfig;
import com.ny3a.cropsnhext.init.CropsNHExtItems;

/** Registers crop cards in numeric ID order and declares their parents. */
public final class CropExtender {

    private static TestCrop testCrop;

    private CropExtender() {}

    /** Runs after the built-in mutations and before CropsNH creates the machine recipes. */
    public static void register() {
        MineralCrop infinityCatalyst = BulkCropRegistration.register();
        testCrop = new TestCrop(CropsNHExtItems.testFlower());
        CropRegistry.instance.register(testCrop);
        registerResourceCrops(infinityCatalyst);
        EnumMap<CropType, MineralCrop> alloyParents = AlloyCropRegistration.register();
        ApiaryCropRegistration.register();
        MetalCropRegistration.register(alloyParents);
        ThermalCropRegistration.register();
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
        registerCross(ENRICHED_FERTILIZER, CropsNHCrops.Fertilia, CropsNHCrops.Withereed);
        registerCross(FLUIX, CropsNHCrops.RedStraw, CropsNHCrops.Lazulia);
        registerCross(CERTUS_QUARTZ, CropsNHCrops.EvilOre, CropsNHCrops.SandLily);
    }

    private static void registerCross(CropType type, ICropCard first, ICropCard second) {
        if (type.isEnabled()) {
            CropBreeding.withSubSoil(registerCard(type), first, second);
        }
    }

    static MineralCrop registerCard(CropType type) {
        return registerCard(type, CropSubSoils.forCrop(type));
    }

    static MineralCrop registerCard(CropType type, SubSoilRequirement subSoil) {
        MineralCrop crop = new MineralCrop(
            type,
            CropsNHExtConfig.getGrowthDuration(type),
            CropsNHExtItems.flowers(type, 1),
            subSoil);
        CropRegistry.instance.register(crop);
        return crop;
    }
}
