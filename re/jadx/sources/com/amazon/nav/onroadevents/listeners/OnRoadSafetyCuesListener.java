package com.amazon.nav.onroadevents.listeners;

import com.amazon.nav.onroadevents.OnRoadEventsError;
import com.amazon.nav.onroadevents.OnRoadSafetyStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnRoadSafetyCuesListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nav/onroadevents/listeners/OnRoadSafetyCuesListener;", "", "safetyStatusChanged", "", "oldStatus", "Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus;", "newStatus", "safetyStatusError", "error", "Lcom/amazon/nav/onroadevents/OnRoadEventsError;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnRoadSafetyCuesListener {
    void safetyStatusChanged(OnRoadSafetyStatus oldStatus, OnRoadSafetyStatus newStatus);

    void safetyStatusError(OnRoadEventsError error);
}
