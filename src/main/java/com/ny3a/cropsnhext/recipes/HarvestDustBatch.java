package com.ny3a.cropsnhext.recipes;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;

/** Each harvest lists its dusts in circuit order, leaving circuits 1 to 4 to CropsNH. */
enum HarvestDustBatch {

    COPPON(CropsNHItemList.copponFiber, HarvestDust.COPPER, HarvestDust.TETRAHEDRITE, HarvestDust.CHALCOPYRITE,
        HarvestDust.MALACHITE, HarvestDust.PYRITE, HarvestDust.STIBNITE),
    GALVANIA(CropsNHItemList.galvaniaLeaf, HarvestDust.ZINC, HarvestDust.SPHALERITE, HarvestDust.SULFUR),
    MICADIA(CropsNHItemList.micadiaFlower, HarvestDust.MICA),
    NICKELBACK(CropsNHItemList.nickelbackLeaf, HarvestDust.NICKEL, HarvestDust.GARNIERITE, HarvestDust.PENTLANDITE,
        HarvestDust.COBALTITE, HarvestDust.WULFENITE, HarvestDust.POWELLITE),
    PYROLUSIUM(CropsNHItemList.pyrolusiumLeaf, HarvestDust.MANGANESE, HarvestDust.GROSSULAR, HarvestDust.SPESSARTINE,
        HarvestDust.PYROLUSITE, HarvestDust.TANTALITE),
    REACTORIA_LEAF(CropsNHItemList.reactoriaLeaf, HarvestDust.PITCHBLENDE),
    TINE(CropsNHItemList.tineTwig, HarvestDust.TIN, HarvestDust.CASSITERITE, HarvestDust.CASSITERITE_SAND),
    PLUMBILIA(CropsNHItemList.plumbiliaLeaf, HarvestDust.LEAD, HarvestDust.GALENA),
    FERROFERN(CropsNHItemList.ferrofernLeaf, HarvestDust.IRON, HarvestDust.MAGNETITE, HarvestDust.BROWN_LIMONITE,
        HarvestDust.YELLOW_LIMONITE, HarvestDust.VANADIUM_MAGNETITE, HarvestDust.BANDED_IRON, HarvestDust.PYRITE,
        HarvestDust.METEORIC_IRON, HarvestDust.BASALTIC_MINERAL_SAND, HarvestDust.GRANITIC_MINERAL_SAND),
    ARGENTIA(CropsNHItemList.argentiaLeaf, HarvestDust.SILVER, HarvestDust.GALENA),
    AURONIA(CropsNHItemList.auroniaLeaf, HarvestDust.GOLD, HarvestDust.MAGNETITE),
    REACTORIA_STEM(CropsNHItemList.reactoriaStem, HarvestDust.URANIUM_238, HarvestDust.URANIUM_235,
        HarvestDust.PITCHBLENDE, HarvestDust.URANINITE),
    BOBS_YER_UNCLE(CropsNHItemList.bobsYerUncleBerry, HarvestDust.EMERALD, HarvestDust.BERYLLIUM),
    THIOSULFINE(CropsNHItemList.thiosulfineFlower, HarvestDust.SULFUR),
    BAUXIA(CropsNHItemList.bauxiaLeaf, HarvestDust.ALUMINIUM, HarvestDust.BAUXITE),
    THUNDER(CropsNHItemList.thunderLeaf, HarvestDust.THORIUM, HarvestDust.THORIANITE),
    DIAREED(CropsNHItemList.diareed, HarvestDust.DIAMOND, HarvestDust.GRAPHITE, HarvestDust.COAL, HarvestDust.LIGNITE);

    static final int FIRST_CIRCUIT = 5;

    final CropsNHItemList harvest;
    private final HarvestDust[] outputs;

    HarvestDustBatch(CropsNHItemList harvest, HarvestDust... outputs) {
        this.harvest = harvest;
        this.outputs = outputs;
    }

    int lastCircuit() {
        return FIRST_CIRCUIT + outputs.length - 1;
    }

    HarvestDust output(int circuit) {
        return outputs[circuit - FIRST_CIRCUIT];
    }
}
