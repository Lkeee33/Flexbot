package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ContextualPoint {
    final Coordinate mPoint;
    final ECStopSign mStopSign;
    final ECTrafficSignal mTrafficSignal;
    final ECNavContextType mType;

    public ContextualPoint(Coordinate coordinate, ECNavContextType eCNavContextType, ECStopSign eCStopSign, ECTrafficSignal eCTrafficSignal) {
        this.mPoint = coordinate;
        this.mType = eCNavContextType;
        this.mStopSign = eCStopSign;
        this.mTrafficSignal = eCTrafficSignal;
    }

    public Coordinate getPoint() {
        return this.mPoint;
    }

    public ECStopSign getStopSign() {
        return this.mStopSign;
    }

    public ECTrafficSignal getTrafficSignal() {
        return this.mTrafficSignal;
    }

    public ECNavContextType getType() {
        return this.mType;
    }

    public String toString() {
        return "ContextualPoint{mPoint=" + this.mPoint + ",mType=" + this.mType + ",mStopSign=" + this.mStopSign + ",mTrafficSignal=" + this.mTrafficSignal + VectorFormat.DEFAULT_SUFFIX;
    }
}
