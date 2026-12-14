package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class OnRoadSafetyCuesListener {
    public abstract void safetyStatusChanged(OnRoadSafetyStatus onRoadSafetyStatus, OnRoadSafetyStatus onRoadSafetyStatus2);

    public abstract void safetyStatusError(OnRoadEventsError onRoadEventsError);
}
