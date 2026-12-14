package com.amazon.geo.routingv2.eventinterface;

import com.amazon.geo.routingv2.eventinterface.events.SpeedLimit;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationEventBroadcaster.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/eventinterface/NavigationEventBroadcaster;", "", "registerListener", "", "listener", "Lcom/amazon/geo/routingv2/eventinterface/NavigationEventListener;", "unregisterListener", "getLastKnownSpeedLimit", "Lcom/amazon/geo/routingv2/eventinterface/events/SpeedLimit;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavigationEventBroadcaster {
    SpeedLimit getLastKnownSpeedLimit();

    void registerListener(NavigationEventListener listener);

    void unregisterListener(NavigationEventListener listener);
}
