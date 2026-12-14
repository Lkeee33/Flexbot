package com.amazon.geo.client.navigation;

import a.D$$ExternalSyntheticOutline1;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class VehicleDimensions {
    final float mCargoLengthMeters;
    final float mCargoVolumeCubicMeters;
    final float mCargoWidthMeters;
    final float mGrossWeightKilograms;
    final float mVehicleHeightMeters;
    final float mVehicleLengthMeters;
    final float mVehicleWidthMeters;
    final float mWheelbaseLengthMeters;

    public VehicleDimensions(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.mVehicleHeightMeters = f2;
        this.mVehicleLengthMeters = f3;
        this.mVehicleWidthMeters = f4;
        this.mWheelbaseLengthMeters = f5;
        this.mGrossWeightKilograms = f6;
        this.mCargoVolumeCubicMeters = f7;
        this.mCargoLengthMeters = f8;
        this.mCargoWidthMeters = f9;
    }

    public float getCargoLengthMeters() {
        return this.mCargoLengthMeters;
    }

    public float getCargoVolumeCubicMeters() {
        return this.mCargoVolumeCubicMeters;
    }

    public float getCargoWidthMeters() {
        return this.mCargoWidthMeters;
    }

    public float getGrossWeightKilograms() {
        return this.mGrossWeightKilograms;
    }

    public float getVehicleHeightMeters() {
        return this.mVehicleHeightMeters;
    }

    public float getVehicleLengthMeters() {
        return this.mVehicleLengthMeters;
    }

    public float getVehicleWidthMeters() {
        return this.mVehicleWidthMeters;
    }

    public float getWheelbaseLengthMeters() {
        return this.mWheelbaseLengthMeters;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VehicleDimensions{mVehicleHeightMeters=");
        sb.append(this.mVehicleHeightMeters);
        sb.append(",mVehicleLengthMeters=");
        sb.append(this.mVehicleLengthMeters);
        sb.append(",mVehicleWidthMeters=");
        sb.append(this.mVehicleWidthMeters);
        sb.append(",mWheelbaseLengthMeters=");
        sb.append(this.mWheelbaseLengthMeters);
        sb.append(",mGrossWeightKilograms=");
        sb.append(this.mGrossWeightKilograms);
        sb.append(",mCargoVolumeCubicMeters=");
        sb.append(this.mCargoVolumeCubicMeters);
        sb.append(",mCargoLengthMeters=");
        sb.append(this.mCargoLengthMeters);
        sb.append(",mCargoWidthMeters=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.mCargoWidthMeters);
    }
}
