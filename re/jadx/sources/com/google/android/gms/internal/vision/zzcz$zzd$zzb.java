package com.google.android.gms.internal.vision;

/* JADX INFO: loaded from: classes10.dex */
public enum zzcz$zzd$zzb implements zzgb {
    RESULT_UNKNOWN(0),
    RESULT_SUCCESS(1),
    RESULT_FAIL(2),
    RESULT_SKIPPED(3);

    private static final zzgc<zzcz$zzd$zzb> zzdv = new zzgc<zzcz$zzd$zzb>() { // from class: com.google.android.gms.internal.vision.zzdd
        @Override // com.google.android.gms.internal.vision.zzgc
        public final /* synthetic */ zzgb zzf(int i2) {
            return zzcz$zzd$zzb.zzt(i2);
        }
    };
    private final int value;

    zzcz$zzd$zzb(int i2) {
        this.value = i2;
    }

    public static zzgd zzah() {
        return zzde.zzhl;
    }

    public static zzcz$zzd$zzb zzt(int i2) {
        if (i2 == 0) {
            return RESULT_UNKNOWN;
        }
        if (i2 == 1) {
            return RESULT_SUCCESS;
        }
        if (i2 == 2) {
            return RESULT_FAIL;
        }
        if (i2 != 3) {
            return null;
        }
        return RESULT_SKIPPED;
    }

    @Override // com.google.android.gms.internal.vision.zzgb
    public final int zzr() {
        return this.value;
    }
}
