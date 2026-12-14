package com.amazon.geo.client.navigation;

import a.D$$ExternalSyntheticOutline1;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class VehicleDrivetrain {
    final long mAxleCount;
    final float mBatteryCapacityWattHours;
    final float mMaxRangeMeters;
    final PropulsionType mPropulsion;
    final long mWheelCount;

    public VehicleDrivetrain(PropulsionType propulsionType, long j2, long j3, float f2, float f3) {
        this.mPropulsion = propulsionType;
        this.mWheelCount = j2;
        this.mAxleCount = j3;
        this.mMaxRangeMeters = f2;
        this.mBatteryCapacityWattHours = f3;
    }

    public long getAxleCount() {
        return this.mAxleCount;
    }

    public float getBatteryCapacityWattHours() {
        return this.mBatteryCapacityWattHours;
    }

    public float getMaxRangeMeters() {
        return this.mMaxRangeMeters;
    }

    public PropulsionType getPropulsion() {
        return this.mPropulsion;
    }

    public long getWheelCount() {
        return this.mWheelCount;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VehicleDrivetrain{mPropulsion=");
        sb.append(this.mPropulsion);
        sb.append(",mWheelCount=");
        sb.append(this.mWheelCount);
        sb.append(",mAxleCount=");
        sb.append(this.mAxleCount);
        sb.append(",mMaxRangeMeters=");
        sb.append(this.mMaxRangeMeters);
        sb.append(",mBatteryCapacityWattHours=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.mBatteryCapacityWattHours);
    }
}
