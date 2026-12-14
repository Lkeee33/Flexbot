package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class OnRoadEventsLocationCallback {
    public abstract void onError(OnRoadEventsError onRoadEventsError);

    public abstract void onSafetySuccess(OnRoadSafetyStatus onRoadSafetyStatus);

    public abstract void onSpeedLimitSuccess(OnRoadSpeedLimitStatus onRoadSpeedLimitStatus);
}
