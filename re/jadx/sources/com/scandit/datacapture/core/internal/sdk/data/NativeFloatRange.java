package com.scandit.datacapture.core.internal.sdk.data;

import a.D$$ExternalSyntheticOutline1;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeFloatRange {
    final float max;
    final float min;

    public NativeFloatRange(float f2, float f3) {
        this.min = f2;
        this.max = f3;
    }

    public float getMax() {
        return this.max;
    }

    public float getMin() {
        return this.min;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeFloatRange{min=");
        sb.append(this.min);
        sb.append(",max=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.max);
    }
}
