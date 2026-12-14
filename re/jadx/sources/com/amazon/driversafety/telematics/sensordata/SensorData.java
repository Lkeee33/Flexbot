package com.amazon.driversafety.telematics.sensordata;

import com.amazon.driversafety.telematics.math.Double3;
import com.amazon.driversafety.telematics.math.Quaternion;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SensorData.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003JE\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/amazon/driversafety/telematics/sensordata/SensorData;", "", "accelerometer", "Lcom/amazon/driversafety/telematics/math/Double3;", "gravity", "gyroscope", "rotationVector", "Lcom/amazon/driversafety/telematics/math/Quaternion;", "magneticField", "heading", "", "<init>", "(Lcom/amazon/driversafety/telematics/math/Double3;Lcom/amazon/driversafety/telematics/math/Double3;Lcom/amazon/driversafety/telematics/math/Double3;Lcom/amazon/driversafety/telematics/math/Quaternion;Lcom/amazon/driversafety/telematics/math/Double3;D)V", "getAccelerometer", "()Lcom/amazon/driversafety/telematics/math/Double3;", "setAccelerometer", "(Lcom/amazon/driversafety/telematics/math/Double3;)V", "getGravity", "setGravity", "getGyroscope", "setGyroscope", "getRotationVector", "()Lcom/amazon/driversafety/telematics/math/Quaternion;", "setRotationVector", "(Lcom/amazon/driversafety/telematics/math/Quaternion;)V", "getMagneticField", "setMagneticField", "getHeading", "()D", "setHeading", "(D)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SensorData {
    private Double3 accelerometer;
    private Double3 gravity;
    private Double3 gyroscope;
    private double heading;
    private Double3 magneticField;
    private Quaternion rotationVector;

    public SensorData() {
        this(null, null, null, null, null, 0.0d, 63, null);
    }

    public SensorData(Double3 accelerometer, Double3 gravity, Double3 gyroscope, Quaternion rotationVector, Double3 magneticField, double d2) {
        Intrinsics.checkNotNullParameter(accelerometer, "accelerometer");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(gyroscope, "gyroscope");
        Intrinsics.checkNotNullParameter(rotationVector, "rotationVector");
        Intrinsics.checkNotNullParameter(magneticField, "magneticField");
        this.accelerometer = accelerometer;
        this.gravity = gravity;
        this.gyroscope = gyroscope;
        this.rotationVector = rotationVector;
        this.magneticField = magneticField;
        this.heading = d2;
    }

    public /* synthetic */ SensorData(Double3 double3, Double3 double4, Double3 double5, Quaternion quaternion, Double3 double6, double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new Double3(0.0d, 0.0d, 0.0d, 7, null) : double3, (i2 & 2) != 0 ? new Double3(0.0d, 0.0d, -1.0d) : double4, (i2 & 4) != 0 ? new Double3(0.0d, 0.0d, 0.0d, 7, null) : double5, (i2 & 8) != 0 ? Quaternion.INSTANCE.getIdentity() : quaternion, (i2 & 16) != 0 ? new Double3(0.0d, 0.0d, 0.0d, 7, null) : double6, (i2 & 32) != 0 ? 0.0d : d2);
    }

    public static /* synthetic */ SensorData copy$default(SensorData sensorData, Double3 double3, Double3 double4, Double3 double5, Quaternion quaternion, Double3 double6, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            double3 = sensorData.accelerometer;
        }
        if ((i2 & 2) != 0) {
            double4 = sensorData.gravity;
        }
        if ((i2 & 4) != 0) {
            double5 = sensorData.gyroscope;
        }
        if ((i2 & 8) != 0) {
            quaternion = sensorData.rotationVector;
        }
        if ((i2 & 16) != 0) {
            double6 = sensorData.magneticField;
        }
        if ((i2 & 32) != 0) {
            d2 = sensorData.heading;
        }
        double d3 = d2;
        Double3 double7 = double6;
        Double3 double8 = double5;
        return sensorData.copy(double3, double4, double8, quaternion, double7, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double3 getAccelerometer() {
        return this.accelerometer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double3 getGravity() {
        return this.gravity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double3 getGyroscope() {
        return this.gyroscope;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Quaternion getRotationVector() {
        return this.rotationVector;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double3 getMagneticField() {
        return this.magneticField;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getHeading() {
        return this.heading;
    }

    public final SensorData copy(Double3 accelerometer, Double3 gravity, Double3 gyroscope, Quaternion rotationVector, Double3 magneticField, double heading) {
        Intrinsics.checkNotNullParameter(accelerometer, "accelerometer");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(gyroscope, "gyroscope");
        Intrinsics.checkNotNullParameter(rotationVector, "rotationVector");
        Intrinsics.checkNotNullParameter(magneticField, "magneticField");
        return new SensorData(accelerometer, gravity, gyroscope, rotationVector, magneticField, heading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorData)) {
            return false;
        }
        SensorData sensorData = (SensorData) other;
        return Intrinsics.areEqual(this.accelerometer, sensorData.accelerometer) && Intrinsics.areEqual(this.gravity, sensorData.gravity) && Intrinsics.areEqual(this.gyroscope, sensorData.gyroscope) && Intrinsics.areEqual(this.rotationVector, sensorData.rotationVector) && Intrinsics.areEqual(this.magneticField, sensorData.magneticField) && Double.compare(this.heading, sensorData.heading) == 0;
    }

    public final Double3 getAccelerometer() {
        return this.accelerometer;
    }

    public final Double3 getGravity() {
        return this.gravity;
    }

    public final Double3 getGyroscope() {
        return this.gyroscope;
    }

    public final double getHeading() {
        return this.heading;
    }

    public final Double3 getMagneticField() {
        return this.magneticField;
    }

    public final Quaternion getRotationVector() {
        return this.rotationVector;
    }

    public int hashCode() {
        return Double.hashCode(this.heading) + ((this.magneticField.hashCode() + ((this.rotationVector.hashCode() + ((this.gyroscope.hashCode() + ((this.gravity.hashCode() + (this.accelerometer.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final void setAccelerometer(Double3 double3) {
        Intrinsics.checkNotNullParameter(double3, "<set-?>");
        this.accelerometer = double3;
    }

    public final void setGravity(Double3 double3) {
        Intrinsics.checkNotNullParameter(double3, "<set-?>");
        this.gravity = double3;
    }

    public final void setGyroscope(Double3 double3) {
        Intrinsics.checkNotNullParameter(double3, "<set-?>");
        this.gyroscope = double3;
    }

    public final void setHeading(double d2) {
        this.heading = d2;
    }

    public final void setMagneticField(Double3 double3) {
        Intrinsics.checkNotNullParameter(double3, "<set-?>");
        this.magneticField = double3;
    }

    public final void setRotationVector(Quaternion quaternion) {
        Intrinsics.checkNotNullParameter(quaternion, "<set-?>");
        this.rotationVector = quaternion;
    }

    public String toString() {
        return "SensorData(accelerometer=" + this.accelerometer + ", gravity=" + this.gravity + ", gyroscope=" + this.gyroscope + ", rotationVector=" + this.rotationVector + ", magneticField=" + this.magneticField + ", heading=" + this.heading + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
