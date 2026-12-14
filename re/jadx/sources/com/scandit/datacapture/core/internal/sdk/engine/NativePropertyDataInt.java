package com.scandit.datacapture.core.internal.sdk.engine;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativePropertyDataInt {
    final int defaultValue;
    final int maxValue;
    final int minValue;
    final int step;

    public NativePropertyDataInt(int i2, int i3, int i4, int i5) {
        this.defaultValue = i2;
        this.minValue = i3;
        this.maxValue = i4;
        this.step = i5;
    }

    public int getDefaultValue() {
        return this.defaultValue;
    }

    public int getMaxValue() {
        return this.maxValue;
    }

    public int getMinValue() {
        return this.minValue;
    }

    public int getStep() {
        return this.step;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativePropertyDataInt{defaultValue=");
        sb.append(this.defaultValue);
        sb.append(",minValue=");
        sb.append(this.minValue);
        sb.append(",maxValue=");
        sb.append(this.maxValue);
        sb.append(",step=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.step, sb);
    }
}
