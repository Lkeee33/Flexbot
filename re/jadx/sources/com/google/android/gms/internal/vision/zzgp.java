package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzgp {
    private static final zzgp zzyn;
    private static final zzgp zzyo;

    static {
        int i2 = 0;
        zzyn = new zzgr(i2);
        zzyo = new zzgs(i2);
    }

    private zzgp() {
    }

    public /* synthetic */ zzgp(int i2) {
        this();
    }

    public static zzgp zzfv() {
        return zzyn;
    }

    public static zzgp zzfw() {
        return zzyo;
    }

    public abstract List zza(long j2, Object obj);

    public abstract void zza(long j2, Object obj, Object obj2);

    public abstract void zzb(long j2, Object obj);
}
