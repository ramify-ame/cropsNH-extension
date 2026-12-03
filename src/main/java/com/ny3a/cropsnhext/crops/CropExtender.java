package com.ny3a.cropsnhext.crops;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;
import com.gtnewhorizon.cropsnh.farming.requirements.breeding.MachineBreedingCatalystRequirement;
import com.ny3a.cropsnhext.blocks.CropsNHExtBlocks;

import cpw.mods.fml.common.registry.GameRegistry;

/**
 * Registers all crops of this addon plus their deterministic breeding recipes.
 * Runs after the built-in parents and mutations exist, before machine recipes are generated.
 */
public class CropExtender {

    private static final int BREEDING_BLOCK_COUNT = 64;

    private CropExtender() {}

    public static void register() {
        ICropCard neutronium = register(new CropNeutronium());
        ICropCard cosmicNeutronium = register(new CropCosmicNeutronium());
        ICropCard infinityCatalyst = register(new CropInfinityCatalyst());
        ICropCard infinity = register(new CropInfinity());
        ICropCard draconium = register(new CropDraconium());
        ICropCard awakenedDraconium = register(new CropAwakenedDraconium());
        ICropCard bedrockium = register(new CropBedrockium());

        registerBreeding(neutronium, CropsNHCrops.Diareed, CropsNHCrops.Iridine, blocks("blockNeutronium"));
        registerBreeding(draconium, CropsNHCrops.Iridine, CropsNHCrops.Platina, blocks("blockDraconium"));
        registerBreeding(awakenedDraconium, draconium, CropsNHCrops.GodOfThunder, blocks("blockDraconiumAwakened"));
        registerBreeding(
            infinityCatalyst,
            cosmicNeutronium,
            neutronium,
            blocks(CropsNHExtBlocks.blockInfinityCatalyst, 0));

        Block avaritiaResource = GameRegistry.findBlock("Avaritia", "Resource_Block");
        if (avaritiaResource != null) {
            registerBreeding(cosmicNeutronium, neutronium, CropsNHCrops.Stargatium, blocks(avaritiaResource, 0));
            registerBreeding(infinity, cosmicNeutronium, infinityCatalyst, blocks(avaritiaResource, 1));
        }

        Block bedrockiumBlock = GameRegistry.findBlock("ExtraUtilities", "block_bedrockium");
        if (bedrockiumBlock != null) {
            registerBreeding(bedrockium, CropsNHCrops.Diareed, CropsNHCrops.StoneLily, blocks(bedrockiumBlock, 0));
        }
    }

    private static MachineBreedingCatalystRequirement blocks(String oreDict) {
        return new MachineBreedingCatalystRequirement().addOreDict(oreDict, BREEDING_BLOCK_COUNT);
    }

    private static MachineBreedingCatalystRequirement blocks(Block block, int meta) {
        return new MachineBreedingCatalystRequirement().addItem(new ItemStack(block, BREEDING_BLOCK_COUNT, meta));
    }

    private static void registerBreeding(ICropCard output, ICropCard parent1, ICropCard parent2,
        MachineBreedingCatalystRequirement blockCost) {
        new CropMutation(output, parent1, parent2).machineOnly()
            .removeExistingSubSoilRequirements()
            .addRequirement(blockCost)
            .register();
    }

    private static ICropCard register(ICropCard crop) {
        CropRegistry.instance.register(crop);
        return crop;
    }
}
