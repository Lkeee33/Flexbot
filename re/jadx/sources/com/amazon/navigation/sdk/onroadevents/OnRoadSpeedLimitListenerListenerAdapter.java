package com.amazon.navigation.sdk.onroadevents;

import com.amazon.nav.onroadevents.OnRoadEventsError;
import com.amazon.nav.onroadevents.OnRoadSpeedLimitStatus;
import com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnRoadEventsManagerAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/navigation/sdk/onroadevents/OnRoadSpeedLimitListenerListenerAdapter;", "Lcom/amazon/nav/onroadevents/listeners/OnRoadSpeedLimitListener;", "sdkAdaptee", "<init>", "(Lcom/amazon/nav/onroadevents/listeners/OnRoadSpeedLimitListener;)V", "speedLimitStatusUpdated", "", "status", "Lcom/amazon/nav/onroadevents/OnRoadSpeedLimitStatus;", "speedLimitStatusError", "error", "Lcom/amazon/nav/onroadevents/OnRoadEventsError;", "NavigationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class OnRoadSpeedLimitListenerListenerAdapter implements OnRoadSpeedLimitListener {
    private final OnRoadSpeedLimitListener sdkAdaptee;

    public OnRoadSpeedLimitListenerListenerAdapter(OnRoadSpeedLimitListener sdkAdaptee) {
        Intrinsics.checkNotNullParameter(sdkAdaptee, "sdkAdaptee");
        this.sdkAdaptee = sdkAdaptee;
    }

    @Override // com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener
    public void speedLimitStatusError(OnRoadEventsError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.sdkAdaptee.speedLimitStatusError(error);
    }

    @Override // com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener
    public void speedLimitStatusUpdated(OnRoadSpeedLimitStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.sdkAdaptee.speedLimitStatusUpdated(status);
    }
}
