package com.ny3a.cropsnhext.recipes;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.ny3a.cropsnhext.crops.CropType;

public class LowVoltageFlowerRecipesTest {

    @Test
    public void allFieldFlowerBatchesKeepTheirOutputsWaterAndCircuitSelections() {
        FieldFlowerBatch[] batches = FieldFlowerBatch.values();
        assertEquals(4, batches.length);
        assertEquals(4, FlowerRecipe.FLOWERS_PER_BATCH);
        assertBatch(batches[0], CropType.PRISMATIC, "Botania:petal", 0, 16, 8, 0);
        assertBatch(batches[1], CropType.KNOWLEDGE, "MagicBees:miscResources", 0, 1, 1, 1_000);
        assertBatch(batches[2], CropType.MYSTIC_ESSENCE, "MagicBees:miscResources", 18, 6, 8, 0);
        assertBatch(batches[3], CropType.MANYULLYN, "TConstruct:materials", 30, 1, 9, 0);
    }

    private static void assertBatch(FieldFlowerBatch batch, CropType crop, String item, int firstMeta, int variants,
        int amount, int waterLitres) {
        assertEquals(crop, batch.crop);
        assertEquals(item, batch.modId + ":" + batch.itemName);
        assertEquals(variants, batch.variants);
        assertEquals(amount, batch.amount);
        assertEquals(waterLitres, batch.waterLitres);
        for (int index = 0; index < variants; index++) {
            assertEquals(firstMeta + index, batch.metadata(index));
            assertEquals(variants == 1 ? 0 : index + 1, batch.circuit(index));
        }
    }
}
