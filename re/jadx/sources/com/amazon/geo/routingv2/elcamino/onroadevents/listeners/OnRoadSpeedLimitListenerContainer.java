package com.amazon.geo.routingv2.elcamino.onroadevents.listeners;

import com.amazon.geo.client.navigation.OnRoadEventsError;
import com.amazon.geo.client.navigation.OnRoadSpeedLimitListener;
import com.amazon.geo.client.navigation.OnRoadSpeedLimitStatus;
import com.amazon.geo.routingv2.util.NavSDKUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnRoadSpeedLimitListenerContainer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/onroadevents/listeners/OnRoadSpeedLimitListenerContainer;", "Lcom/amazon/geo/client/navigation/OnRoadSpeedLimitListener;", "externalListener", "Lcom/amazon/nav/onroadevents/listeners/OnRoadSpeedLimitListener;", "<init>", "(Lcom/amazon/nav/onroadevents/listeners/OnRoadSpeedLimitListener;)V", "Ljava/lang/ref/WeakReference;", "getExternalListener", "()Ljava/lang/ref/WeakReference;", "speedLimitStatusUpdated", "", "status", "Lcom/amazon/geo/client/navigation/OnRoadSpeedLimitStatus;", "speedLimitStatusError", "error", "Lcom/amazon/geo/client/navigation/OnRoadEventsError;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OnRoadSpeedLimitListenerContainer extends OnRoadSpeedLimitListener {
    private final WeakReference<com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener> externalListener;

    public OnRoadSpeedLimitListenerContainer(com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener externalListener) {
        Intrinsics.checkNotNullParameter(externalListener, "externalListener");
        this.externalListener = new WeakReference<>(externalListener);
    }

    public final WeakReference<com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener> getExternalListener() {
        return this.externalListener;
    }

    @Override // com.amazon.geo.client.navigation.OnRoadSpeedLimitListener
    public void speedLimitStatusError(OnRoadEventsError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener onRoadSpeedLimitListener = this.externalListener.get();
        if (onRoadSpeedLimitListener != null) {
            onRoadSpeedLimitListener.speedLimitStatusError(NavSDKUtils.INSTANCE.toNavOnRoadEventsError(error));
        }
    }

    @Override // com.amazon.geo.client.navigation.OnRoadSpeedLimitListener
    public void speedLimitStatusUpdated(OnRoadSpeedLimitStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener onRoadSpeedLimitListener = this.externalListener.get();
        if (onRoadSpeedLimitListener != null) {
            onRoadSpeedLimitListener.speedLimitStatusUpdated(NavSDKUtils.INSTANCE.toNavOnRoadSpeedLimitStatus(status));
        }
    }
}
