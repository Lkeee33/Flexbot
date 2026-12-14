package org.bouncycastle.pqc.crypto.snova;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes21.dex */
class MapGroup2 {
    public final byte[][][][] f11;
    public final byte[][][][] f12;
    public final byte[][][][] f21;

    public MapGroup2(SnovaParameters snovaParameters) {
        int m2 = snovaParameters.getM();
        int v2 = snovaParameters.getV();
        int o2 = snovaParameters.getO();
        int lsq = snovaParameters.getLsq();
        Class cls = Byte.TYPE;
        this.f11 = (byte[][][][]) Array.newInstance((Class<?>) cls, m2, v2, v2, lsq);
        this.f12 = (byte[][][][]) Array.newInstance((Class<?>) cls, m2, v2, o2, lsq);
        this.f21 = (byte[][][][]) Array.newInstance((Class<?>) cls, m2, o2, v2, lsq);
    }
}
