package com.scandit.datacapture.core.internal.sdk.capture;

import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.common.geometry.MarginsWithUnit;
import com.scandit.datacapture.core.common.geometry.PointWithUnit;
import com.scandit.datacapture.core.common.geometry.SizeWithUnit;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeFrameOfReference {
    final MarginsWithUnit margins;
    final float pixelsPerDip;
    final PointWithUnit pointOfInterest;
    final int rotation;
    final SizeWithUnit viewSize;

    public NativeFrameOfReference(SizeWithUnit sizeWithUnit, float f2, int i2, PointWithUnit pointWithUnit, MarginsWithUnit marginsWithUnit) {
        this.viewSize = sizeWithUnit;
        this.pixelsPerDip = f2;
        this.rotation = i2;
        this.pointOfInterest = pointWithUnit;
        this.margins = marginsWithUnit;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeFrameOfReference)) {
            return false;
        }
        NativeFrameOfReference nativeFrameOfReference = (NativeFrameOfReference) obj;
        return this.viewSize.equals(nativeFrameOfReference.viewSize) && this.pixelsPerDip == nativeFrameOfReference.pixelsPerDip && this.rotation == nativeFrameOfReference.rotation && this.pointOfInterest.equals(nativeFrameOfReference.pointOfInterest) && this.margins.equals(nativeFrameOfReference.margins);
    }

    public MarginsWithUnit getMargins() {
        return this.margins;
    }

    public float getPixelsPerDip() {
        return this.pixelsPerDip;
    }

    public PointWithUnit getPointOfInterest() {
        return this.pointOfInterest;
    }

    public int getRotation() {
        return this.rotation;
    }

    public SizeWithUnit getViewSize() {
        return this.viewSize;
    }

    public int hashCode() {
        return this.margins.hashCode() + ((this.pointOfInterest.hashCode() + ((Format$$ExternalSyntheticOutline0.m(this.pixelsPerDip, (this.viewSize.hashCode() + ErrorCode.SYNC_EES) * 31, 31) + this.rotation) * 31)) * 31);
    }

    public String toString() {
        return "NativeFrameOfReference{viewSize=" + this.viewSize + ",pixelsPerDip=" + this.pixelsPerDip + ",rotation=" + this.rotation + ",pointOfInterest=" + this.pointOfInterest + ",margins=" + this.margins + VectorFormat.DEFAULT_SUFFIX;
    }
}
