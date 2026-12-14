package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzbk {
    private static volatile boolean zzft = true;

    private zzbk() {
    }

    public static long zza(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    public static zzbk zza(byte[] bArr, int i2, int i3, boolean z2) {
        zzbm zzbmVar = new zzbm();
        try {
            if (i3 < 0) {
                throw new zzco("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i3 > Integer.MAX_VALUE) {
                throw zzco.zzbl();
            }
            int i4 = zzbmVar.zzfv + i3;
            if (i4 > i3) {
                zzbmVar.zzfv = i4 - i3;
                return zzbmVar;
            }
            zzbmVar.zzfv = 0;
            return zzbmVar;
        } catch (zzco e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int zzm(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }
}
