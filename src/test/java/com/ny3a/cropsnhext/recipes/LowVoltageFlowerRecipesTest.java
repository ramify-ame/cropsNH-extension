package com.ny3a.cropsnhext.recipes;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.util.Arrays;

import org.junit.Test;

import com.ny3a.cropsnhext.crops.CropType;
import com.ny3a.cropsnhext.integration.ForestryProduct;

public class LowVoltageFlowerRecipesTest {

    @Test
    public void allLowVoltageBatchesKeepTheirOutputsWaterAndCircuitSelections() {
        FieldFlowerBatch[] batches = FieldFlowerBatch.values();
        assertEquals(4, batches.length);
        assertEquals(
            24,
            Arrays.stream(batches)
                .mapToInt(batch -> batch.variants)
                .sum());
        assertEquals(4, FlowerBatch.FLOWERS_PER_BATCH);
        assertBatch(batches[0], CropType.PRISMATIC, "Botania:petal", 0, 16, 8, 0);
        assertBatch(batches[1], CropType.KNOWLEDGE, "MagicBees:miscResources", 0, 1, 1, 1_000);
        assertBatch(batches[2], CropType.MYSTIC_ESSENCE, "MagicBees:miscResources", 18, 6, 8, 0);
        assertBatch(batches[3], CropType.MANYULLYN, "TConstruct:materials", 30, 1, 9, 0);

        ApiaryFlowerBatch[] apiary = ApiaryFlowerBatch.values();
        assertEquals(0, ForestryProduct.NORMAL_META);
        assertArrayEquals(
            new CropType[] { CropType.HONEY, CropType.BEESWAX, CropType.POLLEN, CropType.PROPOLIS,
                CropType.ROYAL_JELLY },
            Arrays.stream(apiary)
                .map(batch -> batch.crop)
                .toArray());
        assertArrayEquals(
            new String[] { "honeyDrop", "beeswax", "pollen", "propolis", "royalJelly" },
            Arrays.stream(apiary)
                .map(batch -> batch.crop.apiaryProduct.itemName)
                .toArray());
        assertArrayEquals(
            new int[] { 2, 4, 2, 2, 1 },
            Arrays.stream(apiary)
                .mapToInt(batch -> batch.amount)
                .toArray());
        assertArrayEquals(
            new int[] { 0, 0, 0, 0, 250 },
            Arrays.stream(apiary)
                .mapToInt(batch -> batch.waterLitres)
                .toArray());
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
