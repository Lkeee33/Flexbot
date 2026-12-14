package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TripLeg {
    final DestSideOfStreet mDestinationSideOfStreet;
    final DestinationGeocodeType mDestinationType;
    final Double mEndBearing;
    final double mEndOffset;
    final InitialUtterance mInitialUtterance;
    final Boolean mIsUturnAtStart;
    final ArrayList<NavManeuver> mManeuvers;
    final ArrayList<NavStreetNames> mNames;
    final ArrayList<NavContextPoint> mNavContextPoints;
    final ArrayList<PointAction> mPointActions;
    final ArrayList<SafetyCue> mSafetyCues;
    final ArrayList<ArrayList<Double>> mShape;
    final Double mStartBearing;
    final double mStartOffset;
    final Double mTotalDistance;
    final Double mTotalTime;
    final Double mTotalTimeNoTraffic;
    final String mTripLegId;
    final NavWayfindingMode mWayfindingMode;

    public TripLeg(String str, Double d2, Double d3, DestinationGeocodeType destinationGeocodeType, NavWayfindingMode navWayfindingMode, Boolean bool, Double d4, Double d5, Double d6, InitialUtterance initialUtterance, ArrayList<NavManeuver> arrayList, ArrayList<ArrayList<Double>> arrayList2, ArrayList<NavStreetNames> arrayList3, ArrayList<PointAction> arrayList4, ArrayList<NavContextPoint> arrayList5, ArrayList<SafetyCue> arrayList6, double d7, double d8, DestSideOfStreet destSideOfStreet) {
        this.mTripLegId = str;
        this.mStartBearing = d2;
        this.mEndBearing = d3;
        this.mDestinationType = destinationGeocodeType;
        this.mWayfindingMode = navWayfindingMode;
        this.mIsUturnAtStart = bool;
        this.mTotalTime = d4;
        this.mTotalTimeNoTraffic = d5;
        this.mTotalDistance = d6;
        this.mInitialUtterance = initialUtterance;
        this.mManeuvers = arrayList;
        this.mShape = arrayList2;
        this.mNames = arrayList3;
        this.mPointActions = arrayList4;
        this.mNavContextPoints = arrayList5;
        this.mSafetyCues = arrayList6;
        this.mStartOffset = d7;
        this.mEndOffset = d8;
        this.mDestinationSideOfStreet = destSideOfStreet;
    }

    public DestSideOfStreet getDestinationSideOfStreet() {
        return this.mDestinationSideOfStreet;
    }

    public DestinationGeocodeType getDestinationType() {
        return this.mDestinationType;
    }

    public Double getEndBearing() {
        return this.mEndBearing;
    }

    public double getEndOffset() {
        return this.mEndOffset;
    }

    public InitialUtterance getInitialUtterance() {
        return this.mInitialUtterance;
    }

    public Boolean getIsUturnAtStart() {
        return this.mIsUturnAtStart;
    }

    public ArrayList<NavManeuver> getManeuvers() {
        return this.mManeuvers;
    }

    public ArrayList<NavStreetNames> getNames() {
        return this.mNames;
    }

    public ArrayList<NavContextPoint> getNavContextPoints() {
        return this.mNavContextPoints;
    }

    public ArrayList<PointAction> getPointActions() {
        return this.mPointActions;
    }

    public ArrayList<SafetyCue> getSafetyCues() {
        return this.mSafetyCues;
    }

    public ArrayList<ArrayList<Double>> getShape() {
        return this.mShape;
    }

    public Double getStartBearing() {
        return this.mStartBearing;
    }

    public double getStartOffset() {
        return this.mStartOffset;
    }

    public Double getTotalDistance() {
        return this.mTotalDistance;
    }

    public Double getTotalTime() {
        return this.mTotalTime;
    }

    public Double getTotalTimeNoTraffic() {
        return this.mTotalTimeNoTraffic;
    }

    public String getTripLegId() {
        return this.mTripLegId;
    }

    public NavWayfindingMode getWayfindingMode() {
        return this.mWayfindingMode;
    }

    public String toString() {
        return "TripLeg{mTripLegId=" + this.mTripLegId + ",mStartBearing=" + this.mStartBearing + ",mEndBearing=" + this.mEndBearing + ",mDestinationType=" + this.mDestinationType + ",mWayfindingMode=" + this.mWayfindingMode + ",mIsUturnAtStart=" + this.mIsUturnAtStart + ",mTotalTime=" + this.mTotalTime + ",mTotalTimeNoTraffic=" + this.mTotalTimeNoTraffic + ",mTotalDistance=" + this.mTotalDistance + ",mInitialUtterance=" + this.mInitialUtterance + ",mManeuvers=" + this.mManeuvers + ",mShape=" + this.mShape + ",mNames=" + this.mNames + ",mPointActions=" + this.mPointActions + ",mNavContextPoints=" + this.mNavContextPoints + ",mSafetyCues=" + this.mSafetyCues + ",mStartOffset=" + this.mStartOffset + ",mEndOffset=" + this.mEndOffset + ",mDestinationSideOfStreet=" + this.mDestinationSideOfStreet + VectorFormat.DEFAULT_SUFFIX;
    }
}
