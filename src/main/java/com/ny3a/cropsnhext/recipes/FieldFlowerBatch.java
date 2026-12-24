package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.KNOWLEDGE;
import static com.ny3a.cropsnhext.crops.CropType.MANYULLYN;
import static com.ny3a.cropsnhext.crops.CropType.MYSTIC_ESSENCE;
import static com.ny3a.cropsnhext.crops.CropType.PRISMATIC;
import static gregtech.api.enums.Mods.ModIDs.BOTANIA;
import static gregtech.api.enums.Mods.ModIDs.MAGIC_BEES;
import static gregtech.api.enums.Mods.ModIDs.TINKER_CONSTRUCT;

import com.ny3a.cropsnhext.crops.CropType;

/** One LV batch per flower, with consecutive metadata for circuit-selected products. */
enum FieldFlowerBatch {

    PETALS(PRISMATIC, BOTANIA, "petal", 0, 16, 8, 0),
    LORE_FRAGMENT(KNOWLEDGE, MAGIC_BEES, "miscResources", 0, 1, 1, 1_000),
    ELEMENTAL_DUST(MYSTIC_ESSENCE, MAGIC_BEES, "miscResources", 18, 6, 8, 0),
    MANYULLYN_NUGGETS(MANYULLYN, TINKER_CONSTRUCT, "materials", 30, 1, 9, 0);

    final CropType crop;
    final String modId;
    final String itemName;
    final int variants;
    final int amount;
    final int waterLitres;
    private final int firstMeta;

    FieldFlowerBatch(CropType crop, String modId, String itemName, int firstMeta, int variants, int amount,
        int waterLitres) {
        this.crop = crop;
        this.modId = modId;
        this.itemName = itemName;
        this.firstMeta = firstMeta;
        this.variants = variants;
        this.amount = amount;
        this.waterLitres = waterLitres;
    }

    int metadata(int variant) {
        return firstMeta + variant;
    }

    int circuit(int variant) {
        return variants == 1 ? FlowerRecipe.NO_CIRCUIT : variant + 1;
    }
}
