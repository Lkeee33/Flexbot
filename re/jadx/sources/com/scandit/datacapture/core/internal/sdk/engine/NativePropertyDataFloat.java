package com.scandit.datacapture.core.internal.sdk.engine;

import a.D$$ExternalSyntheticOutline1;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativePropertyDataFloat {
    final float defaultValue;
    final float maxValue;
    final float minValue;

    public NativePropertyDataFloat(float f2, float f3, float f4) {
        this.defaultValue = f2;
        this.minValue = f3;
        this.maxValue = f4;
    }

    public float getDefaultValue() {
        return this.defaultValue;
    }

    public float getMaxValue() {
        return this.maxValue;
    }

    public float getMinValue() {
        return this.minValue;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativePropertyDataFloat{defaultValue=");
        sb.append(this.defaultValue);
        sb.append(",minValue=");
        sb.append(this.minValue);
        sb.append(",maxValue=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.maxValue);
    }
}
