package com.ny3a.cropsnhext.crops;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.requirements.breeding.MachineBreedingCatalystRequirement;

/** Machine crosses consume blocks in place of the growth sub-soil inherited by CropMutation. */
final class CropBreeding {

    private static final int BLOCK_COUNT = 64;

    private CropBreeding() {}

    static void withMaterial(MineralCrop child, ICropCard first, ICropCard second) {
        String oreName = "block" + child.type.material().mName;
        register(child, first, second, new MachineBreedingCatalystRequirement().addOreDict(oreName, BLOCK_COUNT));
    }

    static void withBlock(ICropCard child, ICropCard first, ICropCard second, Block block, int meta) {
        ItemStack stack = new ItemStack(block, BLOCK_COUNT, meta);
        register(child, first, second, new MachineBreedingCatalystRequirement().addItem(stack));
    }

    private static void register(ICropCard child, ICropCard first, ICropCard second,
        MachineBreedingCatalystRequirement cost) {
        new CropMutation(child, first, second).machineOnly()
            .removeExistingSubSoilRequirements()
            .addRequirement(cost)
            .register();
    }
}
