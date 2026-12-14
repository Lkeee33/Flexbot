package com.google.zxing.qrcode.encoder;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes15.dex */
public final class MaskUtil {
    private static final int N1 = 3;
    private static final int N2 = 3;
    private static final int N3 = 40;
    private static final int N4 = 10;

    private MaskUtil() {
    }

    public static int applyMaskPenaltyRule1(ByteMatrix byteMatrix) {
        return applyMaskPenaltyRule1Internal(byteMatrix, true) + applyMaskPenaltyRule1Internal(byteMatrix, false);
    }

    private static int applyMaskPenaltyRule1Internal(ByteMatrix byteMatrix, boolean z2) {
        int i2 = z2 ? byteMatrix.height : byteMatrix.width;
        int i3 = z2 ? byteMatrix.width : byteMatrix.height;
        byte[][] bArr = byteMatrix.bytes;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            byte b2 = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                byte b3 = z2 ? bArr[i5][i7] : bArr[i7][i5];
                if (b3 == b2) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += i6 - 2;
                    }
                    i6 = 1;
                    b2 = b3;
                }
            }
            if (i6 >= 5) {
                i4 = (i6 - 2) + i4;
            }
        }
        return i4;
    }

    public static int applyMaskPenaltyRule2(ByteMatrix byteMatrix) {
        byte[][] bArr = byteMatrix.bytes;
        int i2 = byteMatrix.width;
        int i3 = byteMatrix.height;
        int i4 = 0;
        for (int i5 = 0; i5 < i3 - 1; i5++) {
            int i6 = 0;
            while (i6 < i2 - 1) {
                byte[] bArr2 = bArr[i5];
                byte b2 = bArr2[i6];
                int i7 = i6 + 1;
                if (b2 == bArr2[i7]) {
                    byte[] bArr3 = bArr[i5 + 1];
                    if (b2 == bArr3[i6] && b2 == bArr3[i7]) {
                        i4++;
                    }
                }
                i6 = i7;
            }
        }
        return i4 * 3;
    }

    public static int applyMaskPenaltyRule3(ByteMatrix byteMatrix) {
        byte[][] bArr = byteMatrix.bytes;
        int i2 = byteMatrix.width;
        int i3 = byteMatrix.height;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i2; i6++) {
                byte[] bArr2 = bArr[i5];
                int i7 = i6 + 6;
                if (i7 < i2 && bArr2[i6] == 1 && bArr2[i6 + 1] == 0 && bArr2[i6 + 2] == 1 && bArr2[i6 + 3] == 1 && bArr2[i6 + 4] == 1 && bArr2[i6 + 5] == 0 && bArr2[i7] == 1 && (isWhiteHorizontal(bArr2, i6 - 4, i6) || isWhiteHorizontal(bArr2, i6 + 7, i6 + 11))) {
                    i4++;
                }
                int i8 = i5 + 6;
                if (i8 < i3 && bArr[i5][i6] == 1 && bArr[i5 + 1][i6] == 0 && bArr[i5 + 2][i6] == 1 && bArr[i5 + 3][i6] == 1 && bArr[i5 + 4][i6] == 1 && bArr[i5 + 5][i6] == 0 && bArr[i8][i6] == 1 && (isWhiteVertical(bArr, i6, i5 - 4, i5) || isWhiteVertical(bArr, i6, i5 + 7, i5 + 11))) {
                    i4++;
                }
            }
        }
        return i4 * 40;
    }

    public static int applyMaskPenaltyRule4(ByteMatrix byteMatrix) {
        byte[][] bArr = byteMatrix.bytes;
        int i2 = byteMatrix.width;
        int i3 = byteMatrix.height;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < i2; i6++) {
                if (bArr2[i6] == 1) {
                    i4++;
                }
            }
        }
        int i7 = i3 * i2;
        return ((Math.abs((i4 * 2) - i7) * 10) / i7) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e A[RETURN] */
    public static boolean getDataMaskBit(int i2, int i3, int i4) {
        int i5;
        switch (i2) {
            case 0:
                i4 += i3;
                i5 = i4 & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 1:
                i5 = i4 & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 2:
                i5 = i3 % 3;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 3:
                i5 = (i4 + i3) % 3;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 4:
                i5 = ((i3 / 3) + (i4 / 2)) & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i6 = i4 * i3;
                i5 = (i6 & 1) + (i6 % 3);
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i7 = i4 * i3;
                i4 = (i7 % 3) + (i7 & 1);
                i5 = i4 & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 7:
                i5 = (((i4 * i3) % 3) + ((i4 + i3) & 1)) & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid mask pattern: "));
        }
    }

    private static boolean isWhiteHorizontal(byte[] bArr, int i2, int i3) {
        while (i2 < i3) {
            if (i2 >= 0 && i2 < bArr.length && bArr[i2] == 1) {
                return false;
            }
            i2++;
        }
        return true;
    }

    private static boolean isWhiteVertical(byte[][] bArr, int i2, int i3, int i4) {
        while (i3 < i4) {
            if (i3 >= 0 && i3 < bArr.length && bArr[i3][i2] == 1) {
                return false;
            }
            i3++;
        }
        return true;
    }
}
