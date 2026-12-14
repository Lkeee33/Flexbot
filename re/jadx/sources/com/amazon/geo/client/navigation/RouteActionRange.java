package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class RouteActionRange {
    final Boolean mAfter;
    final Boolean mBefore;
    final Double mDistanceAfter;
    final Double mDistanceBefore;
    final Double mRadius;

    public RouteActionRange(Boolean bool, Boolean bool2, Double d2, Double d3, Double d4) {
        this.mAfter = bool;
        this.mBefore = bool2;
        this.mDistanceAfter = d2;
        this.mDistanceBefore = d3;
        this.mRadius = d4;
    }

    public Boolean getAfter() {
        return this.mAfter;
    }

    public Boolean getBefore() {
        return this.mBefore;
    }

    public Double getDistanceAfter() {
        return this.mDistanceAfter;
    }

    public Double getDistanceBefore() {
        return this.mDistanceBefore;
    }

    public Double getRadius() {
        return this.mRadius;
    }

    public String toString() {
        return "RouteActionRange{mAfter=" + this.mAfter + ",mBefore=" + this.mBefore + ",mDistanceAfter=" + this.mDistanceAfter + ",mDistanceBefore=" + this.mDistanceBefore + ",mRadius=" + this.mRadius + VectorFormat.DEFAULT_SUFFIX;
    }
}
