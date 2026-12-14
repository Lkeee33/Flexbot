package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class OnRoadSpeedLimitListener {
    public abstract void speedLimitStatusError(OnRoadEventsError onRoadEventsError);

    public abstract void speedLimitStatusUpdated(OnRoadSpeedLimitStatus onRoadSpeedLimitStatus);
}
