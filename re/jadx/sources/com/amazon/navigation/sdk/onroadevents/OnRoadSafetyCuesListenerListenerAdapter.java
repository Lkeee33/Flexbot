package com.amazon.navigation.sdk.onroadevents;

import com.amazon.nav.onroadevents.OnRoadEventsError;
import com.amazon.nav.onroadevents.OnRoadSafetyStatus;
import com.amazon.nav.onroadevents.listeners.OnRoadSafetyCuesListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnRoadEventsManagerAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/navigation/sdk/onroadevents/OnRoadSafetyCuesListenerListenerAdapter;", "Lcom/amazon/nav/onroadevents/listeners/OnRoadSafetyCuesListener;", "sdkAdaptee", "<init>", "(Lcom/amazon/nav/onroadevents/listeners/OnRoadSafetyCuesListener;)V", "safetyStatusChanged", "", "oldStatus", "Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus;", "newStatus", "safetyStatusError", "error", "Lcom/amazon/nav/onroadevents/OnRoadEventsError;", "NavigationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class OnRoadSafetyCuesListenerListenerAdapter implements OnRoadSafetyCuesListener {
    private final OnRoadSafetyCuesListener sdkAdaptee;

    public OnRoadSafetyCuesListenerListenerAdapter(OnRoadSafetyCuesListener sdkAdaptee) {
        Intrinsics.checkNotNullParameter(sdkAdaptee, "sdkAdaptee");
        this.sdkAdaptee = sdkAdaptee;
    }

    @Override // com.amazon.nav.onroadevents.listeners.OnRoadSafetyCuesListener
    public void safetyStatusChanged(OnRoadSafetyStatus oldStatus, OnRoadSafetyStatus newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        this.sdkAdaptee.safetyStatusChanged(oldStatus, newStatus);
    }

    @Override // com.amazon.nav.onroadevents.listeners.OnRoadSafetyCuesListener
    public void safetyStatusError(OnRoadEventsError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.sdkAdaptee.safetyStatusError(error);
    }
}
