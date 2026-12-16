package com.ny3a.cropsnhext.crops;

import static gregtech.api.enums.VoltageIndex.EV;
import static gregtech.api.enums.VoltageIndex.IV;
import static gregtech.api.enums.VoltageIndex.LuV;
import static gregtech.api.enums.VoltageIndex.UHV;
import static gregtech.api.enums.VoltageIndex.UV;
import static gregtech.api.enums.VoltageIndex.ZPM;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CropDefinitionsTest {

    @Test
    public void allFlowersKeepTheirRegistrationOrderAndGrowthSettings() {
        CropType[] crops = CropType.values();
        assertEquals(7, crops.length);
        assertCrop(crops[0], "neutronium", "flowerNeutronium", 20_000, LuV, LuV);
        assertCrop(crops[1], "cosmicNeutronium", "flowerCosmicNeutronium", 200_000, UV, UV);
        assertCrop(crops[2], "infinity", "flowerInfinity", 200_000, UHV, UHV);
        assertCrop(crops[3], "infinityCatalyst", "flowerInfinityCatalyst", 20_000, UV, UV);
        assertCrop(crops[4], "draconium", "flowerDraconium", 20_000, IV, ZPM);
        assertCrop(crops[5], "awakenedDraconium", "flowerAwakenedDraconium", 20_000, UV, UV);
        assertCrop(crops[6], "bedrockium", "flowerBedrockium", 20_000, EV, LuV);
    }

    private static void assertCrop(CropType crop, String id, String flower, int growth, int breedingTier,
        int seedBedTier) {
        assertEquals(id, crop.id);
        assertEquals(flower, crop.flowerName());
        assertEquals(id, growth, crop.defaultGrowth);
        assertEquals(id, breedingTier, crop.breedingTier);
        assertEquals(id, seedBedTier, crop.seedBedTier);
    }
}
