package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.DRAGON_EGG_BOOST;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.DRAGON_HEART_BOOST;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.DUST;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.MOLTEN;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.SPACE_FLOWER_BOOST;
import static gregtech.api.enums.VoltageIndex.IV;
import static gregtech.api.enums.VoltageIndex.LuV;
import static gregtech.api.enums.VoltageIndex.UHV;
import static gregtech.api.enums.VoltageIndex.ZPM;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.util.List;
import java.util.function.ToIntFunction;

import org.junit.Test;

import com.ny3a.cropsnhext.crops.CropType;
import com.ny3a.cropsnhext.recipes.FlowerRecipe.Process;

public class FlowerProcessingRecipesTest {

    @Test
    public void bothMachinesKeepTheirCompleteProcessingTables() {
        List<FlowerRecipe> recipes = FlowerProcessingRecipes.recipes(true);
        ChemicalReactorRecipes reactor = new ChemicalReactorRecipes();
        ShallowChemicalCouplingRecipes coupling = new ShallowChemicalCouplingRecipes();

        assertEquals(4, FlowerRecipe.FLOWERS_PER_BATCH);
        assertArrayEquals(
            new CropType[] { NEUTRONIUM, NEUTRONIUM, COSMIC_NEUTRONIUM, COSMIC_NEUTRONIUM, INFINITY_CATALYST,
                INFINITY_CATALYST, DRACONIUM, DRACONIUM, AWAKENED_DRACONIUM, AWAKENED_DRACONIUM, BEDROCKIUM },
            recipes.stream()
                .map(recipe -> recipe.crop)
                .toArray());
        assertArrayEquals(
            new Process[] { DUST, MOLTEN, DUST, MOLTEN, DUST, SPACE_FLOWER_BOOST, DUST, DRAGON_EGG_BOOST, DUST,
                DRAGON_HEART_BOOST, DUST },
            recipes.stream()
                .map(recipe -> recipe.process)
                .toArray());
        assertArrayEquals(new int[] { 1, 24, 1, 24, 2, 1, 2, 1, 2, 1, 0 }, column(recipes, recipe -> recipe.circuit));

        assertArrayEquals(
            new int[] { 8, 1152, 8, 1152, 8, 32, 8, 32, 8, 32, 8 },
            column(recipes, reactor::outputAmount));
        assertArrayEquals(new int[] { 10, 10, 10, 10, 10, 5, 10, 5, 10, 5, 10 }, column(recipes, reactor::seconds));
        assertArrayEquals(
            new int[] { LuV, UHV, LuV, UHV, LuV, ZPM, IV, LuV, LuV, ZPM, IV },
            column(recipes, reactor::tier));
        assertArrayEquals(
            new int[] { 2000, 4000, 2000, 4000, 2000, 2000, 2000, 2000, 2000, 2000, 2000 },
            column(recipes, reactor::acidAmount));

        assertArrayEquals(
            new int[] { 12, 1728, 12, 1728, 12, 48, 12, 48, 12, 48, 12 },
            column(recipes, coupling::outputAmount));
        assertArrayEquals(new int[] { 10, 10, 10, 10, 10, 10, 5, 5, 5, 5, 5 }, column(recipes, coupling::seconds));
        assertArrayEquals(
            new int[] { LuV, ZPM, LuV, UHV, LuV, LuV, LuV, LuV, LuV, ZPM, LuV },
            column(recipes, coupling::tier));
        assertArrayEquals(
            new int[] { 8000, 8000, 8000, 10800, 8000, 8000, 8000, 8000, 8000, 8000, 8000 },
            column(recipes, coupling::heat));
    }

    @Test
    public void withoutDragonHeartBothMachinesKeepOnlyUnprogrammedAwakenedDust() {
        List<FlowerRecipe> recipes = FlowerProcessingRecipes.recipes(false);
        assertArrayEquals(
            new CropType[] { NEUTRONIUM, NEUTRONIUM, COSMIC_NEUTRONIUM, COSMIC_NEUTRONIUM, INFINITY_CATALYST,
                INFINITY_CATALYST, DRACONIUM, DRACONIUM, AWAKENED_DRACONIUM, BEDROCKIUM },
            recipes.stream()
                .map(recipe -> recipe.crop)
                .toArray());
        assertArrayEquals(
            new Process[] { DUST, MOLTEN, DUST, MOLTEN, DUST, SPACE_FLOWER_BOOST, DUST, DRAGON_EGG_BOOST, DUST, DUST },
            recipes.stream()
                .map(recipe -> recipe.process)
                .toArray());
        assertArrayEquals(new int[] { 1, 24, 1, 24, 2, 1, 2, 1, 0, 0 }, column(recipes, recipe -> recipe.circuit));
    }

    private static int[] column(List<FlowerRecipe> recipes, ToIntFunction<FlowerRecipe> value) {
        return recipes.stream()
            .mapToInt(value)
            .toArray();
    }
}
