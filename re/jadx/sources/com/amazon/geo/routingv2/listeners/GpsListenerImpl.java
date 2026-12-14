package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.GpsListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GpsListenerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/GpsListenerImpl;", "Lcom/amazon/geo/client/navigation/GpsListener;", "<init>", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/amazon/geo/routingv2/listeners/IGpsListener;", "getListeners$GranTorino_ProdRelease", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "addGPSListener", "", "listener", "removeGPSListener", "onGpsSignalLost", "onGpsSignalFound", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GpsListenerImpl extends GpsListener {
    private final CopyOnWriteArrayList<IGpsListener> listeners = new CopyOnWriteArrayList<>();

    public final void addGPSListener(IGpsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final CopyOnWriteArrayList<IGpsListener> getListeners$GranTorino_ProdRelease() {
        return this.listeners;
    }

    @Override // com.amazon.geo.client.navigation.GpsListener
    public void onGpsSignalFound() {
        Iterator<IGpsListener> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onGpsSignalFound();
        }
    }

    @Override // com.amazon.geo.client.navigation.GpsListener
    public void onGpsSignalLost() {
        Iterator<IGpsListener> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onGpsSignalLost();
        }
    }

    public final void removeGPSListener(IGpsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }
}
