package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECStaticLocation {
    final Double mDirection;
    final Coordinate mPointOnRoad;
    final Coordinate mTargetPoint;

    public ECStaticLocation(Coordinate coordinate, Double d2, Coordinate coordinate2) {
        this.mTargetPoint = coordinate;
        this.mDirection = d2;
        this.mPointOnRoad = coordinate2;
    }

    public Double getDirection() {
        return this.mDirection;
    }

    public Coordinate getPointOnRoad() {
        return this.mPointOnRoad;
    }

    public Coordinate getTargetPoint() {
        return this.mTargetPoint;
    }

    public String toString() {
        return "ECStaticLocation{mTargetPoint=" + this.mTargetPoint + ",mDirection=" + this.mDirection + ",mPointOnRoad=" + this.mPointOnRoad + VectorFormat.DEFAULT_SUFFIX;
    }
}
