package com.ny3a.cropsnhext.crops;

import static com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes.end;
import static com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes.stone;
import static gregtech.api.enums.VoltageIndex.EV;
import static gregtech.api.enums.VoltageIndex.IV;
import static gregtech.api.enums.VoltageIndex.LuV;
import static gregtech.api.enums.VoltageIndex.UHV;
import static gregtech.api.enums.VoltageIndex.UV;
import static gregtech.api.enums.VoltageIndex.ZPM;

import java.util.function.Supplier;

import com.gtnewhorizon.cropsnh.api.ISoilList;

import gregtech.api.enums.Materials;

/** Flower item order and fixed crop attributes. Registry objects are resolved only during registration. */
public enum CropType {

    NEUTRONIUM("neutronium", () -> Materials.Neutronium, 20_000, LuV, LuV, () -> stone, 0xF0F0F0, 0x3A3A3A),
    COSMIC_NEUTRONIUM("cosmicNeutronium", () -> Materials.CosmicNeutronium, 200_000, UV, UV, () -> end, 0x24242E,
        0x8FA8E8),
    INFINITY("infinity", () -> Materials.Infinity, 200_000, UHV, UHV, () -> end, 0xFFFFFF, 0xD6E4FF),
    INFINITY_CATALYST("infinityCatalyst", () -> Materials.InfinityCatalyst, 20_000, UV, UV, () -> end, 0xF0F0F0,
        0xC8B890),
    DRACONIUM("draconium", () -> Materials.Draconium, 20_000, IV, ZPM, () -> stone, 0x6A3AA8, 0xB48CE0),
    AWAKENED_DRACONIUM("awakenedDraconium", () -> Materials.DraconiumAwakened, 20_000, UV, UV, () -> stone, 0xB86BB8,
        0x4A2A4A),
    BEDROCKIUM("bedrockium", () -> Materials.Bedrockium, 20_000, EV, LuV, () -> stone, 0x6E6E6E, 0x2E2E2E);

    public final String id;
    public final int defaultGrowth;
    final int breedingTier;
    final int seedBedTier;
    final int primaryColor;
    final int secondaryColor;
    private final Supplier<Materials> material;
    private final Supplier<ISoilList> soil;

    CropType(String id, Supplier<Materials> material, int defaultGrowth, int breedingTier, int seedBedTier,
        Supplier<ISoilList> soil, int primaryColor, int secondaryColor) {
        this.id = id;
        this.material = material;
        this.defaultGrowth = defaultGrowth;
        this.breedingTier = breedingTier;
        this.seedBedTier = seedBedTier;
        this.soil = soil;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
    }

    public String flowerName() {
        return "flower" + Character.toUpperCase(id.charAt(0)) + id.substring(1);
    }

    public Materials material() {
        return material.get();
    }

    ISoilList soil() {
        return soil.get();
    }
}
