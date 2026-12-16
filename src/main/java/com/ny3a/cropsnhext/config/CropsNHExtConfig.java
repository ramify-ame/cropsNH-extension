package com.ny3a.cropsnhext.config;

import java.io.File;
import java.util.EnumMap;

import net.minecraftforge.common.config.Configuration;

import com.ny3a.cropsnhext.crops.CropType;

/** Reads the growth settings once before crop registration. */
public final class CropsNHExtConfig {

    private static final String GROWTH_CATEGORY = "debug";
    private static final EnumMap<CropType, Integer> GROWTH = new EnumMap<>(CropType.class);

    private CropsNHExtConfig() {}

    public static void load(File file) {
        Configuration config = new Configuration(file);
        config.setCategoryComment(
            GROWTH_CATEGORY,
            "Growth points (tick duration) for each custom crop. Higher = slower growth.");
        for (CropType crop : CropType.values()) {
            int duration = config.get(GROWTH_CATEGORY, crop.id, crop.defaultGrowth)
                .getInt();
            GROWTH.put(crop, duration);
        }
        if (config.hasChanged()) {
            config.save();
        }
    }

    public static int getGrowthDuration(CropType crop) {
        return GROWTH.get(crop);
    }
}
