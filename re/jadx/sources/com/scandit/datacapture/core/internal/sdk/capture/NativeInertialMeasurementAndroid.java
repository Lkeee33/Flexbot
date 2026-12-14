package com.scandit.datacapture.core.internal.sdk.capture;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeInertialMeasurementAndroid {
    final long timestampNanos;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final float f6987x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final float f6988y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final float f6989z;

    public NativeInertialMeasurementAndroid(float f2, float f3, float f4, long j2) {
        this.f6987x = f2;
        this.f6988y = f3;
        this.f6989z = f4;
        this.timestampNanos = j2;
    }

    public long getTimestampNanos() {
        return this.timestampNanos;
    }

    public float getX() {
        return this.f6987x;
    }

    public float getY() {
        return this.f6988y;
    }

    public float getZ() {
        return this.f6989z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeInertialMeasurementAndroid{x=");
        sb.append(this.f6987x);
        sb.append(",y=");
        sb.append(this.f6988y);
        sb.append(",z=");
        sb.append(this.f6989z);
        sb.append(",timestampNanos=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.timestampNanos, VectorFormat.DEFAULT_SUFFIX, sb);
    }
}
