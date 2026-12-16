package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.init.CropsNHExtItems.flowers;

import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;
import com.ny3a.cropsnhext.crops.CropType;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.util.GTRecipeBuilder;

/** One circuit selection. Each machine receives fresh inputs and outputs. */
final class FlowerRecipe {

    static final int FLOWERS_PER_BATCH = 4;
    static final int NO_CIRCUIT = 0;
    private static final int NOT_CONSUMED = 0;

    enum Process {
        DUST,
        MOLTEN,
        SPACE_FLOWER_BOOST,
        DRAGON_EGG_BOOST,
        DRAGON_HEART_BOOST
    }

    final CropType crop;
    final Process process;
    final int circuit;

    FlowerRecipe(CropType crop, Process process, int circuit) {
        this.crop = crop;
        this.process = process;
        this.circuit = circuit;
    }

    boolean boosted() {
        return process != Process.DUST && process != Process.MOLTEN;
    }

    GTRecipeBuilder builder(Item dragonHeart, int amount) {
        GTRecipeBuilder builder = GTValues.RA.stdBuilder()
            .itemInputs(inputs(dragonHeart));
        if (circuit != NO_CIRCUIT) {
            builder.circuit(circuit);
        }

        Materials material = crop.material();
        if (process == Process.MOLTEN) {
            return builder.fluidOutputs(material.getMolten(amount));
        }
        return builder.itemOutputs(material.getDust(amount));
    }

    private ItemStack[] inputs(Item dragonHeart) {
        ItemStack batch = flowers(crop, FLOWERS_PER_BATCH);
        switch (process) {
            case SPACE_FLOWER_BOOST:
                return new ItemStack[] { batch, CropsNHItemList.spaceFlower.get(1) };
            case DRAGON_EGG_BOOST:
                return new ItemStack[] { batch, new ItemStack(Blocks.dragon_egg, NOT_CONSUMED) };
            case DRAGON_HEART_BOOST:
                return new ItemStack[] { batch, new ItemStack(dragonHeart, NOT_CONSUMED) };
            default:
                return new ItemStack[] { batch };
        }
    }
}
