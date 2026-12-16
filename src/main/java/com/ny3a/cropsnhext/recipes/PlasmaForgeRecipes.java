package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY;
import static com.ny3a.cropsnhext.init.CropsNHExtItems.flowers;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeConstants.COIL_HEAT;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.recipe.RecipeMaps;
import gregtech.api.util.GTRecipeBuilder;

final class PlasmaForgeRecipes {

    private static final int INFINITY_CATALYST_META = 5;

    private PlasmaForgeRecipes() {}

    static void register() {
        registerInfinity();
        registerCosmicNeutronium();
    }

    private static void registerInfinity() {
        Item resource = GameRegistry.findItem(Mods.ModIDs.AVARITIA, "Resource");

        infinity(resource, 4, Materials.ExcitedDTSC.getFluid(9_667), 19_334, 512 * INGOTS).circuit(3)
            .duration(625)
            .eut(819_200_000)
            .metadata(COIL_HEAT, 13_500)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        infinity(resource, 2, Materials.ExcitedDTEC.getFluid(22_307), 22_307, 256 * INGOTS).circuit(3)
            .duration(1_250)
            .eut(409_600_000)
            .metadata(COIL_HEAT, 13_500)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        infinity(resource, 1, Materials.ExcitedDTRC.getFluid(50_092), 25_046, 128 * INGOTS).circuit(2)
            .duration(2_500)
            .eut(204_800_000)
            .metadata(COIL_HEAT, 12_600)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        infinity(resource, 1, Materials.ExcitedDTRC.getFluid(782), 391, 2 * INGOTS).circuit(3)
            .duration(19)
            .eut(3_200_000)
            .metadata(COIL_HEAT, 10_800)
            .addTo(RecipeMaps.plasmaForgeRecipes);
    }

    private static void registerCosmicNeutronium() {
        cosmicNeutronium(Materials.ExcitedDTEC.getFluid(889), 889, 4_096 * INGOTS).duration(106)
            .eut(409_600_000)
            .metadata(COIL_HEAT, 13_500)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        cosmicNeutronium(Materials.ExcitedDTRC.getFluid(2_108), 1_054, 2_048 * INGOTS).duration(213)
            .eut(204_800_000)
            .metadata(COIL_HEAT, 12_600)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        cosmicNeutronium(Materials.ExcitedDTPC.getFluid(4_886), 1_221, 1_024 * INGOTS).duration(427)
            .eut(102_400_000)
            .metadata(COIL_HEAT, 11_700)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        cosmicNeutronium(Materials.ExcitedDTCC.getFluid(12_486), 1_560, 512 * INGOTS).duration(854)
            .eut(51_200_000)
            .metadata(COIL_HEAT, 10_800)
            .addTo(RecipeMaps.plasmaForgeRecipes);
    }

    private static GTRecipeBuilder infinity(Item resource, int count, FluidStack excited, int residue, int molten) {
        ItemStack catalyst = resource == null ? Materials.InfinityCatalyst.getDust(count)
            : new ItemStack(resource, count, INFINITY_CATALYST_META);
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(INFINITY, 1), catalyst)
            .fluidInputs(excited)
            .fluidOutputs(
                Materials.DTR.getFluid(residue),
                INFINITY.material()
                    .getMolten(molten));
    }

    private static GTRecipeBuilder cosmicNeutronium(FluidStack excited, int residue, int copper) {
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(COSMIC_NEUTRONIUM, 1))
            .fluidInputs(excited, Materials.Copper.getMolten(copper))
            .fluidOutputs(
                Materials.DTR.getFluid(residue),
                COSMIC_NEUTRONIUM.material()
                    .getMolten(2 * copper))
            .circuit(1);
    }
}
