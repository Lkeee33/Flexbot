package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public enum zzeb {
    SMALL(10),
    MEDIUM(20),
    LARGE(50),
    FULL(-1),
    NONE(0);

    private final int zzg;

    zzeb(int i2) {
        this.zzg = i2;
    }

    public final int zza() {
        return this.zzg;
    }
}
