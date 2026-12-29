package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.CERTUS_QUARTZ;
import static com.ny3a.cropsnhext.crops.CropType.DARK_STEEL;
import static com.ny3a.cropsnhext.crops.CropType.ENDERIUM;
import static com.ny3a.cropsnhext.crops.CropType.ENERGETIC_ALLOY;
import static com.ny3a.cropsnhext.crops.CropType.ENRICHED_FERTILIZER;
import static com.ny3a.cropsnhext.crops.CropType.FLUIX;
import static com.ny3a.cropsnhext.crops.CropType.REDSTONE_ALLOY;
import static com.ny3a.cropsnhext.crops.CropType.RED_ALLOY;
import static com.ny3a.cropsnhext.crops.CropType.VIBRANT_ALLOY;
import static gregtech.api.enums.Mods.ModIDs.APPLIED_ENERGISTICS2;
import static gregtech.api.enums.TierEU.RECIPE_EV;
import static gregtech.api.enums.TierEU.RECIPE_HV;
import static gregtech.api.enums.TierEU.RECIPE_LV;
import static gregtech.api.util.GTRecipeConstants.UniversalChemical;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import com.gtnewhorizon.cropsnh.init.CropsNHFluids;
import com.ny3a.cropsnhext.crops.CropType;
import com.ny3a.cropsnhext.init.CropsNHExtItems;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.GTValues;
import gregtech.api.util.GTRecipeBuilder;

/** Processes two-flower batches in both chemical reactors. */
final class TwoFlowerRecipes {

    private static final int DURATION_TICKS = 128;
    private static final int FERTILIZER_LITRES = 144;

    private TwoFlowerRecipes() {}

    static void register() {
        if (ENRICHED_FERTILIZER.isEnabled()) {
            recipe(ENRICHED_FERTILIZER, RECIPE_LV)
                .fluidOutputs(new FluidStack(CropsNHFluids.enrichedFertilizer, FERTILIZER_LITRES))
                .addTo(UniversalChemical);
        }
        if (FLUIX.isEnabled()) {
            Item material = GameRegistry.findItem(APPLIED_ENERGISTICS2, "item.ItemMultiMaterial");
            addCrystalDust(FLUIX, material, 8);
            addCrystalDust(CERTUS_QUARTZ, material, 2);
        }
        addAlloyDust(RED_ALLOY, RECIPE_LV);
        addAlloyDust(REDSTONE_ALLOY, RECIPE_LV);
        addAlloyDust(ENERGETIC_ALLOY, RECIPE_HV);
        addAlloyDust(VIBRANT_ALLOY, RECIPE_HV);
        addAlloyDust(DARK_STEEL, RECIPE_HV);
        addAlloyDust(ENDERIUM, RECIPE_EV);
    }

    private static void addCrystalDust(CropType crop, Item material, int meta) {
        recipe(crop, RECIPE_LV).itemOutputs(new ItemStack(material, 1, meta))
            .addTo(UniversalChemical);
    }

    private static void addAlloyDust(CropType crop, long voltage) {
        if (crop.isEnabled()) {
            recipe(crop, voltage).itemOutputs(
                crop.material()
                    .getDust(1))
                .addTo(UniversalChemical);
        }
    }

    private static GTRecipeBuilder recipe(CropType crop, long voltage) {
        return GTValues.RA.stdBuilder()
            .itemInputs(CropsNHExtItems.flowers(crop, 2))
            .duration(DURATION_TICKS)
            .eut(voltage);
    }
}
