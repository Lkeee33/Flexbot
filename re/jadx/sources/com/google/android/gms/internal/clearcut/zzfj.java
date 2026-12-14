package com.google.android.gms.internal.clearcut;

import java.nio.ByteBuffer;
import net.sf.scuba.smartcards.ISO7816;

/* JADX INFO: loaded from: classes8.dex */
public final class zzfj extends zzfg {
    private static int zza(byte[] bArr, int i2, long j2, int i3) {
        if (i3 == 0) {
            return zzff.zzam(i2);
        }
        if (i3 == 1) {
            return zzff.zzp(i2, zzfd.zza(bArr, j2));
        }
        if (i3 == 2) {
            return zzff.zzd(i2, zzfd.zza(bArr, j2), zzfd.zza(bArr, j2 + 1));
        }
        throw new AssertionError();
    }

    @Override // com.google.android.gms.internal.clearcut.zzfg
    public final int zzb(int i2, int i3, byte[] bArr) {
        int i4;
        if ((i2 | i3 | (bArr.length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j2 = i2;
        int i5 = (int) (((long) i3) - j2);
        if (i5 >= 16) {
            long j3 = j2;
            i4 = 0;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j4 = j3 + 1;
                if (zzfd.zza(bArr, j3) < 0) {
                    break;
                }
                i4++;
                j3 = j4;
            }
        } else {
            i4 = 0;
        }
        int i6 = i5 - i4;
        long j5 = j2 + ((long) i4);
        while (true) {
            byte bZza = 0;
            while (i6 > 0) {
                long j6 = j5 + 1;
                bZza = zzfd.zza(bArr, j5);
                if (bZza < 0) {
                    j5 = j6;
                    break;
                }
                i6--;
                j5 = j6;
            }
            if (i6 == 0) {
                return 0;
            }
            int i7 = i6 - 1;
            if (bZza < -32) {
                if (i7 == 0) {
                    return bZza;
                }
                i6 -= 2;
                if (bZza < -62) {
                    return -1;
                }
                long j7 = j5 + 1;
                if (zzfd.zza(bArr, j5) > -65) {
                    return -1;
                }
                j5 = j7;
            } else if (bZza < -16) {
                if (i7 < 2) {
                    return zza(bArr, bZza, j5, i7);
                }
                i6 -= 3;
                long j8 = j5 + 1;
                byte bZza2 = zzfd.zza(bArr, j5);
                if (bZza2 > -65) {
                    return -1;
                }
                if (bZza == -32 && bZza2 < -96) {
                    return -1;
                }
                if (bZza == -19 && bZza2 >= -96) {
                    return -1;
                }
                j5 += 2;
                if (zzfd.zza(bArr, j8) > -65) {
                    return -1;
                }
            } else {
                if (i7 < 3) {
                    return zza(bArr, bZza, j5, i7);
                }
                i6 -= 4;
                long j9 = j5 + 1;
                byte bZza3 = zzfd.zza(bArr, j5);
                if (bZza3 > -65) {
                    return -1;
                }
                if ((((bZza3 + ISO7816.INS_MANAGE_CHANNEL) + (bZza << 28)) >> 30) != 0) {
                    return -1;
                }
                long j10 = 2 + j5;
                if (zzfd.zza(bArr, j9) > -65) {
                    return -1;
                }
                j5 += 3;
                if (zzfd.zza(bArr, j10) > -65) {
                    return -1;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfg
    public final int zzb(CharSequence charSequence, byte[] bArr, int i2, int i3) {
        long j2;
        long j3;
        long j4;
        int i4;
        char cCharAt;
        long j5 = i2;
        long j6 = ((long) i3) + j5;
        int length = charSequence.length();
        if (length > i3 || bArr.length - i3 < i2) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i2 + i3);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i5 = 0;
        while (true) {
            j2 = 1;
            if (i5 >= length || (cCharAt = charSequence.charAt(i5)) >= 128) {
                break;
            }
            zzfd.zza(bArr, j5, (byte) cCharAt);
            i5++;
            j5 = 1 + j5;
        }
        if (i5 == length) {
            return (int) j5;
        }
        while (i5 < length) {
            char cCharAt3 = charSequence.charAt(i5);
            if (cCharAt3 < 128 && j5 < j6) {
                zzfd.zza(bArr, j5, (byte) cCharAt3);
                j4 = j6;
                j3 = j2;
                j5 += j2;
            } else if (cCharAt3 >= 2048 || j5 > j6 - 2) {
                j3 = j2;
                if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j5 > j6 - 3) {
                    j4 = j6;
                    if (j5 > j4 - 4) {
                        if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i4 = i5 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i4)))) {
                            throw new zzfi(i5, length);
                        }
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(cCharAt3);
                        sb2.append(" at index ");
                        sb2.append(j5);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    int i6 = i5 + 1;
                    if (i6 != length) {
                        char cCharAt4 = charSequence.charAt(i6);
                        if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            zzfd.zza(bArr, j5, (byte) ((codePoint >>> 18) | 240));
                            zzfd.zza(bArr, j5 + j3, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j7 = j5 + 3;
                            zzfd.zza(bArr, j5 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                            j5 += 4;
                            zzfd.zza(bArr, j7, (byte) ((codePoint & 63) | 128));
                            i5 = i6;
                        } else {
                            i5 = i6;
                        }
                    }
                    throw new zzfi(i5 - 1, length);
                }
                zzfd.zza(bArr, j5, (byte) ((cCharAt3 >>> '\f') | 480));
                long j8 = j5 + 2;
                j4 = j6;
                zzfd.zza(bArr, j5 + j3, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                j5 += 3;
                zzfd.zza(bArr, j8, (byte) ((cCharAt3 & '?') | 128));
            } else {
                j3 = j2;
                long j9 = j5 + j3;
                zzfd.zza(bArr, j5, (byte) ((cCharAt3 >>> 6) | 960));
                j5 += 2;
                zzfd.zza(bArr, j9, (byte) ((cCharAt3 & '?') | 128));
                j4 = j6;
            }
            i5++;
            j2 = j3;
            j6 = j4;
        }
        return (int) j5;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfg
    public final void zzb(CharSequence charSequence, ByteBuffer byteBuffer) {
        long j2;
        char c2;
        long j3;
        long j4;
        int i2;
        char c3;
        char cCharAt;
        long jZzb = zzfd.zzb(byteBuffer);
        long jPosition = ((long) byteBuffer.position()) + jZzb;
        long jLimit = ((long) byteBuffer.limit()) + jZzb;
        int length = charSequence.length();
        if (length > jLimit - jPosition) {
            char cCharAt2 = charSequence.charAt(length - 1);
            int iLimit = byteBuffer.limit();
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(iLimit);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i3 = 0;
        while (true) {
            j2 = 1;
            c2 = 128;
            if (i3 >= length || (cCharAt = charSequence.charAt(i3)) >= 128) {
                break;
            }
            zzfd.zza(jPosition, (byte) cCharAt);
            i3++;
            jPosition = 1 + jPosition;
        }
        if (i3 == length) {
            j3 = jPosition - jZzb;
        } else {
            while (i3 < length) {
                char cCharAt3 = charSequence.charAt(i3);
                if (cCharAt3 >= c2 || jPosition >= jLimit) {
                    j4 = j2;
                    if (cCharAt3 < 2048 && jPosition <= jLimit - 2) {
                        long j5 = jPosition + j4;
                        zzfd.zza(jPosition, (byte) ((cCharAt3 >>> 6) | 960));
                        jPosition += 2;
                        zzfd.zza(j5, (byte) ((cCharAt3 & '?') | 128));
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || jPosition > jLimit - 3) {
                            jZzb = jZzb;
                            jLimit = jLimit;
                            if (jPosition > jLimit - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i2 = i3 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i2)))) {
                                    throw new zzfi(i3, length);
                                }
                                StringBuilder sb2 = new StringBuilder(46);
                                sb2.append("Failed writing ");
                                sb2.append(cCharAt3);
                                sb2.append(" at index ");
                                sb2.append(jPosition);
                                throw new ArrayIndexOutOfBoundsException(sb2.toString());
                            }
                            int i4 = i3 + 1;
                            if (i4 != length) {
                                char cCharAt4 = charSequence.charAt(i4);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    zzfd.zza(jPosition, (byte) ((codePoint >>> 18) | 240));
                                    c3 = 128;
                                    zzfd.zza(jPosition + j4, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j6 = jPosition + 3;
                                    zzfd.zza(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    zzfd.zza(j6, (byte) ((codePoint & 63) | 128));
                                    i3 = i4;
                                } else {
                                    i3 = i4;
                                }
                            }
                            throw new zzfi(i3 - 1, length);
                        }
                        zzfd.zza(jPosition, (byte) ((cCharAt3 >>> '\f') | 480));
                        long j7 = jPosition + 2;
                        zzfd.zza(jPosition + j4, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        jPosition += 3;
                        zzfd.zza(j7, (byte) ((cCharAt3 & '?') | 128));
                    }
                    c3 = 128;
                } else {
                    zzfd.zza(jPosition, (byte) cCharAt3);
                    jZzb = jZzb;
                    jLimit = jLimit;
                    c3 = c2;
                    jPosition += j2;
                    j4 = j2;
                }
                i3++;
                c2 = c3;
                j2 = j4;
                jZzb = jZzb;
                jLimit = jLimit;
            }
            j3 = jPosition - jZzb;
        }
        byteBuffer.position((int) j3);
    }
}
