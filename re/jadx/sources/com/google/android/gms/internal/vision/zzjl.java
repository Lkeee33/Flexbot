package com.google.android.gms.internal.vision;

import androidx.work.WorkInfo;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzjl {
    public zzfe zzade;
    public int zzadf;
    public final ByteBuffer zzsw;

    public zzjl(byte[] bArr, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i2);
        this.zzsw = byteBufferWrap;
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

    public static int zzav(int i2) {
        return zzbd(i2 << 3);
    }

    public static int zzaw(int i2) {
        if (i2 >= 0) {
            return zzbd(i2);
        }
        return 10;
    }

    public static int zzb(int i2, zzjt zzjtVar) {
        int iZzav = zzav(i2);
        int iZzt = zzjtVar.zzt();
        zzjtVar.zzadp = iZzt;
        return zzbd(iZzt) + iZzt + iZzav;
    }

    public static int zzb(int i2, String str) {
        return zzn(str) + zzav(i2);
    }

    public static int zzbd(int i2) {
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

    public static int zzd(int i2, long j2) {
        int i3;
        int iZzav = zzav(i2);
        if (((-128) & j2) == 0) {
            i3 = 1;
        } else if (((-16384) & j2) == 0) {
            i3 = 2;
        } else if (((-2097152) & j2) == 0) {
            i3 = 3;
        } else if (((-268435456) & j2) == 0) {
            i3 = 4;
        } else if (((-34359738368L) & j2) == 0) {
            i3 = 5;
        } else if (((-4398046511104L) & j2) == 0) {
            i3 = 6;
        } else if (((-562949953421312L) & j2) == 0) {
            i3 = 7;
        } else if (((-72057594037927936L) & j2) == 0) {
            i3 = 8;
        } else {
            i3 = (j2 & Long.MIN_VALUE) == 0 ? 9 : 10;
        }
        return iZzav + i3;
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
                if (cCharAt2 < 128) {
                    byteBuffer.put((byte) cCharAt2);
                } else {
                    if (cCharAt2 < 2048) {
                        byteBuffer.put((byte) ((cCharAt2 >>> 6) | 960));
                        byteBuffer.put((byte) ((cCharAt2 & '?') | 128));
                    } else {
                        if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                            int i4 = i3 + 1;
                            if (i4 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i4);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i3 = i4;
                                } else {
                                    i3 = i4;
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
                i3++;
            }
            return;
        }
        try {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i5 = iRemaining + iArrayOffset;
            while (i3 < length2) {
                int i6 = i3 + iArrayOffset;
                if (i6 >= i5 || (cCharAt = charSequence.charAt(i3)) >= 128) {
                    break;
                }
                bArrArray[i6] = (byte) cCharAt;
                i3++;
            }
            if (i3 == length2) {
                i2 = iArrayOffset + length2;
            } else {
                i2 = iArrayOffset + i3;
                while (i3 < length2) {
                    char cCharAt4 = charSequence.charAt(i3);
                    if (cCharAt4 < 128 && i2 < i5) {
                        bArrArray[i2] = (byte) cCharAt4;
                        i2++;
                    } else if (cCharAt4 < 2048 && i2 <= i5 - 2) {
                        int i7 = i2 + 1;
                        bArrArray[i2] = (byte) ((cCharAt4 >>> 6) | 960);
                        i2 += 2;
                        bArrArray[i7] = (byte) ((cCharAt4 & '?') | 128);
                    } else {
                        if ((cCharAt4 >= 55296 && c2 >= cCharAt4) || i2 > i5 - 3) {
                            if (i2 > i5 - 4) {
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Failed writing ");
                                sb.append(cCharAt4);
                                sb.append(" at index ");
                                sb.append(i2);
                                throw new ArrayIndexOutOfBoundsException(sb.toString());
                            }
                            int i8 = i3 + 1;
                            if (i8 != charSequence.length()) {
                                char cCharAt5 = charSequence.charAt(i8);
                                if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt4, cCharAt5);
                                    bArrArray[i2] = (byte) ((codePoint2 >>> 18) | 240);
                                    bArrArray[i2 + 1] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                    int i9 = i2 + 3;
                                    bArrArray[i2 + 2] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                    i2 += 4;
                                    bArrArray[i9] = (byte) ((codePoint2 & 63) | 128);
                                    i3 = i8;
                                } else {
                                    i3 = i8;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder(39);
                            sb2.append("Unpaired surrogate at index ");
                            sb2.append(i3 - 1);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        bArrArray[i2] = (byte) ((cCharAt4 >>> '\f') | 480);
                        int i10 = i2 + 2;
                        bArrArray[i2 + 1] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                        i2 += 3;
                        bArrArray[i10] = (byte) ((cCharAt4 & '?') | 128);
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

    public static int zzi(int i2, int i3) {
        return zzaw(i3) + zzav(i2);
    }

    public static zzjl zzk(byte[] bArr) {
        return zzl(bArr, 0, bArr.length);
    }

    public static zzjl zzl(byte[] bArr, int i2, int i3) {
        return new zzjl(bArr, i3);
    }

    public static int zzn(String str) {
        int iZza = zza(str);
        return zzbd(iZza) + iZza;
    }

    public final void zza(float f2, int i2) throws IOException {
        zzd(i2, 5);
        int iFloatToIntBits = Float.floatToIntBits(f2);
        ByteBuffer byteBuffer = this.zzsw;
        if (byteBuffer.remaining() < 4) {
            throw new zzjm(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    public final void zza(int i2, zzjt zzjtVar) throws IOException {
        zzd(i2, 2);
        if (zzjtVar.zzadp < 0) {
            zzjtVar.zzadp = zzjtVar.zzt();
        }
        zzbv(zzjtVar.zzadp);
        zzjtVar.zza(this);
    }

    public final void zza(int i2, String str) throws IOException {
        ByteBuffer byteBuffer = this.zzsw;
        zzd(i2, 2);
        try {
            int iZzbd = zzbd(str.length());
            if (iZzbd != zzbd(str.length() * 3)) {
                zzbv(zza(str));
                zzd(str, byteBuffer);
                return;
            }
            int iPosition = byteBuffer.position();
            if (byteBuffer.remaining() < iZzbd) {
                throw new zzjm(iPosition + iZzbd, byteBuffer.limit());
            }
            byteBuffer.position(iPosition + iZzbd);
            zzd(str, byteBuffer);
            int iPosition2 = byteBuffer.position();
            byteBuffer.position(iPosition);
            zzbv((iPosition2 - iPosition) - iZzbd);
            byteBuffer.position(iPosition2);
        } catch (BufferOverflowException e2) {
            zzjm zzjmVar = new zzjm(byteBuffer.position(), byteBuffer.limit());
            zzjmVar.initCause(e2);
            throw zzjmVar;
        }
    }

    public final void zzb(int i2, boolean z2) throws IOException {
        zzd(i2, 0);
        byte b2 = z2 ? (byte) 1 : (byte) 0;
        ByteBuffer byteBuffer = this.zzsw;
        if (!byteBuffer.hasRemaining()) {
            throw new zzjm(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b2);
    }

    public final void zzbu(int i2) throws IOException {
        byte b2 = (byte) i2;
        ByteBuffer byteBuffer = this.zzsw;
        if (!byteBuffer.hasRemaining()) {
            throw new zzjm(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b2);
    }

    public final void zzbv(int i2) throws IOException {
        while ((i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            zzbu((i2 & 127) | 128);
            i2 >>>= 7;
        }
        zzbu(i2);
    }

    public final void zzd(int i2, int i3) throws IOException {
        zzbv((i2 << 3) | i3);
    }

    public final void zze(int i2, int i3) throws IOException {
        zzd(i2, 0);
        if (i3 >= 0) {
            zzbv(i3);
        } else {
            zzq(i3);
        }
    }

    public final void zzi(int i2, long j2) throws IOException {
        zzd(i2, 0);
        zzq(j2);
    }

    public final void zzq(long j2) throws IOException {
        while (((-128) & j2) != 0) {
            zzbu((((int) j2) & 127) | 128);
            j2 >>>= 7;
        }
        zzbu((int) j2);
    }
}
