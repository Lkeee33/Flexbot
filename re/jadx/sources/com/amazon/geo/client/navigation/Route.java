package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Route {
    final String mApiResponse;
    final ApiDataSource mApiSource;
    final ArrayList<ContextualPoint> mContextPoints;
    final DestinationSideOfStreet mDestinationSideOfStreet;
    final DestinationSideOfStreet mDestinationSideOfStreetFromGuidanceResponse;
    final boolean mDidUseAlternateStartAsOrigin;
    final String mIdentifier;
    final InitialUtterance mInitialUtterance;
    final boolean mIsUturnAtStart;
    final ArrayList<Maneuver> mManeuvers;
    final ArrayList<Coordinate> mPolyline;
    final RouteRequest mRequest;
    final String mRequestId;
    final String mResponseId;
    final ArrayList<ECSafetyCue> mSafetyCues;
    final double mStartCourse;
    final double mTotalDistance;
    final double mTotalTime;
    final String mTrackerMode;
    final ArrayList<TrafficSegment> mTrafficSegments;
    final String mTripId;
    final WayfindingMode mWayfindingMode;

    public Route(String str, InitialUtterance initialUtterance, ArrayList<Maneuver> arrayList, ArrayList<Coordinate> arrayList2, ArrayList<TrafficSegment> arrayList3, ArrayList<ContextualPoint> arrayList4, ArrayList<ECSafetyCue> arrayList5, double d2, double d3, double d4, DestinationSideOfStreet destinationSideOfStreet, String str2, ApiDataSource apiDataSource, String str3, String str4, RouteRequest routeRequest, String str5, String str6, boolean z2, WayfindingMode wayfindingMode, DestinationSideOfStreet destinationSideOfStreet2, boolean z3) {
        this.mTrackerMode = str;
        this.mInitialUtterance = initialUtterance;
        this.mManeuvers = arrayList;
        this.mPolyline = arrayList2;
        this.mTrafficSegments = arrayList3;
        this.mContextPoints = arrayList4;
        this.mSafetyCues = arrayList5;
        this.mStartCourse = d2;
        this.mTotalDistance = d3;
        this.mTotalTime = d4;
        this.mDestinationSideOfStreet = destinationSideOfStreet;
        this.mApiResponse = str2;
        this.mApiSource = apiDataSource;
        this.mTripId = str3;
        this.mRequestId = str4;
        this.mRequest = routeRequest;
        this.mIdentifier = str5;
        this.mResponseId = str6;
        this.mIsUturnAtStart = z2;
        this.mWayfindingMode = wayfindingMode;
        this.mDestinationSideOfStreetFromGuidanceResponse = destinationSideOfStreet2;
        this.mDidUseAlternateStartAsOrigin = z3;
    }

    public String getApiResponse() {
        return this.mApiResponse;
    }

    public ApiDataSource getApiSource() {
        return this.mApiSource;
    }

    public ArrayList<ContextualPoint> getContextPoints() {
        return this.mContextPoints;
    }

    public DestinationSideOfStreet getDestinationSideOfStreet() {
        return this.mDestinationSideOfStreet;
    }

    public DestinationSideOfStreet getDestinationSideOfStreetFromGuidanceResponse() {
        return this.mDestinationSideOfStreetFromGuidanceResponse;
    }

    public boolean getDidUseAlternateStartAsOrigin() {
        return this.mDidUseAlternateStartAsOrigin;
    }

    public String getIdentifier() {
        return this.mIdentifier;
    }

    public InitialUtterance getInitialUtterance() {
        return this.mInitialUtterance;
    }

    public boolean getIsUturnAtStart() {
        return this.mIsUturnAtStart;
    }

    public ArrayList<Maneuver> getManeuvers() {
        return this.mManeuvers;
    }

    public ArrayList<Coordinate> getPolyline() {
        return this.mPolyline;
    }

    public RouteRequest getRequest() {
        return this.mRequest;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public String getResponseId() {
        return this.mResponseId;
    }

    public ArrayList<ECSafetyCue> getSafetyCues() {
        return this.mSafetyCues;
    }

    public double getStartCourse() {
        return this.mStartCourse;
    }

    public double getTotalDistance() {
        return this.mTotalDistance;
    }

    public double getTotalTime() {
        return this.mTotalTime;
    }

    public String getTrackerMode() {
        return this.mTrackerMode;
    }

    public ArrayList<TrafficSegment> getTrafficSegments() {
        return this.mTrafficSegments;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public WayfindingMode getWayfindingMode() {
        return this.mWayfindingMode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Route{mTrackerMode=");
        sb.append(this.mTrackerMode);
        sb.append(",mInitialUtterance=");
        sb.append(this.mInitialUtterance);
        sb.append(",mManeuvers=");
        sb.append(this.mManeuvers);
        sb.append(",mPolyline=");
        sb.append(this.mPolyline);
        sb.append(",mTrafficSegments=");
        sb.append(this.mTrafficSegments);
        sb.append(",mContextPoints=");
        sb.append(this.mContextPoints);
        sb.append(",mSafetyCues=");
        sb.append(this.mSafetyCues);
        sb.append(",mStartCourse=");
        sb.append(this.mStartCourse);
        sb.append(",mTotalDistance=");
        sb.append(this.mTotalDistance);
        sb.append(",mTotalTime=");
        sb.append(this.mTotalTime);
        sb.append(",mDestinationSideOfStreet=");
        sb.append(this.mDestinationSideOfStreet);
        sb.append(",mApiResponse=");
        sb.append(this.mApiResponse);
        sb.append(",mApiSource=");
        sb.append(this.mApiSource);
        sb.append(",mTripId=");
        sb.append(this.mTripId);
        sb.append(",mRequestId=");
        sb.append(this.mRequestId);
        sb.append(",mRequest=");
        sb.append(this.mRequest);
        sb.append(",mIdentifier=");
        sb.append(this.mIdentifier);
        sb.append(",mResponseId=");
        sb.append(this.mResponseId);
        sb.append(",mIsUturnAtStart=");
        sb.append(this.mIsUturnAtStart);
        sb.append(",mWayfindingMode=");
        sb.append(this.mWayfindingMode);
        sb.append(",mDestinationSideOfStreetFromGuidanceResponse=");
        sb.append(this.mDestinationSideOfStreetFromGuidanceResponse);
        sb.append(",mDidUseAlternateStartAsOrigin=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mDidUseAlternateStartAsOrigin, VectorFormat.DEFAULT_SUFFIX);
    }
}
