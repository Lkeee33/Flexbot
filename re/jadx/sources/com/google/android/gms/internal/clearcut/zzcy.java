package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzcy {
    private static final zzcy zzlt;
    private static final zzcy zzlu;

    static {
        int i2 = 0;
        zzlt = new zzda(i2);
        zzlu = new zzdb(i2);
    }

    private zzcy() {
    }

    public /* synthetic */ zzcy(int i2) {
        this();
    }

    public static zzcy zzbv() {
        return zzlt;
    }

    public static zzcy zzbw() {
        return zzlu;
    }

    public abstract void zza(long j2, Object obj);

    public abstract void zza(long j2, Object obj, Object obj2);
}
