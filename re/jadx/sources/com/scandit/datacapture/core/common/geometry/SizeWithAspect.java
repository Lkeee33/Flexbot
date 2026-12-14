package com.scandit.datacapture.core.common.geometry;

import a.D$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class SizeWithAspect {
    final float aspect;
    final FloatWithUnit size;

    public SizeWithAspect(FloatWithUnit floatWithUnit, float f2) {
        this.size = floatWithUnit;
        this.aspect = f2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SizeWithAspect)) {
            return false;
        }
        SizeWithAspect sizeWithAspect = (SizeWithAspect) obj;
        return this.size.equals(sizeWithAspect.size) && this.aspect == sizeWithAspect.aspect;
    }

    public float getAspect() {
        return this.aspect;
    }

    public FloatWithUnit getSize() {
        return this.size;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.aspect) + ((this.size.hashCode() + ErrorCode.SYNC_EES) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SizeWithAspect{size=");
        sb.append(this.size);
        sb.append(",aspect=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.aspect);
    }
}
