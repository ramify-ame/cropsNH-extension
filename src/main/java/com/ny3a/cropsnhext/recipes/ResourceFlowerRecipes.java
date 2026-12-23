package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.ARSENIC;
import static com.ny3a.cropsnhext.crops.CropType.CHROME;
import static com.ny3a.cropsnhext.crops.CropType.GAIA_SPIRIT;
import static com.ny3a.cropsnhext.crops.CropType.GALLIUM;
import static com.ny3a.cropsnhext.crops.CropType.KEVLAR;
import static com.ny3a.cropsnhext.crops.CropType.TERRASTEEL;
import static com.ny3a.cropsnhext.init.CropsNHExtItems.flowers;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.FLOWERS_PER_BATCH;
import static gregtech.api.enums.TierEU.RECIPE_IV;
import static gregtech.api.enums.TierEU.RECIPE_MV;
import static gregtech.api.enums.TierEU.RECIPE_UIV;
import static gregtech.api.enums.TierEU.RECIPE_UV;
import static gregtech.api.recipe.RecipeMaps.multiblockChemicalReactorRecipes;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeConstants.UniversalChemical;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.ny3a.cropsnhext.crops.CropType;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.GregTechAPI;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.util.GTRecipeBuilder;

/** Chemical reactor recipes for field crops, Botania resources and aramid. */
final class ResourceFlowerRecipes {

    private static final int TERRASTEEL_NUGGET = 18;
    private static final int GAIA_SPIRIT_ITEM = 5;
    private static final int NOT_CONSUMED = 0;

    private ResourceFlowerRecipes() {}

    static void register() {
        addDust(CHROME);
        addDust(ARSENIC);
        addDust(GALLIUM);
        if (Mods.Botania.isModLoaded()) {
            addBotaniaRecipes();
        }
        addAramidRecipes();
    }

    private static void addDust(CropType crop) {
        GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, FLOWERS_PER_BATCH))
            .itemOutputs(
                crop.material()
                    .getDust(8))
            .duration(10 * SECONDS)
            .eut(RECIPE_MV)
            .addTo(UniversalChemical);
    }

    private static void addBotaniaRecipes() {
        Item resource = GameRegistry.findItem(Mods.ModIDs.BOTANIA, "manaResource");
        acidBatch(TERRASTEEL, RECIPE_IV, 10).itemOutputs(new ItemStack(resource, 9, TERRASTEEL_NUGGET))
            .addTo(multiblockChemicalReactorRecipes);

        ItemStack frame = new ItemStack(GregTechAPI.sBlockFrames, NOT_CONSUMED, Materials.GaiaSpirit.mMetaItemSubID);
        GTValues.RA.stdBuilder()
            .itemInputs(flowers(GAIA_SPIRIT, FLOWERS_PER_BATCH), frame)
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
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, FLOWERS_PER_BATCH))
            .fluidInputs(Materials.PhthalicAcid.getFluid(2_000))
            .duration(seconds * SECONDS)
            .eut(voltage);
    }
}
