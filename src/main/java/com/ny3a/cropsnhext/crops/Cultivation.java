package com.ny3a.cropsnhext.crops;

/** Growth and mutation rules shared by crop cards and their crosses. */
enum Cultivation {

    BULK_BREEDING,
    FIELD,
    INDUSTRIAL;

    private static final float ABOVE_FULL_GROWTH = 2.0F;

    boolean requiresMachine() {
        return this != FIELD;
    }

    /** Industrial crops must exceed full growth to cross in the field but stay eligible for seed generation. */
    float crossingThreshold(float defaultThreshold) {
        return this == INDUSTRIAL ? ABOVE_FULL_GROWTH : defaultThreshold;
    }

    float breedingThreshold(float defaultThreshold) {
        return this == INDUSTRIAL ? -1.0F : defaultThreshold;
    }
}
