package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgs extends zzgp {
    private zzgs() {
        super(0);
    }

    public /* synthetic */ zzgs(int i2) {
        this();
    }

    private static <E> zzge<E> zzd(Object obj, long j2) {
        return (zzge) zziu.zzp(obj, j2);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    public final List zza(long j2, Object obj) {
        zzge zzgeVarZzd = zzd(obj, j2);
        if (zzgeVarZzd.zzch()) {
            return zzgeVarZzd;
        }
        int size = zzgeVarZzd.size();
        zzge zzgeVarZzah = zzgeVarZzd.zzah(size == 0 ? 10 : size << 1);
        zziu.zza(obj, j2, zzgeVarZzah);
        return zzgeVarZzah;
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    public final void zza(long j2, Object obj, Object obj2) {
        zzge zzgeVarZzd = zzd(obj, j2);
        zzge zzgeVarZzd2 = zzd(obj2, j2);
        int size = zzgeVarZzd.size();
        int size2 = zzgeVarZzd2.size();
        if (size > 0 && size2 > 0) {
            if (!zzgeVarZzd.zzch()) {
                zzgeVarZzd = zzgeVarZzd.zzah(size2 + size);
            }
            zzgeVarZzd.addAll(zzgeVarZzd2);
        }
        if (size > 0) {
            zzgeVarZzd2 = zzgeVarZzd;
        }
        zziu.zza(obj, j2, zzgeVarZzd2);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    public final void zzb(long j2, Object obj) {
        zzd(obj, j2).zzci();
    }
}
