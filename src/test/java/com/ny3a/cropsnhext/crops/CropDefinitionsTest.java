package com.ny3a.cropsnhext.crops;

import static gregtech.api.enums.VoltageIndex.EV;
import static gregtech.api.enums.VoltageIndex.HV;
import static gregtech.api.enums.VoltageIndex.IV;
import static gregtech.api.enums.VoltageIndex.LuV;
import static gregtech.api.enums.VoltageIndex.MV;
import static gregtech.api.enums.VoltageIndex.UEV;
import static gregtech.api.enums.VoltageIndex.UHV;
import static gregtech.api.enums.VoltageIndex.UV;
import static gregtech.api.enums.VoltageIndex.ZPM;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Arrays;
import java.util.EnumSet;

import javax.imageio.ImageIO;

import net.minecraftforge.common.BiomeDictionary.Type;

import org.junit.Test;

import com.ny3a.cropsnhext.init.CropsNHExtItems;

public class CropDefinitionsTest {

    @Test
    public void resourceCropsKeepTheirRegistrationOrderGrowthSettingsAndCultivationModes() {
        CropType[] crops = CropType.values();
        assertEquals(34, crops.length);
        assertCrop(crops[0], "neutronium", "flowerNeutronium", 15, 20_000, LuV, LuV);
        assertCrop(crops[1], "cosmicNeutronium", "flowerCosmicNeutronium", 15, 200_000, UV, UV);
        assertCrop(crops[2], "infinity", "flowerInfinity", 15, 200_000, UHV, UHV);
        assertCrop(crops[3], "infinityCatalyst", "flowerInfinityCatalyst", 15, 20_000, UV, UV);
        assertCrop(crops[4], "draconium", "flowerDraconium", 15, 20_000, IV, ZPM);
        assertCrop(crops[5], "awakenedDraconium", "flowerAwakenedDraconium", 15, 20_000, UV, UV);
        assertCrop(crops[6], "bedrockium", "flowerBedrockium", 15, 20_000, EV, LuV);
        assertCrop(crops[7], "chrome", "flowerChrome", 9, 2_000, MV, MV);
        assertCrop(crops[8], "arsenic", "flowerArsenic", 8, 2_000, MV, MV);
        assertCrop(crops[9], "gallium", "flowerGallium", 8, 2_000, MV, MV);
        assertCrop(crops[10], "terrasteel", "flowerTerrasteel", 13, 20_000, EV, EV);
        assertCrop(crops[11], "gaiaSpirit", "flowerGaiaSpirit", 14, 20_000, UV, LuV);
        assertCrop(crops[12], "kevlar", "flowerKevlar", 15, 20_000, UEV, UEV);
        assertCrop(crops[13], "prismatic", "flowerPrismatic", 6, 1_200, MV, MV);
        assertCrop(crops[14], "knowledge", "flowerKnowledge", 8, 2_000, MV, MV);
        assertCrop(crops[15], "mysticEssence", "flowerMysticEssence", 7, 1_600, MV, MV);
        assertCrop(crops[16], "manyullyn", "flowerManyullyn", 8, 2_000, MV, MV);
        assertCrop(crops[17], "enrichedFertilizer", "flowerEnrichedFertilizer", 8, 2_000, MV, MV);
        assertCrop(crops[18], "fluix", "flowerFluix", 8, 2_000, MV, MV);
        assertCrop(crops[19], "certusQuartz", "flowerCertusQuartz", 8, 2_000, MV, MV);
        assertCrop(crops[20], "redAlloy", "flowerRedAlloy", 7, 1_600, MV, MV);
        assertCrop(crops[21], "redstoneAlloy", "flowerRedstoneAlloy", 8, 2_000, MV, MV);
        assertCrop(crops[22], "energeticAlloy", "flowerEnergeticAlloy", 9, 2_400, MV, MV);
        assertCrop(crops[23], "vibrantAlloy", "flowerVibrantAlloy", 10, 3_200, MV, MV);
        assertAppendedCrops(Arrays.copyOfRange(crops, 24, crops.length));

        EnumSet<CropType> withoutMaterial = EnumSet.allOf(CropType.class);
        withoutMaterial.removeIf(CropType::hasMaterial);
        EnumSet<CropType> expected = EnumSet
            .of(CropType.PRISMATIC, CropType.KNOWLEDGE, CropType.MYSTIC_ESSENCE, CropType.ENRICHED_FERTILIZER);
        expected.addAll(EnumSet.range(CropType.HONEY, CropType.ROYAL_JELLY));
        assertEquals(expected, withoutMaterial);
        assertCultivationModes();
        assertLikedBiomes();
    }

    private static void assertAppendedCrops(CropType[] crops) {
        assertArrayEquals(
            new String[] { "honey", "beeswax", "pollen", "propolis", "royalJelly", "magnesium", "darkSteel", "enderium",
                "pyrotheum", "cryotheum" },
            Arrays.stream(crops)
                .map(crop -> crop.id)
                .toArray());
        assertArrayEquals(
            new int[] { 6, 7, 7, 7, 9, 8, 10, 12, 10, 10 },
            Arrays.stream(crops)
                .mapToInt(crop -> crop.tier)
                .toArray());
        assertArrayEquals(
            new int[] { 1_200, 1_600, 1_600, 1_800, 3_200, 2_000, 3_200, 8_000, 4_800, 4_800 },
            Arrays.stream(crops)
                .mapToInt(crop -> crop.defaultGrowth)
                .toArray());
        int[] machineTiers = { MV, MV, MV, MV, MV, MV, HV, EV, HV, HV };
        assertArrayEquals(
            machineTiers,
            Arrays.stream(crops)
                .mapToInt(crop -> crop.breedingTier)
                .toArray());
        assertArrayEquals(
            machineTiers,
            Arrays.stream(crops)
                .mapToInt(crop -> crop.seedBedTier)
                .toArray());
        assertArrayEquals(
            new Type[][] { { Type.LUSH, Type.PLAINS }, { Type.PLAINS, Type.FOREST }, { Type.PLAINS, Type.LUSH },
                { Type.FOREST, Type.WET }, { Type.LUSH, Type.FOREST }, { Type.MOUNTAIN, Type.DRY },
                { Type.NETHER, Type.DRY }, { Type.END, Type.MAGICAL }, { Type.HOT, Type.NETHER },
                { Type.COLD, Type.SNOWY } },
            Arrays.stream(crops)
                .map(crop -> crop.likedBiomes)
                .toArray(Type[][]::new));
    }

    private static void assertCultivationModes() {
        assertEquals(EnumSet.range(CropType.NEUTRONIUM, CropType.BEDROCKIUM), cropsWith(Cultivation.BULK_BREEDING));
        EnumSet<CropType> fieldCrops = EnumSet.range(CropType.CHROME, CropType.GALLIUM);
        fieldCrops.addAll(EnumSet.range(CropType.PRISMATIC, CropType.VIBRANT_ALLOY));
        fieldCrops.addAll(EnumSet.range(CropType.HONEY, CropType.PROPOLIS));
        fieldCrops.add(CropType.MAGNESIUM);
        fieldCrops.add(CropType.DARK_STEEL);
        assertEquals(fieldCrops, cropsWith(Cultivation.FIELD));
        assertEquals(
            EnumSet.of(
                CropType.TERRASTEEL,
                CropType.GAIA_SPIRIT,
                CropType.KEVLAR,
                CropType.ROYAL_JELLY,
                CropType.ENDERIUM,
                CropType.PYROTHEUM,
                CropType.CRYOTHEUM),
            cropsWith(Cultivation.INDUSTRIAL));
    }

    private static void assertLikedBiomes() {
        assertBiomes(cropsWith(Cultivation.BULK_BREEDING), Type.END, Type.DRY);
        assertBiomes(EnumSet.range(CropType.CHROME, CropType.GALLIUM), Type.HOT, Type.MOUNTAIN);
        assertBiomes(EnumSet.of(CropType.TERRASTEEL), Type.MAGICAL, Type.FOREST);
        assertBiomes(EnumSet.of(CropType.GAIA_SPIRIT), Type.MAGICAL, Type.END);
        assertBiomes(EnumSet.of(CropType.KEVLAR), Type.DRY, Type.END);
        assertBiomes(EnumSet.of(CropType.PRISMATIC), Type.MAGICAL, Type.LUSH);
        assertBiomes(EnumSet.of(CropType.KNOWLEDGE), Type.MAGICAL, Type.WET);
        assertBiomes(EnumSet.of(CropType.MYSTIC_ESSENCE), Type.MAGICAL, Type.FOREST);
        assertBiomes(EnumSet.of(CropType.MANYULLYN), Type.HOT, Type.NETHER);
        assertBiomes(EnumSet.of(CropType.ENRICHED_FERTILIZER), Type.WET, Type.SWAMP);
        assertBiomes(EnumSet.of(CropType.FLUIX), Type.HOT, Type.SANDY);
        assertBiomes(EnumSet.of(CropType.CERTUS_QUARTZ), Type.DRY, Type.SANDY);
        assertBiomes(EnumSet.of(CropType.RED_ALLOY), Type.PLAINS, Type.LUSH);
        assertBiomes(EnumSet.of(CropType.REDSTONE_ALLOY), Type.PLAINS, Type.HOT);
        assertBiomes(EnumSet.of(CropType.ENERGETIC_ALLOY), Type.HOT, Type.NETHER);
        assertBiomes(EnumSet.of(CropType.VIBRANT_ALLOY), Type.END, Type.HOT);
    }

    private static void assertBiomes(EnumSet<CropType> crops, Type first, Type second) {
        for (CropType crop : crops) {
            assertEquals(crop.id, EnumSet.of(first, second), EnumSet.copyOf(Arrays.asList(crop.likedBiomes)));
        }
    }

    private static EnumSet<CropType> cropsWith(Cultivation cultivation) {
        EnumSet<CropType> result = EnumSet.allOf(CropType.class);
        result.removeIf(crop -> crop.cultivation != cultivation);
        return result;
    }

    @Test
    public void allCropsHaveFourGrowthTexturesAndAFlowerIcon() throws IOException {
        for (CropType crop : CropType.values()) {
            assertTextures(crop.id, crop.flowerName());
        }
        assertTextures(TestCrop.ID, CropsNHExtItems.TEST_FLOWER_ID);
    }

    private static void assertTextures(String id, String flower) throws IOException {
        for (int stage = 1; stage <= 4; stage++) {
            assertSprite("blocks/crops/" + id + "/" + stage + ".png");
        }
        assertSprite("items/" + flower + ".png");
    }

    private static void assertSprite(String path) throws IOException {
        BufferedImage sprite = ImageIO
            .read(CropDefinitionsTest.class.getResource("/assets/cropsnhext/textures/" + path));
        assertEquals(path, 16, sprite.getWidth());
        assertEquals(path, 16, sprite.getHeight());
    }

    private static void assertCrop(CropType crop, String id, String flower, int tier, int growth, int breedingTier,
        int seedBedTier) {
        assertEquals(id, crop.id);
        assertEquals(flower, crop.flowerName());
        assertEquals(id, tier, crop.tier);
        assertEquals(id, growth, crop.defaultGrowth);
        assertEquals(id, breedingTier, crop.breedingTier);
        assertEquals(id, seedBedTier, crop.seedBedTier);
    }
}
