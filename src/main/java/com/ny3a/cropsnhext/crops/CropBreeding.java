package com.ny3a.cropsnhext.crops;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.requirements.breeding.MachineBreedingCatalystRequirement;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

/** Keeps machine costs separate from the sub-soil required for growing a crop. */
final class CropBreeding {

    private static final int BLOCK_COUNT = 64;
    private static final int KNOWLEDGE_FRAGMENT = 9;

    private CropBreeding() {}

    private static CropMutation cross(MineralCrop child, ICropCard first, ICropCard second) {
        CropMutation mutation = new CropMutation(child, first, second);
        return child.type.cultivation.requiresMachine() ? mutation.machineOnly() : mutation;
    }

    /** The breeder inherits one sub-soil block and consumes an extra fragment for Knowledge. */
    static void withSubSoil(MineralCrop child, ICropCard first, ICropCard second) {
        if (child.type == CropType.KNOWLEDGE) {
            ItemStack fragment = new ItemStack(
                GameRegistry.findItem(Mods.ModIDs.THAUMCRAFT, "ItemResource"),
                1,
                KNOWLEDGE_FRAGMENT);
            withSubSoilAndSample(child, first, second, fragment);
            return;
        }
        cross(child, first, second).register();
    }

    /** The sample and the inherited sub-soil occupy separate breeder inputs. */
    static void withSubSoilAndSample(MineralCrop child, ICropCard first, ICropCard second, ItemStack sample) {
        cross(child, first, second).addRequirement(new MachineBreedingCatalystRequirement().addItem(sample))
            .register();
    }

    /** Uses a specific stack in place of the inherited breeder input, leaving the crop card intact. */
    static void withSubSoilReplacement(MineralCrop child, ICropCard first, ICropCard second, ItemStack replacement) {
        replaceSubSoil(cross(child, first, second), new MachineBreedingCatalystRequirement().addItem(replacement));
    }

    static void withMaterial(MineralCrop child, ICropCard first, ICropCard second) {
        String oreName = "block" + child.type.material().mName;
        replaceSubSoil(
            cross(child, first, second),
            new MachineBreedingCatalystRequirement().addOreDict(oreName, BLOCK_COUNT));
    }

    static void withBlock(MineralCrop child, ICropCard first, ICropCard second, Block block, int meta) {
        ItemStack stack = new ItemStack(block, BLOCK_COUNT, meta);
        withSubSoilReplacement(child, first, second, stack);
    }

    private static void replaceSubSoil(CropMutation mutation, MachineBreedingCatalystRequirement cost) {
        mutation.removeExistingSubSoilRequirements()
            .addRequirement(cost)
            .register();
    }
}
