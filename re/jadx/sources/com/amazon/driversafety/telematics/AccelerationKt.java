package com.amazon.driversafety.telematics;

import com.amazon.driversafety.telematics.math.Double2;
import com.amazon.driversafety.telematics.math.VectorModelsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Acceleration.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"headingToUnitVector", "Lcom/amazon/driversafety/telematics/math/Double2;", "heading", "", "DriverSafetyTelemetryAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AccelerationKt {
    public static final Double2 headingToUnitVector(double d2) {
        double radians = Math.toRadians(d2);
        return VectorModelsKt.normalize(new Double2(Math.sin(radians), Math.cos(radians)));
    }
}
