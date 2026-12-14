package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class OnRoadEventsStatus {
    final OnRoadEventsError mSafetyErrorStatus;
    final OnRoadSafetyStatus mSafetyStatus;
    final OnRoadEventsError mSpeedLimitErrorStatus;
    final OnRoadSpeedLimitStatus mSpeedLimitStatus;

    public OnRoadEventsStatus(OnRoadSafetyStatus onRoadSafetyStatus, OnRoadEventsError onRoadEventsError, OnRoadSpeedLimitStatus onRoadSpeedLimitStatus, OnRoadEventsError onRoadEventsError2) {
        this.mSafetyStatus = onRoadSafetyStatus;
        this.mSafetyErrorStatus = onRoadEventsError;
        this.mSpeedLimitStatus = onRoadSpeedLimitStatus;
        this.mSpeedLimitErrorStatus = onRoadEventsError2;
    }

    public OnRoadEventsError getSafetyErrorStatus() {
        return this.mSafetyErrorStatus;
    }

    public OnRoadSafetyStatus getSafetyStatus() {
        return this.mSafetyStatus;
    }

    public OnRoadEventsError getSpeedLimitErrorStatus() {
        return this.mSpeedLimitErrorStatus;
    }

    public OnRoadSpeedLimitStatus getSpeedLimitStatus() {
        return this.mSpeedLimitStatus;
    }

    public String toString() {
        return "OnRoadEventsStatus{mSafetyStatus=" + this.mSafetyStatus + ",mSafetyErrorStatus=" + this.mSafetyErrorStatus + ",mSpeedLimitStatus=" + this.mSpeedLimitStatus + ",mSpeedLimitErrorStatus=" + this.mSpeedLimitErrorStatus + VectorFormat.DEFAULT_SUFFIX;
    }
}
