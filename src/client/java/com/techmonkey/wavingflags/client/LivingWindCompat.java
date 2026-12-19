package com.techmonkey.wavingflags.client;

import com.macatmovie.livingwind.api.ClientWindApi;

/** The only class that touches Living Wind. Loaded only when FlagWind found the mod installed. */
final class LivingWindCompat {
    private LivingWindCompat() {
    }

    static boolean sample(double x, double y, double z, float[] out) {
        if (!ClientWindApi.hasWindState()) return false;
        out[0] = ClientWindApi.windXAt(x, y, z);
        out[1] = ClientWindApi.windZAt(x, y, z);
        out[2] = ClientWindApi.strengthAt(x, y, z);
        return true;
    }
}
