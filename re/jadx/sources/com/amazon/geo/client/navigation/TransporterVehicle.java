package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TransporterVehicle {
    final VehicleDimensions mDimensions;
    final VehicleDrivetrain mDrivetrain;
    final boolean mIsAutonomous;
    final boolean mIsCommercial;
    final VehicleServiceTier mServiceTier;
    final String mVehicleId;

    public TransporterVehicle(String str, VehicleDrivetrain vehicleDrivetrain, VehicleDimensions vehicleDimensions, boolean z2, boolean z3, VehicleServiceTier vehicleServiceTier) {
        this.mVehicleId = str;
        this.mDrivetrain = vehicleDrivetrain;
        this.mDimensions = vehicleDimensions;
        this.mIsCommercial = z2;
        this.mIsAutonomous = z3;
        this.mServiceTier = vehicleServiceTier;
    }

    public VehicleDimensions getDimensions() {
        return this.mDimensions;
    }

    public VehicleDrivetrain getDrivetrain() {
        return this.mDrivetrain;
    }

    public boolean getIsAutonomous() {
        return this.mIsAutonomous;
    }

    public boolean getIsCommercial() {
        return this.mIsCommercial;
    }

    public VehicleServiceTier getServiceTier() {
        return this.mServiceTier;
    }

    public String getVehicleId() {
        return this.mVehicleId;
    }

    public String toString() {
        return "TransporterVehicle{mVehicleId=" + this.mVehicleId + ",mDrivetrain=" + this.mDrivetrain + ",mDimensions=" + this.mDimensions + ",mIsCommercial=" + this.mIsCommercial + ",mIsAutonomous=" + this.mIsAutonomous + ",mServiceTier=" + this.mServiceTier + VectorFormat.DEFAULT_SUFFIX;
    }
}
