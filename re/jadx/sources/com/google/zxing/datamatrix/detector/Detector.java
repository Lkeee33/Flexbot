package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.common.detector.WhiteRectangleDetector;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public final class Detector {
    public final BitMatrix image;
    public final WhiteRectangleDetector rectangleDetector;

    public static final class ResultPointsAndTransitions {
        public final ResultPoint from;
        public final ResultPoint to;
        public final int transitions;

        public ResultPointsAndTransitions(ResultPoint resultPoint, ResultPoint resultPoint2, int i2) {
            this.from = resultPoint;
            this.to = resultPoint2;
            this.transitions = i2;
        }

        public final String toString() {
            return this.from + "/" + this.to + '/' + this.transitions;
        }
    }

    public static final class ResultPointsAndTransitionsComparator implements Comparator<ResultPointsAndTransitions>, Serializable {
        private ResultPointsAndTransitionsComparator() {
        }

        public /* synthetic */ ResultPointsAndTransitionsComparator(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public final int compare(ResultPointsAndTransitions resultPointsAndTransitions, ResultPointsAndTransitions resultPointsAndTransitions2) {
            return resultPointsAndTransitions.transitions - resultPointsAndTransitions2.transitions;
        }
    }

    public Detector(BitMatrix bitMatrix) throws NotFoundException {
        this.image = bitMatrix;
        this.rectangleDetector = new WhiteRectangleDetector(bitMatrix);
    }

    private static int distance(ResultPoint resultPoint, ResultPoint resultPoint2) {
        return MathUtils.round(ResultPoint.distance(resultPoint, resultPoint2));
    }

    private static void increment(Map<ResultPoint, Integer> map, ResultPoint resultPoint) {
        Integer num = map.get(resultPoint);
        map.put(resultPoint, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    private static BitMatrix sampleGrid(BitMatrix bitMatrix, ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4, int i2, int i3) throws NotFoundException {
        float f2 = i2 - 0.5f;
        float f3 = i3 - 0.5f;
        return GridSampler.getInstance().sampleGrid(bitMatrix, i2, i3, 0.5f, 0.5f, f2, 0.5f, f2, f3, 0.5f, f3, resultPoint.f3332x, resultPoint.f3333y, resultPoint4.f3332x, resultPoint4.f3333y, resultPoint3.f3332x, resultPoint3.f3333y, resultPoint2.f3332x, resultPoint2.f3333y);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0214  */
    public final DetectorResult detect() throws NotFoundException {
        ResultPoint resultPoint;
        BitMatrix bitMatrixSampleGrid;
        ResultPoint[] resultPointArrDetect = this.rectangleDetector.detect();
        ResultPoint resultPoint2 = resultPointArrDetect[0];
        ResultPoint resultPoint3 = resultPointArrDetect[1];
        ResultPoint resultPoint4 = resultPointArrDetect[2];
        ResultPoint resultPoint5 = resultPointArrDetect[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(transitionsBetween(resultPoint2, resultPoint3));
        arrayList.add(transitionsBetween(resultPoint2, resultPoint4));
        arrayList.add(transitionsBetween(resultPoint3, resultPoint5));
        arrayList.add(transitionsBetween(resultPoint4, resultPoint5));
        Collections.sort(arrayList, new ResultPointsAndTransitionsComparator(0));
        ResultPointsAndTransitions resultPointsAndTransitions = (ResultPointsAndTransitions) arrayList.get(0);
        ResultPointsAndTransitions resultPointsAndTransitions2 = (ResultPointsAndTransitions) arrayList.get(1);
        HashMap map = new HashMap();
        increment(map, resultPointsAndTransitions.from);
        increment(map, resultPointsAndTransitions.to);
        increment(map, resultPointsAndTransitions2.from);
        increment(map, resultPointsAndTransitions2.to);
        ResultPoint resultPoint6 = null;
        ResultPoint resultPoint7 = null;
        ResultPoint resultPoint8 = null;
        for (Map.Entry entry : map.entrySet()) {
            ResultPoint resultPoint9 = (ResultPoint) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                resultPoint7 = resultPoint9;
            } else if (resultPoint6 == null) {
                resultPoint6 = resultPoint9;
            } else {
                resultPoint8 = resultPoint9;
            }
        }
        if (resultPoint6 == null || resultPoint7 == null || resultPoint8 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        ResultPoint[] resultPointArr = {resultPoint6, resultPoint7, resultPoint8};
        ResultPoint.orderBestPatterns(resultPointArr);
        ResultPoint resultPoint10 = resultPointArr[0];
        ResultPoint resultPoint11 = resultPointArr[1];
        ResultPoint resultPoint12 = resultPointArr[2];
        if (map.containsKey(resultPoint2)) {
            resultPoint2 = map.containsKey(resultPoint3) ? !map.containsKey(resultPoint4) ? resultPoint4 : resultPoint5 : resultPoint3;
        }
        float f2 = resultPoint2.f3333y;
        float f3 = resultPoint2.f3332x;
        ResultPointsAndTransitions resultPointsAndTransitionsTransitionsBetween = transitionsBetween(resultPoint12, resultPoint2);
        float f4 = resultPoint12.f3333y;
        float f5 = resultPoint12.f3332x;
        int i2 = resultPointsAndTransitionsTransitionsBetween.transitions;
        ResultPointsAndTransitions resultPointsAndTransitionsTransitionsBetween2 = transitionsBetween(resultPoint10, resultPoint2);
        float f6 = resultPoint10.f3333y;
        float f7 = resultPoint10.f3332x;
        int i3 = resultPointsAndTransitionsTransitionsBetween2.transitions;
        if ((i2 & 1) == 1) {
            i2++;
        }
        int i4 = i2 + 2;
        if ((i3 & 1) == 1) {
            i3++;
        }
        int i5 = i3 + 2;
        if (i4 * 4 >= i5 * 7 || i5 * 4 >= i4 * 7) {
            float fDistance = distance(resultPoint11, resultPoint10) / i4;
            float fDistance2 = distance(resultPoint12, resultPoint2);
            ResultPoint resultPoint13 = new ResultPoint((((f3 - f5) / fDistance2) * fDistance) + f3, (fDistance * ((f2 - f4) / fDistance2)) + f2);
            float fDistance3 = distance(resultPoint11, resultPoint12) / i5;
            float fDistance4 = distance(resultPoint10, resultPoint2);
            ResultPoint resultPoint14 = new ResultPoint((((f3 - f7) / fDistance4) * fDistance3) + f3, (fDistance3 * ((f2 - f6) / fDistance4)) + f2);
            if (isValid(resultPoint13)) {
                if (isValid(resultPoint14)) {
                    if (Math.abs(i5 - transitionsBetween(resultPoint10, resultPoint13).transitions) + Math.abs(i4 - transitionsBetween(resultPoint12, resultPoint13).transitions) > Math.abs(i5 - transitionsBetween(resultPoint10, resultPoint14).transitions) + Math.abs(i4 - transitionsBetween(resultPoint12, resultPoint14).transitions)) {
                        resultPoint13 = resultPoint14;
                    }
                }
            } else if (isValid(resultPoint14)) {
                resultPoint13 = resultPoint14;
            } else {
                resultPoint13 = null;
            }
            resultPoint = resultPoint13 == null ? resultPoint2 : resultPoint13;
            int i6 = transitionsBetween(resultPoint12, resultPoint).transitions;
            int i7 = transitionsBetween(resultPoint10, resultPoint).transitions;
            if ((i6 & 1) == 1) {
                i6++;
            }
            int i8 = i6;
            if ((i7 & 1) == 1) {
                i7++;
            }
            bitMatrixSampleGrid = sampleGrid(this.image, resultPoint12, resultPoint11, resultPoint10, resultPoint, i8, i7);
        } else {
            float fMin = Math.min(i5, i4);
            float fDistance5 = distance(resultPoint11, resultPoint10) / fMin;
            float fDistance6 = distance(resultPoint12, resultPoint2);
            ResultPoint resultPoint15 = new ResultPoint((((f3 - f5) / fDistance6) * fDistance5) + f3, (fDistance5 * ((f2 - f4) / fDistance6)) + f2);
            float fDistance7 = distance(resultPoint11, resultPoint12) / fMin;
            float fDistance8 = distance(resultPoint10, resultPoint2);
            ResultPoint resultPoint16 = new ResultPoint((((f3 - f7) / fDistance8) * fDistance7) + f3, (fDistance7 * ((f2 - f6) / fDistance8)) + f2);
            if (isValid(resultPoint15)) {
                if (isValid(resultPoint16) && Math.abs(transitionsBetween(resultPoint12, resultPoint15).transitions - transitionsBetween(resultPoint10, resultPoint15).transitions) > Math.abs(transitionsBetween(resultPoint12, resultPoint16).transitions - transitionsBetween(resultPoint10, resultPoint16).transitions)) {
                    resultPoint15 = resultPoint16;
                }
            } else if (isValid(resultPoint16)) {
                resultPoint15 = resultPoint16;
            } else {
                resultPoint15 = null;
            }
            resultPoint = resultPoint15 == null ? resultPoint2 : resultPoint15;
            int iMax = Math.max(transitionsBetween(resultPoint12, resultPoint).transitions, transitionsBetween(resultPoint10, resultPoint).transitions);
            int i9 = iMax + 1;
            if ((i9 & 1) == 1) {
                i9 = iMax + 2;
            }
            int i10 = i9;
            bitMatrixSampleGrid = sampleGrid(this.image, resultPoint12, resultPoint11, resultPoint10, resultPoint, i10, i10);
        }
        return new DetectorResult(bitMatrixSampleGrid, new ResultPoint[]{resultPoint12, resultPoint11, resultPoint10, resultPoint});
    }

    public final boolean isValid(ResultPoint resultPoint) {
        float f2 = resultPoint.f3332x;
        if (f2 < 0.0f) {
            return false;
        }
        BitMatrix bitMatrix = this.image;
        if (f2 >= bitMatrix.width) {
            return false;
        }
        float f3 = resultPoint.f3333y;
        return f3 > 0.0f && f3 < ((float) bitMatrix.height);
    }

    public final ResultPointsAndTransitions transitionsBetween(ResultPoint resultPoint, ResultPoint resultPoint2) {
        int i2 = (int) resultPoint.f3332x;
        int i3 = (int) resultPoint.f3333y;
        int i4 = (int) resultPoint2.f3332x;
        int i5 = (int) resultPoint2.f3333y;
        int i6 = 0;
        boolean z2 = Math.abs(i5 - i3) > Math.abs(i4 - i2);
        if (z2) {
            i3 = i2;
            i2 = i3;
            i5 = i4;
            i4 = i5;
        }
        int iAbs = Math.abs(i4 - i2);
        int iAbs2 = Math.abs(i5 - i3);
        int i7 = (-iAbs) / 2;
        int i8 = i3 < i5 ? 1 : -1;
        int i9 = i2 >= i4 ? -1 : 1;
        int i10 = z2 ? i3 : i2;
        int i11 = z2 ? i2 : i3;
        BitMatrix bitMatrix = this.image;
        boolean z3 = bitMatrix.get(i10, i11);
        while (i2 != i4) {
            int i12 = z2 ? i3 : i2;
            int i13 = i2;
            if (!z2) {
                i2 = i3;
            }
            boolean z4 = bitMatrix.get(i12, i2);
            if (z4 != z3) {
                i6++;
                z3 = z4;
            }
            i7 += iAbs2;
            if (i7 > 0) {
                if (i3 == i5) {
                    break;
                }
                i3 += i8;
                i7 -= iAbs;
            }
            i2 = i13 + i9;
        }
        return new ResultPointsAndTransitions(resultPoint, resultPoint2, i6);
    }
}
