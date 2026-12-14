package com.google.android.gms.internal.clearcut;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: classes8.dex */
public final class zzfs {
    public final ByteBuffer zzgd;

    public zzfs(byte[] bArr, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i2);
        this.zzgd = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    private static int zza(CharSequence charSequence) {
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
                                throw new IllegalArgumentException(zzbe$$ExternalSyntheticOutline0.m(39, i3, "Unpaired surrogate at index "));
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

    public static int zzb(int i2, zzfz zzfzVar) {
        int iZzr = zzr(i2);
        int iZzen = zzfzVar.zzen();
        zzfzVar.zzrs = iZzen;
        return zzz(iZzen) + iZzen + iZzr;
    }

    public static int zzb(int i2, String str) {
        return zzh(str) + zzr(i2);
    }

    public static int zzb(int i2, byte[] bArr) {
        return zzh(bArr) + zzr(i2);
    }

    public static int zzd(int i2, long j2) {
        return zzo(j2) + zzr(i2);
    }

    private static void zzd(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i2;
        char cCharAt;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        char c2 = 57343;
        int i3 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i3 < length) {
                char cCharAt2 = charSequence.charAt(i3);
                int i4 = cCharAt2;
                if (cCharAt2 < 128) {
                    byteBuffer.put((byte) i4);
                } else if (cCharAt2 < 2048) {
                    byteBuffer.put((byte) ((cCharAt2 >>> 6) | 960));
                    i4 = (cCharAt2 & '?') | 128;
                    byteBuffer.put((byte) i4);
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i5 = i3 + 1;
                        if (i5 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                byteBuffer.put((byte) ((codePoint & 63) | 128));
                                i3 = i5;
                            } else {
                                i3 = i5;
                            }
                        }
                        throw new IllegalArgumentException(zzbe$$ExternalSyntheticOutline0.m(39, i3 - 1, "Unpaired surrogate at index "));
                    }
                    byteBuffer.put((byte) ((cCharAt2 >>> '\f') | 480));
                    byteBuffer.put((byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put((byte) ((cCharAt2 & '?') | 128));
                }
                i3++;
            }
            return;
        }
        try {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i6 = iRemaining + iArrayOffset;
            while (i3 < length2) {
                int i7 = i3 + iArrayOffset;
                if (i7 >= i6 || (cCharAt = charSequence.charAt(i3)) >= 128) {
                    break;
                }
                bArrArray[i7] = (byte) cCharAt;
                i3++;
            }
            if (i3 == length2) {
                i2 = iArrayOffset + length2;
            } else {
                i2 = iArrayOffset + i3;
                while (i3 < length2) {
                    char cCharAt4 = charSequence.charAt(i3);
                    if (cCharAt4 < 128 && i2 < i6) {
                        bArrArray[i2] = (byte) cCharAt4;
                        i2++;
                    } else if (cCharAt4 < 2048 && i2 <= i6 - 2) {
                        int i8 = i2 + 1;
                        bArrArray[i2] = (byte) ((cCharAt4 >>> 6) | 960);
                        i2 += 2;
                        bArrArray[i8] = (byte) ((cCharAt4 & '?') | 128);
                    } else {
                        if ((cCharAt4 >= 55296 && c2 >= cCharAt4) || i2 > i6 - 3) {
                            if (i2 > i6 - 4) {
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Failed writing ");
                                sb.append(cCharAt4);
                                sb.append(" at index ");
                                sb.append(i2);
                                throw new ArrayIndexOutOfBoundsException(sb.toString());
                            }
                            int i9 = i3 + 1;
                            if (i9 != charSequence.length()) {
                                char cCharAt5 = charSequence.charAt(i9);
                                if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt4, cCharAt5);
                                    bArrArray[i2] = (byte) ((codePoint2 >>> 18) | 240);
                                    bArrArray[i2 + 1] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                    int i10 = i2 + 3;
                                    bArrArray[i2 + 2] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                    i2 += 4;
                                    bArrArray[i10] = (byte) ((codePoint2 & 63) | 128);
                                    i3 = i9;
                                } else {
                                    i3 = i9;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder(39);
                            sb2.append("Unpaired surrogate at index ");
                            sb2.append(i3 - 1);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        bArrArray[i2] = (byte) ((cCharAt4 >>> '\f') | 480);
                        int i11 = i2 + 2;
                        bArrArray[i2 + 1] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                        i2 += 3;
                        bArrArray[i11] = (byte) ((cCharAt4 & '?') | 128);
                    }
                    i3++;
                    c2 = 57343;
                }
            }
            byteBuffer.position(i2 - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e2) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e2);
            throw bufferOverflowException;
        }
    }

    public static zzfs zzg(byte[] bArr) {
        return zzh(bArr, 0, bArr.length);
    }

    public static int zzh(String str) {
        int iZza = zza(str);
        return zzz(iZza) + iZza;
    }

    public static int zzh(byte[] bArr) {
        return zzz(bArr.length) + bArr.length;
    }

    public static zzfs zzh(byte[] bArr, int i2, int i3) {
        return new zzfs(bArr, i3);
    }

    public static long zzj(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    public static int zzo(long j2) {
        if (((-128) & j2) == 0) {
            return 1;
        }
        if (((-16384) & j2) == 0) {
            return 2;
        }
        if (((-2097152) & j2) == 0) {
            return 3;
        }
        if (((-268435456) & j2) == 0) {
            return 4;
        }
        if (((-34359738368L) & j2) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j2) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j2) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j2) == 0) {
            return 8;
        }
        return (j2 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int zzr(int i2) {
        return zzz(i2 << 3);
    }

    public static int zzs(int i2) {
        if (i2 >= 0) {
            return zzz(i2);
        }
        return 10;
    }

    private static int zzz(int i2) {
        if ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    public final void zza(int i2, zzfz zzfzVar) throws IOException {
        zzb(i2, 2);
        if (zzfzVar.zzrs < 0) {
            zzfzVar.zzrs = zzfzVar.zzen();
        }
        zzap(zzfzVar.zzrs);
        zzfzVar.zza(this);
    }

    public final void zza(int i2, String str) throws IOException {
        ByteBuffer byteBuffer = this.zzgd;
        zzb(i2, 2);
        try {
            int iZzz = zzz(str.length());
            if (iZzz != zzz(str.length() * 3)) {
                zzap(zza(str));
                zzd(str, byteBuffer);
                return;
            }
            int iPosition = byteBuffer.position();
            if (byteBuffer.remaining() < iZzz) {
                throw new zzft(iPosition + iZzz, byteBuffer.limit());
            }
            byteBuffer.position(iPosition + iZzz);
            zzd(str, byteBuffer);
            int iPosition2 = byteBuffer.position();
            byteBuffer.position(iPosition);
            zzap((iPosition2 - iPosition) - iZzz);
            byteBuffer.position(iPosition2);
        } catch (BufferOverflowException e2) {
            zzft zzftVar = new zzft(byteBuffer.position(), byteBuffer.limit());
            zzftVar.initCause(e2);
            throw zzftVar;
        }
    }

    public final void zza(int i2, byte[] bArr) throws IOException {
        zzb(i2, 2);
        zzap(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = this.zzgd;
        if (byteBuffer.remaining() < length) {
            throw new zzft(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    public final void zzao(int i2) throws IOException {
        byte b2 = (byte) i2;
        ByteBuffer byteBuffer = this.zzgd;
        if (!byteBuffer.hasRemaining()) {
            throw new zzft(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b2);
    }

    public final void zzap(int i2) throws IOException {
        while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            zzao((i2 & 127) | 128);
            i2 >>>= 7;
        }
        zzao(i2);
    }

    public final void zzb(int i2, int i3) throws IOException {
        zzap((i2 << 3) | i3);
    }

    public final void zzn(long j2) throws IOException {
        while (((-128) & j2) != 0) {
            zzao((((int) j2) & 127) | 128);
            j2 >>>= 7;
        }
        zzao((int) j2);
    }
}
