package com.google.android.gms.internal.mlkit_vision_face;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzbe {
    public static int zza(int i2) {
        return (i2 + 1) * (i2 < 32 ? 4 : 2);
    }

    public static int zzb(Object obj, Object obj2, int i2, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iZza = zzbf.zza(obj);
        int i3 = iZza & i2;
        int iZzc = zzc(obj3, i3);
        if (iZzc != 0) {
            int i4 = ~i2;
            int i5 = iZza & i4;
            int i6 = -1;
            while (true) {
                int i7 = iZzc - 1;
                int i8 = iArr[i7];
                if ((i8 & i4) != i5 || !zzx.zza(obj, objArr[i7]) || (objArr2 != null && !zzx.zza(obj2, objArr2[i7]))) {
                    int i9 = i8 & i2;
                    if (i9 == 0) {
                        break;
                    }
                    i6 = i7;
                    iZzc = i9;
                } else {
                    int i10 = i8 & i2;
                    if (i6 == -1) {
                        zze(obj3, i3, i10);
                        return i7;
                    }
                    iArr[i6] = (i10 & i2) | (iArr[i6] & i4);
                    return i7;
                }
            }
        }
        return -1;
    }

    public static int zzc(Object obj, int i2) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i2] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i2] : ((int[]) obj)[i2];
    }

    public static Object zzd(int i2) {
        if (i2 < 2 || i2 > 1073741824 || Integer.highestOneBit(i2) != i2) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i2 <= 256) {
            return new byte[i2];
        }
        return i2 <= 65536 ? new short[i2] : new int[i2];
    }

    public static void zze(Object obj, int i2, int i3) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i2] = (byte) i3;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i2] = (short) i3;
        } else {
            ((int[]) obj)[i2] = i3;
        }
    }
}
