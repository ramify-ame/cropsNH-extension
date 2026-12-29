package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.GAIA_SPIRIT;
import static com.ny3a.cropsnhext.crops.CropType.KEVLAR;
import static com.ny3a.cropsnhext.crops.CropType.TERRASTEEL;
import static com.ny3a.cropsnhext.recipes.FlowerBatch.NOT_CONSUMED;
import static gregtech.api.enums.TierEU.RECIPE_IV;
import static gregtech.api.enums.TierEU.RECIPE_UIV;
import static gregtech.api.enums.TierEU.RECIPE_UV;
import static gregtech.api.recipe.RecipeMaps.multiblockChemicalReactorRecipes;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.crops.CropType;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.GregTechAPI;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.util.GTRecipeBuilder;

/** Processes Terrasteel, Gaia Spirit and Aramid exclusively in the large chemical reactor. */
final class IndustrialFlowerRecipes {

    private static final int TERRASTEEL_NUGGET = 18;
    private static final int GAIA_SPIRIT_ITEM = 5;

    private IndustrialFlowerRecipes() {}

    static void register() {
        addBotaniaRecipes();
        addAramidRecipes();
    }

    private static void addBotaniaRecipes() {
        boolean terrasteel = TERRASTEEL.isEnabled();
        boolean gaiaSpirit = GAIA_SPIRIT.isEnabled();
        if (!terrasteel && !gaiaSpirit) {
            return;
        }

        Item resource = GameRegistry.findItem(Mods.ModIDs.BOTANIA, "manaResource");
        if (terrasteel) {
            acidBatch(TERRASTEEL, RECIPE_IV, 10).itemOutputs(new ItemStack(resource, 9, TERRASTEEL_NUGGET))
                .addTo(multiblockChemicalReactorRecipes);
        }
        if (gaiaSpirit) {
            addGaiaSpirit(resource);
        }
    }

    private static void addGaiaSpirit(Item resource) {
        ItemStack frame = new ItemStack(GregTechAPI.sBlockFrames, NOT_CONSUMED, Materials.GaiaSpirit.mMetaItemSubID);
        GTValues.RA.stdBuilder()
            .itemInputs(FlowerBatch.flowers(GAIA_SPIRIT), frame)
            .fluidInputs(Materials.Terrasteel.getMolten(2 * INGOTS))
            .itemOutputs(new ItemStack(resource, 2, GAIA_SPIRIT_ITEM))
            .duration(20 * SECONDS)
            .eut(RECIPE_UV)
            .addTo(multiblockChemicalReactorRecipes);
    }

    private static void addAramidRecipes() {
        acidBatch(KEVLAR, RECIPE_UIV, 20).circuit(2)
            .itemOutputs(Materials.Kevlar.getIngots(1))
            .addTo(multiblockChemicalReactorRecipes);
        acidBatch(KEVLAR, RECIPE_UIV, 20).circuit(1)
            .itemOutputs(Materials.Kevlar.getNuggets(9))
            .addTo(multiblockChemicalReactorRecipes);
    }

    private static GTRecipeBuilder acidBatch(CropType crop, long voltage, int seconds) {
        return FlowerBatch.recipe(crop, voltage, seconds)
            .fluidInputs(Materials.PhthalicAcid.getFluid(2_000));
    }
}
