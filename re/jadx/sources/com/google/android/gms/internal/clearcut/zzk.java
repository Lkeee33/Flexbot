package com.google.android.gms.internal.clearcut;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes8.dex */
public final class zzk {
    private static int zza(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    private static long zza(long j2, long j3, long j4) {
        long j5 = (j2 ^ j3) * j4;
        long j6 = ((j5 ^ (j5 >>> 47)) ^ j3) * j4;
        return (j6 ^ (j6 >>> 47)) * j4;
    }

    public static long zza(byte[] bArr) {
        byte[] bArr2 = bArr;
        int length = bArr2.length;
        if (length < 0 || length > bArr2.length) {
            throw new IndexOutOfBoundsException(zzbe$$ExternalSyntheticOutline0.m(67, length, "Out of bound index with offput: 0 and length: "));
        }
        char c2 = '/';
        char c3 = 0;
        if (length <= 32) {
            if (length > 16) {
                long j2 = ((long) (length << 1)) - 7286425919675154353L;
                long jZzb = zzb(bArr2, 0) * (-5435081209227447693L);
                long jZzb2 = zzb(bArr2, 8);
                long jZzb3 = zzb(bArr2, length - 8) * j2;
                return zza(Long.rotateRight(jZzb3, 30) + Long.rotateRight(jZzb + jZzb2, 43) + (zzb(bArr2, length - 16) * (-7286425919675154353L)), Long.rotateRight(jZzb2 - 7286425919675154353L, 18) + jZzb + jZzb3, j2);
            }
            if (length >= 8) {
                long j3 = ((long) (length << 1)) - 7286425919675154353L;
                long jZzb4 = zzb(bArr2, 0) - 7286425919675154353L;
                long jZzb5 = zzb(bArr2, length - 8);
                return zza((Long.rotateRight(jZzb5, 37) * j3) + jZzb4, (Long.rotateRight(jZzb4, 25) + jZzb5) * j3, j3);
            }
            if (length >= 4) {
                return zza(((long) length) + ((((long) zza(bArr2, 0)) & 4294967295L) << 3), ((long) zza(bArr2, length - 4)) & 4294967295L, ((long) (length << 1)) - 7286425919675154353L);
            }
            if (length <= 0) {
                return -7286425919675154353L;
            }
            long j4 = (((long) (length + ((bArr2[length - 1] & 255) << 2))) * (-4348849565147123417L)) ^ (((long) ((bArr2[0] & 255) + ((bArr2[length >> 1] & 255) << 8))) * (-7286425919675154353L));
            return (j4 ^ (j4 >>> 47)) * (-7286425919675154353L);
        }
        char c4 = '@';
        if (length <= 64) {
            long j5 = ((long) (length << 1)) - 7286425919675154353L;
            long jZzb6 = zzb(bArr2, 0) * (-7286425919675154353L);
            long jZzb7 = zzb(bArr2, 8);
            long jZzb8 = zzb(bArr2, length - 8) * j5;
            long jRotateRight = Long.rotateRight(jZzb8, 30) + Long.rotateRight(jZzb6 + jZzb7, 43) + (zzb(bArr2, length - 16) * (-7286425919675154353L));
            long jZza = zza(jRotateRight, Long.rotateRight(jZzb7 - 7286425919675154353L, 18) + jZzb6 + jZzb8, j5);
            long jZzb9 = zzb(bArr2, 16) * j5;
            long jZzb10 = zzb(bArr2, 24);
            long jZzb11 = (jRotateRight + zzb(bArr2, length - 32)) * j5;
            return zza(Long.rotateRight(jZzb11, 30) + Long.rotateRight(jZzb9 + jZzb10, 43) + ((jZza + zzb(bArr2, length - 24)) * j5), Long.rotateRight(jZzb10 + jZzb6, 18) + jZzb9 + jZzb11, j5);
        }
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jZzb12 = zzb(bArr2, 0) + 95310865018149119L;
        int i2 = length - 1;
        int i3 = (i2 / 64) << 6;
        int i4 = i2 & 63;
        int i5 = i3 + i4;
        int i6 = i5 - 63;
        long j6 = 2480279821605975764L;
        long j7 = 1390051526045402406L;
        int i7 = i4;
        int i8 = 0;
        while (true) {
            char c5 = c3;
            long jRotateRight2 = Long.rotateRight(jZzb12 + j6 + jArr[c3] + zzb(bArr2, i8 + 8), 37) * (-5435081209227447693L);
            long jRotateRight3 = Long.rotateRight(j6 + jArr[1] + zzb(bArr2, i8 + 48), 42) * (-5435081209227447693L);
            long j8 = jRotateRight2 ^ jArr2[1];
            char c6 = c4;
            long jZzb13 = jArr[c5] + zzb(bArr2, i8 + 40) + jRotateRight3;
            long jRotateRight4 = Long.rotateRight(j7 + jArr2[c5], 33) * (-5435081209227447693L);
            char c7 = c2;
            int i9 = i7;
            zza(bArr2, i8, jArr[1] * (-5435081209227447693L), j8 + jArr2[c5], jArr);
            int i10 = i8;
            long[] jArr3 = jArr;
            zza(bArr2, i10 + 32, jRotateRight4 + jArr2[1], jZzb13 + zzb(bArr2, i10 + 16), jArr2);
            i8 = i10 + 64;
            if (i8 == i3) {
                long j9 = ((j8 & 255) << 1) - 5435081209227447693L;
                long j10 = jArr2[c5] + ((long) i9);
                jArr2[c5] = j10;
                long j11 = jArr3[c5] + j10;
                jArr3[c5] = j11;
                jArr2[c5] = jArr2[c5] + j11;
                long jRotateRight5 = Long.rotateRight(jRotateRight4 + jZzb13 + jArr3[c5] + zzb(bArr2, i5 - 55), 37) * j9;
                long jRotateRight6 = Long.rotateRight(jZzb13 + jArr3[1] + zzb(bArr2, i5 - 15), 42) * j9;
                long j12 = jRotateRight5 ^ (jArr2[1] * 9);
                long jZzb14 = (jArr3[c5] * 9) + zzb(bArr2, i5 - 23) + jRotateRight6;
                long jRotateRight7 = Long.rotateRight(j8 + jArr2[c5], 33) * j9;
                zza(bArr2, i6, jArr3[1] * j9, jArr2[c5] + j12, jArr3);
                zza(bArr2, i5 - 31, jRotateRight7 + jArr2[1], zzb(bArr2, i5 - 47) + jZzb14, jArr2);
                return zza(OpenSSLProvider$$ExternalSyntheticOutline0.m(jZzb14 ^ (jZzb14 >>> c7), -4348849565147123417L, zza(jArr3[c5], jArr2[c5], j9), j12), zza(jArr3[1], jArr2[1], j9) + jRotateRight7, j9);
            }
            bArr2 = bArr;
            jZzb12 = jRotateRight4;
            jArr = jArr3;
            c3 = c5;
            j7 = j8;
            c4 = c6;
            j6 = jZzb13;
            i7 = i9;
            c2 = c7;
        }
    }

    private static void zza(byte[] bArr, int i2, long j2, long j3, long[] jArr) {
        long jZzb = zzb(bArr, i2);
        long jZzb2 = zzb(bArr, i2 + 8);
        long jZzb3 = zzb(bArr, i2 + 16);
        long jZzb4 = zzb(bArr, i2 + 24);
        long j4 = j2 + jZzb;
        long j5 = jZzb2 + j4 + jZzb3;
        long jRotateRight = Long.rotateRight(j5, 44) + Long.rotateRight(j3 + j4 + jZzb4, 21);
        jArr[0] = j5 + jZzb4;
        jArr[1] = jRotateRight + j4;
    }

    private static long zzb(byte[] bArr, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, 8);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong();
    }
}
