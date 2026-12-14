package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public enum zzcz$zzc$zzb implements zzgb {
    REASON_UNKNOWN(0),
    REASON_MISSING(1),
    REASON_UPGRADE(2),
    REASON_INVALID(3);

    private static final zzgc<zzcz$zzc$zzb> zzdv = new zzgc<zzcz$zzc$zzb>() { // from class: com.google.android.gms.internal.vision.zzdb
        @Override // com.google.android.gms.internal.vision.zzgc
        public final /* synthetic */ zzgb zzf(int i2) {
            return zzcz$zzc$zzb.zzs(i2);
        }
    };
    private final int value;

    zzcz$zzc$zzb(int i2) {
        this.value = i2;
    }

    public static zzgd zzah() {
        return zzdc.zzhl;
    }

    public static zzcz$zzc$zzb zzs(int i2) {
        if (i2 == 0) {
            return REASON_UNKNOWN;
        }
        if (i2 == 1) {
            return REASON_MISSING;
        }
        if (i2 == 2) {
            return REASON_UPGRADE;
        }
        if (i2 != 3) {
            return null;
        }
        return REASON_INVALID;
    }

    @Override // com.google.android.gms.internal.vision.zzgb
    public final int zzr() {
        return this.value;
    }
}
