package com.scandit.datacapture.core.imu;

import com.scandit.datacapture.core.internal.sdk.capture.NativeInertialMeasurementType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ImuMeasurement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeInertialMeasurementType f5886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f5887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5888c;

    public ImuMeasurement(NativeInertialMeasurementType type, float[] value, long j2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f5886a = type;
        this.f5887b = value;
        this.f5888c = j2;
    }
}
