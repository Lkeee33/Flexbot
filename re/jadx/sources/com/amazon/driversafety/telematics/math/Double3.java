package com.amazon.driversafety.telematics.math;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import com.amazon.driversafety.telematics.ExtensionsKt;
import com.amazon.driversafety.telematics.positioning.Coordinate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorModels.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0000J\t\u0010\u001a\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0014H\u0086\nJ\u0011\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0014H\u0086\nJ\u0011\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0014H\u0086\nJ\u0011\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0014H\u0086\nJ\u0011\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0086\nJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J'\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR&\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006,"}, d2 = {"Lcom/amazon/driversafety/telematics/math/Double3;", "", "x", "", "y", "z", "<init>", "(DDD)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "getZ", "setZ", "asCoordinate", "Lcom/amazon/driversafety/telematics/positioning/Coordinate;", "convertMS2toG", "value", "Lcom/amazon/driversafety/telematics/math/Double2;", "xy", "getXy", "()Lcom/amazon/driversafety/telematics/math/Double2;", "setXy", "(Lcom/amazon/driversafety/telematics/math/Double2;)V", "unaryMinus", "plus", "v", "minus", "times", "div", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Double3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private double x;
    private double y;
    private double z;

    /* JADX INFO: compiled from: VectorModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/telematics/math/Double3$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/driversafety/telematics/math/Double3;", "sensorValues", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Double3 from(float[] sensorValues) {
            Intrinsics.checkNotNullParameter(sensorValues, "sensorValues");
            return new Double3(sensorValues[0], sensorValues[1], sensorValues[2]);
        }
    }

    public Double3() {
        this(0.0d, 0.0d, 0.0d, 7, null);
    }

    public Double3(double d2, double d3, double d4) {
        this.x = d2;
        this.y = d3;
        this.z = d4;
    }

    public /* synthetic */ Double3(double d2, double d3, double d4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d2, (i2 & 2) != 0 ? 0.0d : d3, (i2 & 4) != 0 ? 0.0d : d4);
    }

    public static /* synthetic */ Double3 copy$default(Double3 double3, double d2, double d3, double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = double3.x;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = double3.y;
        }
        double d6 = d3;
        if ((i2 & 4) != 0) {
            d4 = double3.z;
        }
        return double3.copy(d5, d6, d4);
    }

    public final Coordinate asCoordinate() {
        return new Coordinate(this.x, this.y, this.z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getZ() {
        return this.z;
    }

    public final Double3 convertMS2toG() {
        return new Double3(ExtensionsKt.convertMS2toGs(this.x), ExtensionsKt.convertMS2toGs(this.y), ExtensionsKt.convertMS2toGs(this.z));
    }

    public final Double3 copy(double x2, double y2, double z2) {
        return new Double3(x2, y2, z2);
    }

    public final Double3 div(double v2) {
        return new Double3(getX() / v2, getY() / v2, getZ() / v2);
    }

    public final Double3 div(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() / v2.getX(), getY() / v2.getY(), getZ());
    }

    public final Double3 div(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() / v2.getX(), getY() / v2.getY(), getZ() / v2.getZ());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Double3)) {
            return false;
        }
        Double3 double3 = (Double3) other;
        return Double.compare(this.x, double3.x) == 0 && Double.compare(this.y, double3.y) == 0 && Double.compare(this.z, double3.z) == 0;
    }

    public final double getX() {
        return this.x;
    }

    public final Double2 getXy() {
        return new Double2(getX(), getY());
    }

    public final double getY() {
        return this.y;
    }

    public final double getZ() {
        return this.z;
    }

    public int hashCode() {
        return Double.hashCode(this.z) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.y, Double.hashCode(this.x) * 31, 31);
    }

    public final Double3 minus(double v2) {
        return new Double3(getX() - v2, getY() - v2, getZ() - v2);
    }

    public final Double3 minus(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() - v2.getX(), getY() - v2.getY(), getZ());
    }

    public final Double3 minus(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() - v2.getX(), getY() - v2.getY(), getZ() - v2.getZ());
    }

    public final Double3 plus(double v2) {
        return new Double3(getX() + v2, getY() + v2, getZ() + v2);
    }

    public final Double3 plus(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() + v2.getX(), getY() + v2.getY(), getZ());
    }

    public final Double3 plus(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() + v2.getX(), getY() + v2.getY(), getZ() + v2.getZ());
    }

    public final void setX(double d2) {
        this.x = d2;
    }

    public final void setXy(Double2 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setX(value.getX());
        setY(value.getY());
    }

    public final void setY(double d2) {
        this.y = d2;
    }

    public final void setZ(double d2) {
        this.z = d2;
    }

    public final Double3 times(double v2) {
        return new Double3(getX() * v2, getY() * v2, getZ() * v2);
    }

    public final Double3 times(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() * v2.getX(), getY() * v2.getY(), getZ());
    }

    public final Double3 times(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double3(getX() * v2.getX(), getY() * v2.getY(), getZ() * v2.getZ());
    }

    public String toString() {
        double d2 = this.x;
        double d3 = this.y;
        double d4 = this.z;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "Double3(x=", ", y=");
        sbM.append(d3);
        return Geocode$$ExternalSyntheticOutline0.m(d4, ", z=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }

    public final Double3 unaryMinus() {
        return new Double3(-this.x, -this.y, -this.z);
    }
}
