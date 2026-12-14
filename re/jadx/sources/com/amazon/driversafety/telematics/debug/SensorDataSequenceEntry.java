package com.amazon.driversafety.telematics.debug;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BroadcastSensorDataRequest.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003Jh\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001¢\u0006\u0002\u0010!J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/amazon/driversafety/telematics/debug/SensorDataSequenceEntry;", "", "accelerometer", "", "", "gravity", "gyroscope", "rotationVector", "magneticField", "heading", "<init>", "([Ljava/lang/Double;[Ljava/lang/Double;[Ljava/lang/Double;[Ljava/lang/Double;[Ljava/lang/Double;D)V", "getAccelerometer", "()[Ljava/lang/Double;", "[Ljava/lang/Double;", "getGravity", "getGyroscope", "getRotationVector", "getMagneticField", "getHeading", "()D", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "([Ljava/lang/Double;[Ljava/lang/Double;[Ljava/lang/Double;[Ljava/lang/Double;[Ljava/lang/Double;D)Lcom/amazon/driversafety/telematics/debug/SensorDataSequenceEntry;", "toString", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SensorDataSequenceEntry {
    private final Double[] accelerometer;
    private final Double[] gravity;
    private final Double[] gyroscope;
    private final double heading;
    private final Double[] magneticField;
    private final Double[] rotationVector;

    public SensorDataSequenceEntry(Double[] accelerometer, Double[] gravity, Double[] gyroscope, Double[] rotationVector, Double[] magneticField, double d2) {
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

    public static /* synthetic */ SensorDataSequenceEntry copy$default(SensorDataSequenceEntry sensorDataSequenceEntry, Double[] dArr, Double[] dArr2, Double[] dArr3, Double[] dArr4, Double[] dArr5, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dArr = sensorDataSequenceEntry.accelerometer;
        }
        if ((i2 & 2) != 0) {
            dArr2 = sensorDataSequenceEntry.gravity;
        }
        if ((i2 & 4) != 0) {
            dArr3 = sensorDataSequenceEntry.gyroscope;
        }
        if ((i2 & 8) != 0) {
            dArr4 = sensorDataSequenceEntry.rotationVector;
        }
        if ((i2 & 16) != 0) {
            dArr5 = sensorDataSequenceEntry.magneticField;
        }
        if ((i2 & 32) != 0) {
            d2 = sensorDataSequenceEntry.heading;
        }
        double d3 = d2;
        Double[] dArr6 = dArr5;
        Double[] dArr7 = dArr3;
        return sensorDataSequenceEntry.copy(dArr, dArr2, dArr7, dArr4, dArr6, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double[] getAccelerometer() {
        return this.accelerometer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double[] getGravity() {
        return this.gravity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double[] getGyroscope() {
        return this.gyroscope;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double[] getRotationVector() {
        return this.rotationVector;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double[] getMagneticField() {
        return this.magneticField;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getHeading() {
        return this.heading;
    }

    public final SensorDataSequenceEntry copy(Double[] accelerometer, Double[] gravity, Double[] gyroscope, Double[] rotationVector, Double[] magneticField, double heading) {
        Intrinsics.checkNotNullParameter(accelerometer, "accelerometer");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(gyroscope, "gyroscope");
        Intrinsics.checkNotNullParameter(rotationVector, "rotationVector");
        Intrinsics.checkNotNullParameter(magneticField, "magneticField");
        return new SensorDataSequenceEntry(accelerometer, gravity, gyroscope, rotationVector, magneticField, heading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(SensorDataSequenceEntry.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.driversafety.telematics.debug.SensorDataSequenceEntry");
        SensorDataSequenceEntry sensorDataSequenceEntry = (SensorDataSequenceEntry) other;
        return Arrays.equals(this.accelerometer, sensorDataSequenceEntry.accelerometer) && Arrays.equals(this.gravity, sensorDataSequenceEntry.gravity) && Arrays.equals(this.gyroscope, sensorDataSequenceEntry.gyroscope) && Arrays.equals(this.rotationVector, sensorDataSequenceEntry.rotationVector);
    }

    public final Double[] getAccelerometer() {
        return this.accelerometer;
    }

    public final Double[] getGravity() {
        return this.gravity;
    }

    public final Double[] getGyroscope() {
        return this.gyroscope;
    }

    public final double getHeading() {
        return this.heading;
    }

    public final Double[] getMagneticField() {
        return this.magneticField;
    }

    public final Double[] getRotationVector() {
        return this.rotationVector;
    }

    public int hashCode() {
        return (((((Arrays.hashCode(this.accelerometer) * 31) + Arrays.hashCode(this.gravity)) * 31) + Arrays.hashCode(this.gyroscope)) * 31) + Arrays.hashCode(this.rotationVector);
    }

    public String toString() {
        String string = Arrays.toString(this.accelerometer);
        String string2 = Arrays.toString(this.gravity);
        String string3 = Arrays.toString(this.gyroscope);
        String string4 = Arrays.toString(this.rotationVector);
        String string5 = Arrays.toString(this.magneticField);
        double d2 = this.heading;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SensorDataSequenceEntry(accelerometer=", string, ", gravity=", string2, ", gyroscope=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, string3, ", rotationVector=", string4, ", magneticField=");
        sbM.append(string5);
        sbM.append(", heading=");
        sbM.append(d2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
