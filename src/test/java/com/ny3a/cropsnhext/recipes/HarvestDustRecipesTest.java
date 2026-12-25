package com.ny3a.cropsnhext.recipes;

import static org.junit.Assert.assertEquals;

import java.util.EnumMap;
import java.util.Map;
import java.util.StringJoiner;

import org.junit.Test;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;

public class HarvestDustRecipesTest {

    @Test
    public void allHarvestsKeepTheirBatchSettingsAndCircuitOrderedDusts() {
        assertEquals(1, HarvestDustRecipes.HARVEST_COUNT);
        assertEquals(3, HarvestDustRecipes.DUST_COUNT);
        assertEquals(5, HarvestDustBatch.FIRST_CIRCUIT);
        assertEquals(24, HarvestDustRecipes.DURATION_TICKS);

        Map<CropsNHItemList, String> rows = new EnumMap<>(CropsNHItemList.class);
        int recipes = 0;
        for (HarvestDustBatch batch : HarvestDustBatch.values()) {
            StringJoiner outputs = new StringJoiner(" ");
            for (int circuit = HarvestDustBatch.FIRST_CIRCUIT; circuit <= batch.lastCircuit(); circuit++) {
                outputs.add(
                    batch.output(circuit)
                        .name());
                recipes++;
            }
            rows.put(batch.harvest, outputs.toString());
        }

        assertEquals(17, rows.size());
        assertEquals(56, recipes);
        assertEquals(
            "COPPER TETRAHEDRITE CHALCOPYRITE MALACHITE PYRITE STIBNITE",
            rows.get(CropsNHItemList.copponFiber));
        assertEquals("ZINC SPHALERITE SULFUR", rows.get(CropsNHItemList.galvaniaLeaf));
        assertEquals("MICA", rows.get(CropsNHItemList.micadiaFlower));
        assertEquals(
            "NICKEL GARNIERITE PENTLANDITE COBALTITE WULFENITE POWELLITE",
            rows.get(CropsNHItemList.nickelbackLeaf));
        assertEquals("MANGANESE GROSSULAR SPESSARTINE PYROLUSITE TANTALITE", rows.get(CropsNHItemList.pyrolusiumLeaf));
        assertEquals("PITCHBLENDE", rows.get(CropsNHItemList.reactoriaLeaf));
        assertEquals("TIN CASSITERITE CASSITERITE_SAND", rows.get(CropsNHItemList.tineTwig));
        assertEquals("LEAD GALENA", rows.get(CropsNHItemList.plumbiliaLeaf));
        assertEquals(
            "IRON MAGNETITE BROWN_LIMONITE YELLOW_LIMONITE VANADIUM_MAGNETITE BANDED_IRON "
                + "PYRITE METEORIC_IRON BASALTIC_MINERAL_SAND GRANITIC_MINERAL_SAND",
            rows.get(CropsNHItemList.ferrofernLeaf));
        assertEquals("SILVER GALENA", rows.get(CropsNHItemList.argentiaLeaf));
        assertEquals("GOLD MAGNETITE", rows.get(CropsNHItemList.auroniaLeaf));
        assertEquals("URANIUM_238 URANIUM_235 PITCHBLENDE URANINITE", rows.get(CropsNHItemList.reactoriaStem));
        assertEquals("EMERALD BERYLLIUM", rows.get(CropsNHItemList.bobsYerUncleBerry));
        assertEquals("SULFUR", rows.get(CropsNHItemList.thiosulfineFlower));
        assertEquals("ALUMINIUM BAUXITE", rows.get(CropsNHItemList.bauxiaLeaf));
        assertEquals("THORIUM THORIANITE", rows.get(CropsNHItemList.thunderLeaf));
        assertEquals("DIAMOND GRAPHITE COAL LIGNITE", rows.get(CropsNHItemList.diareed));
    }
}
