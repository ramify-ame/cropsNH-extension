package com.ny3a.cropsnhext.recipes;

import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeConstants.COIL_HEAT;

import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;
import com.ny3a.cropsnhext.init.CropsNHExtItems;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.util.GTRecipe;
import gregtech.api.util.GTUtility;

final class ShallowChemicalCouplingRecipes {

    private static final int NAQUADAH_ALLOY_HEAT = 8000;
    private static final int AWAKENED_DRACONIUM_HEAT = 10800;
    private static final int DUST_EUT = 30720;

    private ShallowChemicalCouplingRecipes() {}

    static void register() {
        RecipeMap<?> map = RecipeMap.ALL_RECIPE_MAPS.get("gtnl.recipe.shallow_chemical_coupling");
        Item neutronium = CropsNHExtItems.flowerNeutronium;
        Item cosmicNeutronium = CropsNHExtItems.flowerCosmicNeutronium;
        Item infinityCatalyst = CropsNHExtItems.flowerInfinityCatalyst;
        Item draconium = CropsNHExtItems.flowerDraconium;
        Item awakenedDraconium = CropsNHExtItems.flowerAwakenedDraconium;

        addMolten(map, neutronium, Materials.Neutronium, 122880, NAQUADAH_ALLOY_HEAT);
        addMolten(map, cosmicNeutronium, Materials.CosmicNeutronium, 1966080, AWAKENED_DRACONIUM_HEAT);

        addBoostedDust(map, infinityCatalyst, CropsNHItemList.spaceFlower.get(1), Materials.InfinityCatalyst, 10, DUST_EUT);
        addBoostedDust(map, draconium, new ItemStack(Blocks.dragon_egg, 0), Materials.Draconium, 5, DUST_EUT);
        Item dragonHeart = GameRegistry.findItem("DraconicEvolution", "dragonHeart");
        if (dragonHeart != null) {
            addBoostedDust(map, awakenedDraconium, new ItemStack(dragonHeart, 0), Materials.DraconiumAwakened, 5, 122880);
        }

        addDust(map, neutronium, Materials.Neutronium, 10, 24);
        addDust(map, cosmicNeutronium, Materials.CosmicNeutronium, 10, 24);
        addDust(map, infinityCatalyst, Materials.InfinityCatalyst, 10, 1);
        addDust(map, draconium, Materials.Draconium, 5, 1);
        addDust(map, awakenedDraconium, Materials.DraconiumAwakened, 5, 1);
        addDust(map, CropsNHExtItems.flowerBedrockium, Materials.Bedrockium, 5);
    }

    private static void addMolten(RecipeMap<?> map, Item flower, Materials material, int eut, int heat) {
        GTValues.RA.stdBuilder()
            .itemInputs(new ItemStack(flower, 4))
            .circuit(24)
            .fluidOutputs(material.getMolten(1728))
            .duration(10 * SECONDS)
            .eut(eut)
            .metadata(COIL_HEAT, heat)
            .addTo(map);
    }

    private static void addBoostedDust(RecipeMap<?> map, Item flower, ItemStack extraInput, Materials material,
        int seconds, int eut) {
        GTValues.RA.stdBuilder()
            .itemInputs(new ItemStack(flower, 4), extraInput)
            .circuit(1)
            .itemOutputs(material.getDust(48))
            .duration(seconds * SECONDS)
            .eut(eut)
            .metadata(COIL_HEAT, NAQUADAH_ALLOY_HEAT)
            .addTo(map);
    }

    private static void addDust(RecipeMap<?> map, Item flower, Materials material, int seconds, int... alternateCircuits) {
        map.add(new FlowerDustRecipe(flower, material, seconds, alternateCircuits));
    }

    // GregTech accepts extra inputs, including when it retries a cached recipe.
    // Leave the flowers for the selected circuit recipe in both lookup and parallel calculation.
    private static final class FlowerDustRecipe extends GTRecipe {

        private final int[] alternateCircuits;

        FlowerDustRecipe(Item flower, Materials material, int seconds, int[] alternateCircuits) {
            super(false, new ItemStack[] { new ItemStack(flower, 4) }, new ItemStack[] { material.getDust(12) },
                null, null, null, null, null, null, null, seconds * SECONDS, DUST_EUT, NAQUADAH_ALLOY_HEAT);
            this.alternateCircuits = alternateCircuits;
        }

        @Override
        public double maxParallelCalculatedByInputs(int maxParallel, FluidStack[] fluids, ItemStack... items) {
            for (ItemStack item : items) {
                if (GTUtility.isAnyIntegratedCircuit(item)) {
                    for (int circuit : alternateCircuits) {
                        if (item.getItemDamage() == circuit) return 0;
                    }
                }
            }
            return super.maxParallelCalculatedByInputs(maxParallel, fluids, items);
        }
    }
}
