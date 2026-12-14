package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes15.dex */
public class ViewBox {
    private static final int MOS_MEET = 0;
    private static final int MOS_NONE = 2;
    private static final int MOS_SLICE = 1;

    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    public static Matrix getTransform(RectF rectF, RectF rectF2, String str, int i2) {
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7 = rectF.left;
        double d8 = rectF.top;
        double dWidth = rectF.width();
        double dHeight = rectF.height();
        double d9 = rectF2.left;
        double d10 = rectF2.top;
        double dWidth2 = rectF2.width();
        double dHeight2 = rectF2.height();
        double dMax = dWidth2 / dWidth;
        double d11 = dHeight2 / dHeight;
        double d12 = d9 - (d7 * dMax);
        double d13 = d10 - (d8 * d11);
        if (i2 == 2) {
            dMax = Math.min(dMax, d11);
            if (dMax > 1.0d) {
                d4 = d12 - (((dWidth2 / dMax) - dWidth) / 2.0d);
                d6 = (dHeight2 / dMax) - dHeight;
            } else {
                d4 = d12 - ((dWidth2 - (dWidth * dMax)) / 2.0d);
                d6 = dHeight2 - (dHeight * dMax);
            }
            d5 = d13 - (d6 / 2.0d);
            d11 = dMax;
        } else {
            if (!str.equals("none") && i2 == 0) {
                dMax = Math.min(dMax, d11);
            } else if (str.equals("none") || i2 != 1) {
                d2 = d9 - (d7 * dMax);
                d3 = d10 - (d8 * d11);
                if (str.contains("xMid")) {
                    d2 += (dWidth2 - (dWidth * dMax)) / 2.0d;
                }
                if (str.contains("xMax")) {
                    d4 = (dWidth2 - (dWidth * dMax)) + d2;
                } else {
                    d4 = d2;
                }
                if (str.contains("YMid")) {
                    d5 = ((dHeight2 - (dHeight * d11)) / 2.0d) + d3;
                } else {
                    d5 = d3;
                }
                if (str.contains("YMax")) {
                    d5 = (dHeight2 - (dHeight * d11)) + d5;
                }
            } else {
                dMax = Math.max(dMax, d11);
            }
            d11 = dMax;
            d2 = d9 - (d7 * dMax);
            d3 = d10 - (d8 * d11);
            if (str.contains("xMid")) {
                d2 += (dWidth2 - (dWidth * dMax)) / 2.0d;
            }
            if (str.contains("xMax")) {
                d4 = (dWidth2 - (dWidth * dMax)) + d2;
            } else {
                d4 = d2;
            }
            if (str.contains("YMid")) {
                d5 = ((dHeight2 - (dHeight * d11)) / 2.0d) + d3;
            } else {
                d5 = d3;
            }
            if (str.contains("YMax")) {
                d5 = (dHeight2 - (dHeight * d11)) + d5;
            }
        }
        double d14 = d4;
        double d15 = d5;
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d14, (float) d15);
        matrix.preScale((float) dMax, (float) d11);
        return matrix;
    }
}
