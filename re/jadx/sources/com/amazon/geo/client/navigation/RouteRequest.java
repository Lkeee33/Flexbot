package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RouteRequest {
    final String mAccessToken;
    final RouteRequestPosition mDestination;
    final String mDestinationBuildingOutline;
    final String mGcConfigurationJson;
    final double mHybridModeDelay;
    final Boolean mIsManualRetry;
    final String mLanguage;
    final ArrayList<GPSLocation> mLocationTraces;
    final boolean mOfflineEnabled;
    final ECPlannedStop mPlannedStop;
    final RoutePrefetchDisqualifyReason mPrefetchDisqualifyReason;
    final RouteRequestReason mReason;
    final ArrayList<RouteRequestPosition> mRemainingDestinations;
    final String mRequestId;
    final ECRouteOriginConfig mRouteOriginConfig;
    final RouteRequestSubReason mRouteRequestSubReason;
    final Integer mShapeOnlyStart;
    final RouteRequestPosition mSource;
    final Transporter mTransporter;
    final String mTripId;
    final MeasurementUnit mUnits;
    final Boolean mUseAllStops;
    final String mUserId;
    final Double mVehicleHeading;
    final WayfindingMode mWayfindingMode;

    public RouteRequest(String str, String str2, RouteRequestPosition routeRequestPosition, RouteRequestPosition routeRequestPosition2, MeasurementUnit measurementUnit, WayfindingMode wayfindingMode, String str3, String str4, boolean z2, double d2, String str5, String str6, Double d3, ArrayList<GPSLocation> arrayList, RouteRequestReason routeRequestReason, RouteRequestSubReason routeRequestSubReason, ArrayList<RouteRequestPosition> arrayList2, ECPlannedStop eCPlannedStop, Boolean bool, Integer num, ECRouteOriginConfig eCRouteOriginConfig, Transporter transporter, RoutePrefetchDisqualifyReason routePrefetchDisqualifyReason, Boolean bool2, String str7) {
        this.mTripId = str;
        this.mRequestId = str2;
        this.mSource = routeRequestPosition;
        this.mDestination = routeRequestPosition2;
        this.mUnits = measurementUnit;
        this.mWayfindingMode = wayfindingMode;
        this.mGcConfigurationJson = str3;
        this.mLanguage = str4;
        this.mOfflineEnabled = z2;
        this.mHybridModeDelay = d2;
        this.mUserId = str5;
        this.mAccessToken = str6;
        this.mVehicleHeading = d3;
        this.mLocationTraces = arrayList;
        this.mReason = routeRequestReason;
        this.mRouteRequestSubReason = routeRequestSubReason;
        this.mRemainingDestinations = arrayList2;
        this.mPlannedStop = eCPlannedStop;
        this.mUseAllStops = bool;
        this.mShapeOnlyStart = num;
        this.mRouteOriginConfig = eCRouteOriginConfig;
        this.mTransporter = transporter;
        this.mPrefetchDisqualifyReason = routePrefetchDisqualifyReason;
        this.mIsManualRetry = bool2;
        this.mDestinationBuildingOutline = str7;
    }

    public String getAccessToken() {
        return this.mAccessToken;
    }

    public RouteRequestPosition getDestination() {
        return this.mDestination;
    }

    public String getDestinationBuildingOutline() {
        return this.mDestinationBuildingOutline;
    }

    public String getGcConfigurationJson() {
        return this.mGcConfigurationJson;
    }

    public double getHybridModeDelay() {
        return this.mHybridModeDelay;
    }

    public Boolean getIsManualRetry() {
        return this.mIsManualRetry;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public ArrayList<GPSLocation> getLocationTraces() {
        return this.mLocationTraces;
    }

    public boolean getOfflineEnabled() {
        return this.mOfflineEnabled;
    }

    public ECPlannedStop getPlannedStop() {
        return this.mPlannedStop;
    }

    public RoutePrefetchDisqualifyReason getPrefetchDisqualifyReason() {
        return this.mPrefetchDisqualifyReason;
    }

    public RouteRequestReason getReason() {
        return this.mReason;
    }

    public ArrayList<RouteRequestPosition> getRemainingDestinations() {
        return this.mRemainingDestinations;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public ECRouteOriginConfig getRouteOriginConfig() {
        return this.mRouteOriginConfig;
    }

    public RouteRequestSubReason getRouteRequestSubReason() {
        return this.mRouteRequestSubReason;
    }

    public Integer getShapeOnlyStart() {
        return this.mShapeOnlyStart;
    }

    public RouteRequestPosition getSource() {
        return this.mSource;
    }

    public Transporter getTransporter() {
        return this.mTransporter;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public MeasurementUnit getUnits() {
        return this.mUnits;
    }

    public Boolean getUseAllStops() {
        return this.mUseAllStops;
    }

    public String getUserId() {
        return this.mUserId;
    }

    public Double getVehicleHeading() {
        return this.mVehicleHeading;
    }

    public WayfindingMode getWayfindingMode() {
        return this.mWayfindingMode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RouteRequest{mTripId=");
        sb.append(this.mTripId);
        sb.append(",mRequestId=");
        sb.append(this.mRequestId);
        sb.append(",mSource=");
        sb.append(this.mSource);
        sb.append(",mDestination=");
        sb.append(this.mDestination);
        sb.append(",mUnits=");
        sb.append(this.mUnits);
        sb.append(",mWayfindingMode=");
        sb.append(this.mWayfindingMode);
        sb.append(",mGcConfigurationJson=");
        sb.append(this.mGcConfigurationJson);
        sb.append(",mLanguage=");
        sb.append(this.mLanguage);
        sb.append(",mOfflineEnabled=");
        sb.append(this.mOfflineEnabled);
        sb.append(",mHybridModeDelay=");
        sb.append(this.mHybridModeDelay);
        sb.append(",mUserId=");
        sb.append(this.mUserId);
        sb.append(",mAccessToken=");
        sb.append(this.mAccessToken);
        sb.append(",mVehicleHeading=");
        sb.append(this.mVehicleHeading);
        sb.append(",mLocationTraces=");
        sb.append(this.mLocationTraces);
        sb.append(",mReason=");
        sb.append(this.mReason);
        sb.append(",mRouteRequestSubReason=");
        sb.append(this.mRouteRequestSubReason);
        sb.append(",mRemainingDestinations=");
        sb.append(this.mRemainingDestinations);
        sb.append(",mPlannedStop=");
        sb.append(this.mPlannedStop);
        sb.append(",mUseAllStops=");
        sb.append(this.mUseAllStops);
        sb.append(",mShapeOnlyStart=");
        sb.append(this.mShapeOnlyStart);
        sb.append(",mRouteOriginConfig=");
        sb.append(this.mRouteOriginConfig);
        sb.append(",mTransporter=");
        sb.append(this.mTransporter);
        sb.append(",mPrefetchDisqualifyReason=");
        sb.append(this.mPrefetchDisqualifyReason);
        sb.append(",mIsManualRetry=");
        sb.append(this.mIsManualRetry);
        sb.append(",mDestinationBuildingOutline=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mDestinationBuildingOutline, VectorFormat.DEFAULT_SUFFIX);
    }
}
