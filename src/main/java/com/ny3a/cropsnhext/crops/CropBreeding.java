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

    private static CropMutation cross(MineralCrop child, ICropCard first, ICropCard second) {
        CropMutation mutation = new CropMutation(child, first, second);
        return child.type.cultivation.requiresMachine() ? mutation.machineOnly() : mutation;
    }

    /** The breeder inherits one sub-soil block and consumes an extra fragment for Knowledge. */
    static void withSubSoil(MineralCrop child, ICropCard first, ICropCard second) {
        CropMutation mutation = cross(child, first, second);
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
        registerBulk(
            cross(child, first, second),
            new MachineBreedingCatalystRequirement().addOreDict(oreName, BLOCK_COUNT));
    }

    static void withBlock(MineralCrop child, ICropCard first, ICropCard second, Block block, int meta) {
        ItemStack stack = new ItemStack(block, BLOCK_COUNT, meta);
        registerBulk(cross(child, first, second), new MachineBreedingCatalystRequirement().addItem(stack));
    }

    /** Bulk crosses replace the inherited block cost while leaving the crop's growth requirement intact. */
    private static void registerBulk(CropMutation mutation, MachineBreedingCatalystRequirement cost) {
        mutation.removeExistingSubSoilRequirements()
            .addRequirement(cost)
            .register();
    }
}
