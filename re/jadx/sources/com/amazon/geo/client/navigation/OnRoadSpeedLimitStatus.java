package com.amazon.geo.client.navigation;

import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class OnRoadSpeedLimitStatus {
    final boolean mIsNavigating;
    final GPSLocation mLocation;
    final ECRoadNetworkLocation mSnappedLocation;
    final SpeedLimitDataSource mSource;
    final Date mTimestamp;
    final SpeedLimitUpdate mUpdate;

    public OnRoadSpeedLimitStatus(Date date, GPSLocation gPSLocation, ECRoadNetworkLocation eCRoadNetworkLocation, boolean z2, SpeedLimitDataSource speedLimitDataSource, SpeedLimitUpdate speedLimitUpdate) {
        this.mTimestamp = date;
        this.mLocation = gPSLocation;
        this.mSnappedLocation = eCRoadNetworkLocation;
        this.mIsNavigating = z2;
        this.mSource = speedLimitDataSource;
        this.mUpdate = speedLimitUpdate;
    }

    public boolean getIsNavigating() {
        return this.mIsNavigating;
    }

    public GPSLocation getLocation() {
        return this.mLocation;
    }

    public ECRoadNetworkLocation getSnappedLocation() {
        return this.mSnappedLocation;
    }

    public SpeedLimitDataSource getSource() {
        return this.mSource;
    }

    public Date getTimestamp() {
        return this.mTimestamp;
    }

    public SpeedLimitUpdate getUpdate() {
        return this.mUpdate;
    }

    public String toString() {
        return "OnRoadSpeedLimitStatus{mTimestamp=" + this.mTimestamp + ",mLocation=" + this.mLocation + ",mSnappedLocation=" + this.mSnappedLocation + ",mIsNavigating=" + this.mIsNavigating + ",mSource=" + this.mSource + ",mUpdate=" + this.mUpdate + VectorFormat.DEFAULT_SUFFIX;
    }
}
