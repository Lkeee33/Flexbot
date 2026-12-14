package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.PositionListener;
import com.amazon.geo.client.navigation.PositionUpdate;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PositionListenerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/PositionListenerImpl;", "Lcom/amazon/geo/client/navigation/PositionListener;", "<init>", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/amazon/geo/routingv2/listeners/IPositionListener;", "onPositionUpdate", "", "positionUpdate", "Lcom/amazon/geo/client/navigation/PositionUpdate;", "addPositionListener", "listener", "removePositionListener", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PositionListenerImpl extends PositionListener {
    private final CopyOnWriteArrayList<IPositionListener> listeners = new CopyOnWriteArrayList<>();

    public final void addPositionListener(IPositionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.amazon.geo.client.navigation.PositionListener
    public void onPositionUpdate(PositionUpdate positionUpdate) {
        Intrinsics.checkNotNullParameter(positionUpdate, "positionUpdate");
        Iterator<IPositionListener> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onPositionUpdate(positionUpdate);
        }
    }

    public final void removePositionListener(IPositionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }
}
