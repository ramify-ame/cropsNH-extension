package com.ny3a.cropsnhext.crops;

import static com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes.end;
import static com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes.farmland;
import static com.gtnewhorizon.cropsnh.api.CropsNHSoilTypes.stone;
import static gregtech.api.enums.VoltageIndex.EV;
import static gregtech.api.enums.VoltageIndex.IV;
import static gregtech.api.enums.VoltageIndex.LuV;
import static gregtech.api.enums.VoltageIndex.MV;
import static gregtech.api.enums.VoltageIndex.UEV;
import static gregtech.api.enums.VoltageIndex.UHV;
import static gregtech.api.enums.VoltageIndex.UV;
import static gregtech.api.enums.VoltageIndex.ZPM;

import java.util.function.Supplier;

import net.minecraftforge.common.BiomeDictionary.Type;

import com.gtnewhorizon.cropsnh.api.ISoilList;

import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;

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
    BEDROCKIUM("bedrockium", () -> Materials.Bedrockium, 20_000, EV, LuV, () -> stone, 0x6E6E6E, 0x2E2E2E),
    CHROME("chrome", () -> Materials.Chrome, 9, 2_000, 0xF2B4B7, 0xA45F70, Type.HOT, Type.MOUNTAIN),
    ARSENIC("arsenic", () -> Materials.Arsenic, 8, 2_000, 0xF58527, 0x963D19, Type.HOT, Type.MOUNTAIN),
    GALLIUM("gallium", () -> Materials.Gallium, 8, 2_000, 0xA4B5F2, 0x50598C, Type.HOT, Type.MOUNTAIN),
    TERRASTEEL("terrasteel", () -> Materials.Terrasteel, 13, 20_000, EV, EV, () -> stone, 0x76E51D, 0x387310,
        Cultivation.INDUSTRIAL, Type.MAGICAL, Type.FOREST),
    GAIA_SPIRIT("gaiaSpirit", () -> Materials.GaiaSpirit, 14, 20_000, UV, LuV, () -> stone, 0x58C4F5, 0x633AAC,
        Cultivation.INDUSTRIAL, Type.MAGICAL, Type.END),
    KEVLAR("kevlar", () -> Materials.Kevlar, 15, 20_000, UEV, UEV, () -> end, 0xEED953, 0xA47A1F,
        Cultivation.INDUSTRIAL, Type.DRY, Type.END),
    PRISMATIC("prismatic", 6, 1_200, 0xF9578A, 0x4DB9FF, Type.MAGICAL, Type.LUSH),
    KNOWLEDGE("knowledge", 8, 2_000, 0xE8B879, 0x924337, Type.MAGICAL, Type.WET),
    MYSTIC_ESSENCE("mysticEssence", 7, 1_600, 0x53E9B9, 0x44449F, Type.MAGICAL, Type.FOREST),
    MANYULLYN("manyullyn", () -> Materials.Manyullyn, 8, 2_000, 0x973EED, 0xEBC1FF, Type.HOT, Type.NETHER),
    ENRICHED_FERTILIZER("enrichedFertilizer", null, 8, 2_000, MV, MV, () -> farmland, 0x31E52B, 0x167346,
        Cultivation.FIELD, Type.WET, Type.SWAMP),
    FLUIX("fluix", () -> Materials.Fluix, 8, 2_000, 0x9261D5, 0xF58BDF, Type.HOT, Type.SANDY),
    CERTUS_QUARTZ("certusQuartz", () -> Materials.CertusQuartz, 8, 2_000, 0x9CD9FF, 0x4A7FA7, Type.DRY, Type.SANDY),
    RED_ALLOY("redAlloy", () -> Materials.RedAlloy, 7, 1_600, 0xD41825, 0x82152D, Type.PLAINS, Type.LUSH),
    REDSTONE_ALLOY("redstoneAlloy", () -> Materials.RedstoneAlloy, 8, 2_000, 0xFF4836, 0xFFAF84, Type.PLAINS, Type.HOT),
    ENERGETIC_ALLOY("energeticAlloy", () -> Materials.EnergeticAlloy, 9, 2_400, 0xFF951D, 0xB45015, Type.HOT,
        Type.NETHER),
    VIBRANT_ALLOY("vibrantAlloy", () -> Materials.VibrantAlloy, 10, 3_200, 0xABDF24, 0xF7E870, Type.END, Type.HOT);

    public final String id;
    public final int defaultGrowth;
    final int tier;
    final int breedingTier;
    final int seedBedTier;
    final int primaryColor;
    final int secondaryColor;
    final Cultivation cultivation;
    final Type[] likedBiomes;
    private final Supplier<Materials> material;
    private final Supplier<ISoilList> soil;

    CropType(String id, int tier, int defaultGrowth, int primaryColor, int secondaryColor, Type... likedBiomes) {
        this(id, null, tier, defaultGrowth, primaryColor, secondaryColor, likedBiomes);
    }

    /** Stone-grown field crops use an MV breeder and seed bed. */
    CropType(String id, Supplier<Materials> material, int tier, int defaultGrowth, int primaryColor, int secondaryColor,
        Type... likedBiomes) {
        this(
            id,
            material,
            tier,
            defaultGrowth,
            MV,
            MV,
            () -> stone,
            primaryColor,
            secondaryColor,
            Cultivation.FIELD,
            likedBiomes);
    }

    CropType(String id, Supplier<Materials> material, int defaultGrowth, int breedingTier, int seedBedTier,
        Supplier<ISoilList> soil, int primaryColor, int secondaryColor) {
        this(
            id,
            material,
            15,
            defaultGrowth,
            breedingTier,
            seedBedTier,
            soil,
            primaryColor,
            secondaryColor,
            Cultivation.BULK_BREEDING,
            Type.END,
            Type.DRY);
    }

    CropType(String id, Supplier<Materials> material, int tier, int defaultGrowth, int breedingTier, int seedBedTier,
        Supplier<ISoilList> soil, int primaryColor, int secondaryColor, Cultivation cultivation, Type... likedBiomes) {
        this.id = id;
        this.material = material;
        this.tier = tier;
        this.defaultGrowth = defaultGrowth;
        this.breedingTier = breedingTier;
        this.seedBedTier = seedBedTier;
        this.soil = soil;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.cultivation = cultivation;
        this.likedBiomes = likedBiomes;
    }

    public String flowerName() {
        return "flower" + Character.toUpperCase(id.charAt(0)) + id.substring(1);
    }

    /** Includes the mods that supply parents, sub-soils and processing outputs. */
    public boolean isEnabled() {
        switch (this) {
            case TERRASTEEL:
            case GAIA_SPIRIT:
                return Mods.Botania.isModLoaded();
            case PRISMATIC:
                return Mods.Botania.isModLoaded() && Mods.BiomesOPlenty.isModLoaded();
            case KNOWLEDGE:
                return Mods.Thaumcraft.isModLoaded() && Mods.MagicBees.isModLoaded();
            case MYSTIC_ESSENCE:
                return Mods.Thaumcraft.isModLoaded() && Mods.MagicBees.isModLoaded()
                    && Mods.TinkerConstruct.isModLoaded();
            case MANYULLYN:
                return Mods.TinkerConstruct.isModLoaded();
            case ENRICHED_FERTILIZER:
                return Mods.Forestry.isModLoaded();
            case FLUIX:
            case CERTUS_QUARTZ:
                return Mods.AppliedEnergistics2.isModLoaded();
            case REDSTONE_ALLOY:
            case ENERGETIC_ALLOY:
            case VIBRANT_ALLOY:
                return Mods.EnderIO.isModLoaded();
            default:
                return true;
        }
    }

    boolean hasMaterial() {
        return material != null;
    }

    public Materials material() {
        return material.get();
    }

    ISoilList soil() {
        return soil.get();
    }
}
