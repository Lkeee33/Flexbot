package com.scandit.datacapture.core.common.geometry;

import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class PointWithUnit {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final FloatWithUnit f5873x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final FloatWithUnit f5874y;

    public PointWithUnit(FloatWithUnit floatWithUnit, FloatWithUnit floatWithUnit2) {
        this.f5873x = floatWithUnit;
        this.f5874y = floatWithUnit2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PointWithUnit)) {
            return false;
        }
        PointWithUnit pointWithUnit = (PointWithUnit) obj;
        return this.f5873x.equals(pointWithUnit.f5873x) && this.f5874y.equals(pointWithUnit.f5874y);
    }

    public FloatWithUnit getX() {
        return this.f5873x;
    }

    public FloatWithUnit getY() {
        return this.f5874y;
    }

    public int hashCode() {
        return this.f5874y.hashCode() + ((this.f5873x.hashCode() + ErrorCode.SYNC_EES) * 31);
    }

    public String toString() {
        return "PointWithUnit{x=" + this.f5873x + ",y=" + this.f5874y + VectorFormat.DEFAULT_SUFFIX;
    }
}
