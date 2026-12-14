package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.GPSLocation;
import com.amazon.geo.client.navigation.LocationListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationListenerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/LocationListenerImpl;", "Lcom/amazon/geo/client/navigation/LocationListener;", "<init>", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/amazon/geo/routingv2/listeners/ILocationListener;", "onLocationUpdate", "", "locationUpdate", "Lcom/amazon/geo/client/navigation/GPSLocation;", "addLocationListener", "listener", "removeLocationListener", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationListenerImpl extends LocationListener {
    private final CopyOnWriteArrayList<ILocationListener> listeners = new CopyOnWriteArrayList<>();

    public final void addLocationListener(ILocationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.amazon.geo.client.navigation.LocationListener
    public void onLocationUpdate(GPSLocation locationUpdate) {
        Intrinsics.checkNotNullParameter(locationUpdate, "locationUpdate");
        Iterator<ILocationListener> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onLocationUpdate(locationUpdate);
        }
    }

    public final void removeLocationListener(ILocationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }
}
