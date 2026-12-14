package com.scandit.datacapture.core.common.geometry;

import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class FloatWithUnit {
    final MeasureUnit unit;
    final float value;

    public FloatWithUnit(float f2, MeasureUnit measureUnit) {
        this.value = f2;
        this.unit = measureUnit;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FloatWithUnit)) {
            return false;
        }
        FloatWithUnit floatWithUnit = (FloatWithUnit) obj;
        return this.value == floatWithUnit.value && this.unit == floatWithUnit.unit;
    }

    public MeasureUnit getUnit() {
        return this.unit;
    }

    public float getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.unit.hashCode() + Format$$ExternalSyntheticOutline0.m(this.value, ErrorCode.SYNC_EES, 31);
    }

    public String toString() {
        return "FloatWithUnit{value=" + this.value + ",unit=" + this.unit + VectorFormat.DEFAULT_SUFFIX;
    }
}
