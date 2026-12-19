package com.techmonkey.wavingflags.client;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Optional wind from Living Wind. When neither Living Wind edition is installed (or it has no
 * wind data yet), {@link #sample} returns false and flags keep their normal fixed-direction wave.
 * This class never refers to Living Wind; only {@link LivingWindCompat} does, and that class is
 * only loaded when the mod is present.
 */
public final class FlagWind {
    private static final boolean INSTALLED = FabricLoader.getInstance().isModLoaded("livingwind")
            || FabricLoader.getInstance().isModLoaded("livingwind_client");
    private static boolean broken;

    private FlagWind() {
    }

    /**
     * Wind at a world position, written to {@code out} as {x, z, strength}. The x/z pair is the
     * direction the wind blows toward, already multiplied by strength.
     */
    public static boolean sample(double x, double y, double z, float[] out) {
        if (!INSTALLED || broken) return false;
        try {
            return LivingWindCompat.sample(x, y, z, out);
        } catch (LinkageError | RuntimeException e) {
            broken = true; // An incompatible Living Wind version: fall back to normal waving for this session.
            return false;
        }
    }
}
