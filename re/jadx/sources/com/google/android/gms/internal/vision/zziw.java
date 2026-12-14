package com.google.android.gms.internal.vision;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class zziw {
    private static final zziy zzabt;

    static {
        zzabt = (zziu.zzhh() && zziu.zzhi() && !zzeg.zzck()) ? new zzjb() : new zziz();
    }

    public static int zza(CharSequence charSequence) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = 0;
        while (i3 < length && charSequence.charAt(i3) < 128) {
            i3++;
        }
        int i4 = length;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt >= 2048) {
                int length2 = charSequence.length();
                while (i3 < length2) {
                    char cCharAt2 = charSequence.charAt(i3);
                    if (cCharAt2 < 2048) {
                        i2 += (127 - cCharAt2) >>> 31;
                    } else {
                        i2 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i3) < 65536) {
                                throw new zzja(i3, length2);
                            }
                            i3++;
                        }
                    }
                    i3++;
                }
                i4 += i2;
                break;
            }
            i4 += (127 - cCharAt) >>> 31;
            i3++;
        }
        if (i4 >= length) {
            return i4;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(((long) i4) + 4294967296L);
        throw new IllegalArgumentException(sb.toString());
    }

    public static int zza(CharSequence charSequence, byte[] bArr, int i2, int i3) {
        return zzabt.zzb(charSequence, bArr, i2, i3);
    }

    public static void zza(CharSequence charSequence, ByteBuffer byteBuffer) {
        zziy zziyVar = zzabt;
        if (byteBuffer.hasArray()) {
            int iArrayOffset = byteBuffer.arrayOffset();
            byteBuffer.position(zza(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
        } else if (byteBuffer.isDirect()) {
            zziyVar.zzb(charSequence, byteBuffer);
        } else {
            zziy.zzc(charSequence, byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzbr(int i2) {
        if (i2 > -12) {
            return -1;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzc(int i2, int i3, int i4) {
        if (i2 > -12 || i3 > -65 || i4 > -65) {
            return -1;
        }
        return (i2 ^ (i3 << 8)) ^ (i4 << 16);
    }

    public static boolean zzg(byte[] bArr, int i2, int i3) {
        return zzabt.zzb(i2, i3, bArr) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzh(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2 - 1];
        int i4 = i3 - i2;
        if (i4 == 0) {
            return zzbr(b2);
        }
        if (i4 == 1) {
            return zzt(b2, bArr[i2]);
        }
        if (i4 == 2) {
            return zzc(b2, bArr[i2], bArr[i2 + 1]);
        }
        throw new AssertionError();
    }

    public static String zzi(byte[] bArr, int i2, int i3) throws zzgf {
        return zzabt.zzi(bArr, i2, i3);
    }

    public static boolean zzi(byte[] bArr) {
        return zzabt.zzb(0, bArr.length, bArr) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzt(int i2, int i3) {
        if (i2 > -12 || i3 > -65) {
            return -1;
        }
        return i2 ^ (i3 << 8);
    }
}
