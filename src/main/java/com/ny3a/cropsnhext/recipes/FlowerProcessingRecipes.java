package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.NO_CIRCUIT;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.DRAGON_EGG_BOOST;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.DRAGON_HEART_BOOST;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.DUST;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.MOLTEN;
import static com.ny3a.cropsnhext.recipes.FlowerRecipe.Process.SPACE_FLOWER_BOOST;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.Item;

import com.ny3a.cropsnhext.crops.CropType;

import gregtech.api.enums.GTValues;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.util.GTRecipeBuilder;

/** Shared flower inputs, circuit choices and yields. Each machine supplies its own operating conditions. */
abstract class FlowerProcessingRecipes {

    private static final int BOOST_MULTIPLIER = 4;

    private final int dustYield;

    FlowerProcessingRecipes(int dustYield) {
        this.dustYield = dustYield;
    }

    static List<FlowerRecipe> recipes(boolean hasDragonHeart) {
        List<FlowerRecipe> recipes = new ArrayList<>(11);
        addMoltenPair(recipes, NEUTRONIUM);
        addMoltenPair(recipes, COSMIC_NEUTRONIUM);
        addBoostedPair(recipes, INFINITY_CATALYST, SPACE_FLOWER_BOOST);
        addBoostedPair(recipes, DRACONIUM, DRAGON_EGG_BOOST);
        if (hasDragonHeart) {
            addBoostedPair(recipes, AWAKENED_DRACONIUM, DRAGON_HEART_BOOST);
        } else {
            recipes.add(new FlowerRecipe(AWAKENED_DRACONIUM, DUST, NO_CIRCUIT));
        }
        recipes.add(new FlowerRecipe(BEDROCKIUM, DUST, NO_CIRCUIT));
        return recipes;
    }

    private static void addMoltenPair(List<FlowerRecipe> recipes, CropType crop) {
        recipes.add(new FlowerRecipe(crop, DUST, 1));
        recipes.add(new FlowerRecipe(crop, MOLTEN, 24));
    }

    private static void addBoostedPair(List<FlowerRecipe> recipes, CropType crop, FlowerRecipe.Process boost) {
        recipes.add(new FlowerRecipe(crop, DUST, 2));
        recipes.add(new FlowerRecipe(crop, boost, 1));
    }

    final int outputAmount(FlowerRecipe recipe) {
        if (recipe.process == MOLTEN) {
            return dustYield * INGOTS;
        }
        return recipe.boosted() ? dustYield * BOOST_MULTIPLIER : dustYield;
    }

    final void register(List<FlowerRecipe> recipes, Item dragonHeart) {
        RecipeMap<?> map = recipeMap();
        for (FlowerRecipe recipe : recipes) {
            GTRecipeBuilder builder = recipe.builder(dragonHeart, outputAmount(recipe))
                .duration(seconds(recipe) * SECONDS)
                .eut(GTValues.VP[tier(recipe)]);
            applyRequirements(builder, recipe);
            builder.addTo(map);
        }
    }

    abstract RecipeMap<?> recipeMap();

    abstract int seconds(FlowerRecipe recipe);

    abstract int tier(FlowerRecipe recipe);

    abstract void applyRequirements(GTRecipeBuilder builder, FlowerRecipe recipe);
}
