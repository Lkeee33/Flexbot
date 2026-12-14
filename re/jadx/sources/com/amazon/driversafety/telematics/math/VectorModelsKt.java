package com.amazon.driversafety.telematics.math;

import com.amazon.driversafety.telematics.Acceleration$$ExternalSyntheticOutline0;
import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorModels.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\b\u001a\u0011\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\b\u001a\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0006H\u0086\b\u001a\u0011\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0006H\u0086\b\u001a\u0019\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0086\b\u001a\u0019\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0086\b\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {Length.TOKEN_NAME, "", "v", "Lcom/amazon/driversafety/telematics/math/Double2;", "length2", "normalize", "Lcom/amazon/driversafety/telematics/math/Double3;", "dot", "a", "b", "cross", "DriverSafetyTelemetryAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VectorModelsKt {
    public static final Double3 cross(Double3 a2, Double3 b2) {
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b2, "b");
        return new Double3((b2.getZ() * a2.getY()) - (b2.getY() * a2.getZ()), (b2.getX() * a2.getZ()) - (b2.getZ() * a2.getX()), (b2.getY() * a2.getX()) - (b2.getX() * a2.getY()));
    }

    public static final double dot(Double3 a2, Double3 b2) {
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b2, "b");
        return (b2.getZ() * a2.getZ()) + Acceleration$$ExternalSyntheticOutline0.m(b2, a2.getY(), b2.getX() * a2.getX());
    }

    public static final double length(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return Math.sqrt((v2.getY() * v2.getY()) + (v2.getX() * v2.getX()));
    }

    public static final double length(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return Math.sqrt((v2.getZ() * v2.getZ()) + Acceleration$$ExternalSyntheticOutline0.m(v2, v2.getY(), v2.getX() * v2.getX()));
    }

    public static final double length2(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return (v2.getY() * v2.getY()) + (v2.getX() * v2.getX());
    }

    public static final double length2(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return (v2.getZ() * v2.getZ()) + Acceleration$$ExternalSyntheticOutline0.m(v2, v2.getY(), v2.getX() * v2.getX());
    }

    public static final Double2 normalize(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        double dSqrt = 1.0d / Math.sqrt((v2.getY() * v2.getY()) + (v2.getX() * v2.getX()));
        return new Double2(v2.getX() * dSqrt, v2.getY() * dSqrt);
    }

    public static final Double3 normalize(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        double dSqrt = 1.0d / Math.sqrt((v2.getZ() * v2.getZ()) + Acceleration$$ExternalSyntheticOutline0.m(v2, v2.getY(), v2.getX() * v2.getX()));
        return new Double3(v2.getX() * dSqrt, v2.getY() * dSqrt, v2.getZ() * dSqrt);
    }
}
