package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.RerouteListener;
import com.amazon.geo.client.navigation.RerouteUpdate;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RerouteListenerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/RerouteListenerImpl;", "Lcom/amazon/geo/client/navigation/RerouteListener;", "<init>", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/amazon/geo/routingv2/listeners/IRerouteListener;", "getListeners$GranTorino_ProdRelease", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "onRerouteUpdate", "", "rerouteUpdate", "Lcom/amazon/geo/client/navigation/RerouteUpdate;", "addRerouteListener", "listener", "removeRerouteListener", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RerouteListenerImpl extends RerouteListener {
    private final CopyOnWriteArrayList<IRerouteListener> listeners = new CopyOnWriteArrayList<>();

    public final void addRerouteListener(IRerouteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final CopyOnWriteArrayList<IRerouteListener> getListeners$GranTorino_ProdRelease() {
        return this.listeners;
    }

    @Override // com.amazon.geo.client.navigation.RerouteListener
    public void onRerouteUpdate(RerouteUpdate rerouteUpdate) {
        Intrinsics.checkNotNullParameter(rerouteUpdate, "rerouteUpdate");
        Iterator<IRerouteListener> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onRerouteUpdate(rerouteUpdate);
        }
    }

    public final void removeRerouteListener(IRerouteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }
}
