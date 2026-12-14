package com.scandit.datacapture.core.internal.sdk.capture;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeImuDataRotationVectorAndroid {
    final long timestampNanos;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final float f6983w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final float f6984x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final float f6985y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final float f6986z;

    public NativeImuDataRotationVectorAndroid(float f2, float f3, float f4, float f5, long j2) {
        this.f6983w = f2;
        this.f6984x = f3;
        this.f6985y = f4;
        this.f6986z = f5;
        this.timestampNanos = j2;
    }

    public long getTimestampNanos() {
        return this.timestampNanos;
    }

    public float getW() {
        return this.f6983w;
    }

    public float getX() {
        return this.f6984x;
    }

    public float getY() {
        return this.f6985y;
    }

    public float getZ() {
        return this.f6986z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeImuDataRotationVectorAndroid{w=");
        sb.append(this.f6983w);
        sb.append(",x=");
        sb.append(this.f6984x);
        sb.append(",y=");
        sb.append(this.f6985y);
        sb.append(",z=");
        sb.append(this.f6986z);
        sb.append(",timestampNanos=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.timestampNanos, VectorFormat.DEFAULT_SUFFIX, sb);
    }
}
