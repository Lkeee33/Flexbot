package com.scandit.datacapture.core.common.geometry;

import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class RectWithUnit {
    final PointWithUnit origin;
    final SizeWithUnit size;

    public RectWithUnit(PointWithUnit pointWithUnit, SizeWithUnit sizeWithUnit) {
        this.origin = pointWithUnit;
        this.size = sizeWithUnit;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RectWithUnit)) {
            return false;
        }
        RectWithUnit rectWithUnit = (RectWithUnit) obj;
        return this.origin.equals(rectWithUnit.origin) && this.size.equals(rectWithUnit.size);
    }

    public PointWithUnit getOrigin() {
        return this.origin;
    }

    public SizeWithUnit getSize() {
        return this.size;
    }

    public int hashCode() {
        return this.size.hashCode() + ((this.origin.hashCode() + ErrorCode.SYNC_EES) * 31);
    }

    public String toString() {
        return "RectWithUnit{origin=" + this.origin + ",size=" + this.size + VectorFormat.DEFAULT_SUFFIX;
    }
}
