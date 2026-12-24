package com.ny3a.cropsnhext.recipes;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Test;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;

public class HarvestDustRecipesTest {

    @Test
    public void allHarvestDustsUseTheirMatchingCropAndSharedBatchSettings() {
        assertEquals(1, HarvestDustRecipes.HARVEST_COUNT);
        assertEquals(3, HarvestDustRecipes.DUST_COUNT);
        assertEquals(5, HarvestDustRecipes.CIRCUIT);
        assertEquals(24, HarvestDustRecipes.DURATION_TICKS);

        assertEquals(11, HarvestDust.values().length);
        assertSame(CropsNHItemList.copponFiber, HarvestDust.COPPER.harvest);
        assertSame(CropsNHItemList.galvaniaLeaf, HarvestDust.ZINC.harvest);
        assertSame(CropsNHItemList.micadiaFlower, HarvestDust.MICA.harvest);
        assertSame(CropsNHItemList.nickelbackLeaf, HarvestDust.NICKEL.harvest);
        assertSame(CropsNHItemList.pyrolusiumLeaf, HarvestDust.MANGANESE.harvest);
        assertSame(CropsNHItemList.reactoriaLeaf, HarvestDust.PITCHBLENDE.harvest);
        assertSame(CropsNHItemList.tineTwig, HarvestDust.TIN.harvest);
        assertSame(CropsNHItemList.plumbiliaLeaf, HarvestDust.LEAD.harvest);
        assertSame(CropsNHItemList.ferrofernLeaf, HarvestDust.IRON.harvest);
        assertSame(CropsNHItemList.argentiaLeaf, HarvestDust.SILVER.harvest);
        assertSame(CropsNHItemList.auroniaLeaf, HarvestDust.GOLD.harvest);
    }
}
