package com.google.zxing.oned.rss;

import com.google.zxing.ResultPoint;

/* JADX INFO: loaded from: classes15.dex */
public final class FinderPattern {
    public final ResultPoint[] resultPoints;
    public final int[] startEnd;
    public final int value;

    public FinderPattern(int i2, int[] iArr, int i3, int i4, int i5) {
        this.value = i2;
        this.startEnd = iArr;
        float f2 = i3;
        float f3 = i5;
        this.resultPoints = new ResultPoint[]{new ResultPoint(f2, f3), new ResultPoint(i4, f3)};
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FinderPattern) && this.value == ((FinderPattern) obj).value;
    }

    public final int hashCode() {
        return this.value;
    }
}
