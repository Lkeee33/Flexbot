package com.google.zxing;

import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.google.zxing.common.detector.MathUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes15.dex */
public class ResultPoint {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f3332x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f3333y;

    public ResultPoint(float f2, float f3) {
        this.f3332x = f2;
        this.f3333y = f3;
    }

    private static float crossProductZ(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3) {
        float f2 = resultPoint2.f3332x;
        float f3 = resultPoint2.f3333y;
        return ((resultPoint.f3333y - f3) * (resultPoint3.f3332x - f2)) - ((resultPoint.f3332x - f2) * (resultPoint3.f3333y - f3));
    }

    public static float distance(ResultPoint resultPoint, ResultPoint resultPoint2) {
        return MathUtils.distance(resultPoint.f3332x, resultPoint.f3333y, resultPoint2.f3332x, resultPoint2.f3333y);
    }

    public static void orderBestPatterns(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        float fDistance = distance(resultPointArr[0], resultPointArr[1]);
        float fDistance2 = distance(resultPointArr[1], resultPointArr[2]);
        float fDistance3 = distance(resultPointArr[0], resultPointArr[2]);
        if (fDistance2 >= fDistance && fDistance2 >= fDistance3) {
            resultPoint = resultPointArr[0];
            resultPoint2 = resultPointArr[1];
            resultPoint3 = resultPointArr[2];
        } else if (fDistance3 < fDistance2 || fDistance3 < fDistance) {
            resultPoint = resultPointArr[2];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[1];
        } else {
            resultPoint = resultPointArr[1];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[2];
        }
        if (crossProductZ(resultPoint2, resultPoint, resultPoint3) < 0.0f) {
            ResultPoint resultPoint4 = resultPoint3;
            resultPoint3 = resultPoint2;
            resultPoint2 = resultPoint4;
        }
        resultPointArr[0] = resultPoint2;
        resultPointArr[1] = resultPoint;
        resultPointArr[2] = resultPoint3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ResultPoint) {
            ResultPoint resultPoint = (ResultPoint) obj;
            if (this.f3332x == resultPoint.f3332x && this.f3333y == resultPoint.f3333y) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f3333y) + (Float.floatToIntBits(this.f3332x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(25);
        sb.append('(');
        sb.append(this.f3332x);
        sb.append(AbstractJsonLexerKt.COMMA);
        return GraphLocation$$ExternalSyntheticOutline0.m(sb, this.f3333y, ')');
    }
}
