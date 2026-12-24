package com.ny3a.cropsnhext.crops;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.requirements.breeding.MachineBreedingCatalystRequirement;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

/** Registers single sub-soil crosses and the original bulk breeding recipes. */
final class CropBreeding {

    private static final int BLOCK_COUNT = 64;
    private static final int KNOWLEDGE_FRAGMENT = 9;

    private CropBreeding() {}

    /** The breeder consumes one sub-soil block and any additional machine catalyst. */
    static void withSubSoil(MineralCrop child, ICropCard first, ICropCard second) {
        CropMutation mutation = new CropMutation(child, first, second);
        if (child.type.cultivation == CropType.Cultivation.INDUSTRIAL) {
            mutation.machineOnly();
        }
        if (child.type == CropType.KNOWLEDGE) {
            ItemStack fragment = new ItemStack(
                GameRegistry.findItem(Mods.ModIDs.THAUMCRAFT, "ItemResource"),
                1,
                KNOWLEDGE_FRAGMENT);
            mutation.addRequirement(new MachineBreedingCatalystRequirement().addItem(fragment));
        }
        mutation.register();
    }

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
