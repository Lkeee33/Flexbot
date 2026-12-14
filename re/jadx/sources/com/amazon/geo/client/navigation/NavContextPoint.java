package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NavContextPoint {
    final NavContextType mNavContextType;
    final ArrayList<Double> mPoint;
    final StopSign mStopSign;
    final TrafficSignal mTrafficSignal;

    public NavContextPoint(NavContextType navContextType, ArrayList<Double> arrayList, StopSign stopSign, TrafficSignal trafficSignal) {
        this.mNavContextType = navContextType;
        this.mPoint = arrayList;
        this.mStopSign = stopSign;
        this.mTrafficSignal = trafficSignal;
    }

    public NavContextType getNavContextType() {
        return this.mNavContextType;
    }

    public ArrayList<Double> getPoint() {
        return this.mPoint;
    }

    public StopSign getStopSign() {
        return this.mStopSign;
    }

    public TrafficSignal getTrafficSignal() {
        return this.mTrafficSignal;
    }

    public String toString() {
        return "NavContextPoint{mNavContextType=" + this.mNavContextType + ",mPoint=" + this.mPoint + ",mStopSign=" + this.mStopSign + ",mTrafficSignal=" + this.mTrafficSignal + VectorFormat.DEFAULT_SUFFIX;
    }
}
