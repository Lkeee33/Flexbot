package com.google.zxing.common.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes15.dex */
public final class WhiteRectangleDetector {
    private static final int CORR = 1;
    private static final int INIT_SIZE = 10;
    public final int downInit;
    public final int height;
    public final BitMatrix image;
    public final int leftInit;
    public final int rightInit;
    public final int upInit;
    public final int width;

    public WhiteRectangleDetector(BitMatrix bitMatrix) throws NotFoundException {
        this(bitMatrix, 10, bitMatrix.width / 2, bitMatrix.height / 2);
    }

    public WhiteRectangleDetector(BitMatrix bitMatrix, int i2, int i3, int i4) throws NotFoundException {
        this.image = bitMatrix;
        int i5 = bitMatrix.height;
        this.height = i5;
        int i6 = bitMatrix.width;
        this.width = i6;
        int i7 = i2 / 2;
        int i8 = i3 - i7;
        this.leftInit = i8;
        int i9 = i3 + i7;
        this.rightInit = i9;
        int i10 = i4 - i7;
        this.upInit = i10;
        int i11 = i4 + i7;
        this.downInit = i11;
        if (i10 < 0 || i8 < 0 || i11 >= i5 || i9 >= i6) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public final boolean containsBlackPoint(int i2, int i3, int i4, boolean z2) {
        BitMatrix bitMatrix = this.image;
        if (z2) {
            while (i2 <= i3) {
                if (bitMatrix.get(i2, i4)) {
                    return true;
                }
                i2++;
            }
            return false;
        }
        while (i2 <= i3) {
            if (bitMatrix.get(i4, i2)) {
                return true;
            }
            i2++;
        }
        return false;
    }

    public final ResultPoint[] detect() throws NotFoundException {
        int i2;
        int i3;
        int i4 = this.leftInit;
        int i5 = this.rightInit;
        int i6 = this.upInit;
        int i7 = this.downInit;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = true;
        while (true) {
            i2 = this.width;
            if (!z8) {
                break;
            }
            boolean z9 = false;
            boolean zContainsBlackPoint = true;
            while (true) {
                if ((!zContainsBlackPoint && z3) || i5 >= i2) {
                    break;
                }
                zContainsBlackPoint = containsBlackPoint(i6, i7, i5, false);
                if (zContainsBlackPoint) {
                    i5++;
                    z3 = true;
                    z9 = true;
                } else if (!z3) {
                    i5++;
                }
            }
            if (i5 < i2) {
                boolean zContainsBlackPoint2 = true;
                while (true) {
                    i3 = this.height;
                    if ((!zContainsBlackPoint2 && z4) || i7 >= i3) {
                        break;
                    }
                    zContainsBlackPoint2 = containsBlackPoint(i4, i5, i7, true);
                    if (zContainsBlackPoint2) {
                        i7++;
                        z4 = true;
                        z9 = true;
                    } else if (!z4) {
                        i7++;
                    }
                }
                if (i7 < i3) {
                    boolean zContainsBlackPoint3 = true;
                    while (true) {
                        if ((!zContainsBlackPoint3 && z5) || i4 < 0) {
                            break;
                        }
                        zContainsBlackPoint3 = containsBlackPoint(i6, i7, i4, false);
                        if (zContainsBlackPoint3) {
                            i4--;
                            z5 = true;
                            z9 = true;
                        } else if (!z5) {
                            i4--;
                        }
                    }
                    if (i4 >= 0) {
                        z8 = z9;
                        boolean zContainsBlackPoint4 = true;
                        while (true) {
                            if ((!zContainsBlackPoint4 && z7) || i6 < 0) {
                                break;
                            }
                            zContainsBlackPoint4 = containsBlackPoint(i4, i5, i6, true);
                            if (zContainsBlackPoint4) {
                                i6--;
                                z8 = true;
                                z7 = true;
                            } else if (!z7) {
                                i6--;
                            }
                        }
                        if (i6 >= 0) {
                            if (z8) {
                                z6 = true;
                            }
                        }
                    }
                }
            }
            z2 = true;
            break;
        }
        if (z2 || !z6) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i8 = i5 - i4;
        ResultPoint blackPointOnSegment = null;
        ResultPoint blackPointOnSegment2 = null;
        for (int i9 = 1; i9 < i8; i9++) {
            blackPointOnSegment2 = getBlackPointOnSegment(i4, i7 - i9, i4 + i9, i7);
            if (blackPointOnSegment2 != null) {
                break;
            }
        }
        if (blackPointOnSegment2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        ResultPoint blackPointOnSegment3 = null;
        for (int i10 = 1; i10 < i8; i10++) {
            blackPointOnSegment3 = getBlackPointOnSegment(i4, i6 + i10, i4 + i10, i6);
            if (blackPointOnSegment3 != null) {
                break;
            }
        }
        if (blackPointOnSegment3 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        ResultPoint blackPointOnSegment4 = null;
        for (int i11 = 1; i11 < i8; i11++) {
            blackPointOnSegment4 = getBlackPointOnSegment(i5, i6 + i11, i5 - i11, i6);
            if (blackPointOnSegment4 != null) {
                break;
            }
        }
        if (blackPointOnSegment4 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        for (int i12 = 1; i12 < i8; i12++) {
            blackPointOnSegment = getBlackPointOnSegment(i5, i7 - i12, i5 - i12, i7);
            if (blackPointOnSegment != null) {
                break;
            }
        }
        if (blackPointOnSegment == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float f2 = blackPointOnSegment.f3332x;
        float f3 = blackPointOnSegment.f3333y;
        float f4 = blackPointOnSegment2.f3332x;
        float f5 = blackPointOnSegment2.f3333y;
        float f6 = blackPointOnSegment4.f3332x;
        float f7 = blackPointOnSegment4.f3333y;
        float f8 = blackPointOnSegment3.f3332x;
        float f9 = blackPointOnSegment3.f3333y;
        return f2 < ((float) i2) / 2.0f ? new ResultPoint[]{new ResultPoint(f8 - 1.0f, f9 + 1.0f), new ResultPoint(f4 + 1.0f, f5 + 1.0f), new ResultPoint(f6 - 1.0f, f7 - 1.0f), new ResultPoint(f2 + 1.0f, f3 - 1.0f)} : new ResultPoint[]{new ResultPoint(f8 + 1.0f, f9 + 1.0f), new ResultPoint(f4 + 1.0f, f5 - 1.0f), new ResultPoint(f6 - 1.0f, f7 + 1.0f), new ResultPoint(f2 - 1.0f, f3 - 1.0f)};
    }

    public final ResultPoint getBlackPointOnSegment(float f2, float f3, float f4, float f5) {
        int iRound = MathUtils.round(MathUtils.distance(f2, f3, f4, f5));
        float f6 = iRound;
        float f7 = (f4 - f2) / f6;
        float f8 = (f5 - f3) / f6;
        for (int i2 = 0; i2 < iRound; i2++) {
            float f9 = i2;
            int iRound2 = MathUtils.round((f9 * f7) + f2);
            int iRound3 = MathUtils.round((f9 * f8) + f3);
            if (this.image.get(iRound2, iRound3)) {
                return new ResultPoint(iRound2, iRound3);
            }
        }
        return null;
    }
}
