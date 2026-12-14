package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.ScheduleListener;
import com.amazon.geo.client.navigation.ScheduleUpdate;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduleListenerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/ScheduleListenerImpl;", "Lcom/amazon/geo/client/navigation/ScheduleListener;", "<init>", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/amazon/geo/routingv2/listeners/IScheduleListener;", "getListeners$GranTorino_ProdRelease", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "setListeners$GranTorino_ProdRelease", "(Ljava/util/concurrent/CopyOnWriteArraySet;)V", "addScheduleListener", "", "listener", "removeScheduleListener", "onScheduleUpdate", "scheduleUpdate", "Lcom/amazon/geo/client/navigation/ScheduleUpdate;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScheduleListenerImpl extends ScheduleListener {
    private CopyOnWriteArraySet<IScheduleListener> listeners = new CopyOnWriteArraySet<>();

    public final void addScheduleListener(IScheduleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final CopyOnWriteArraySet<IScheduleListener> getListeners$GranTorino_ProdRelease() {
        return this.listeners;
    }

    @Override // com.amazon.geo.client.navigation.ScheduleListener
    public void onScheduleUpdate(ScheduleUpdate scheduleUpdate) {
        Intrinsics.checkNotNullParameter(scheduleUpdate, "scheduleUpdate");
        Iterator<IScheduleListener> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onScheduleUpdate(scheduleUpdate);
        }
    }

    public final void removeScheduleListener(IScheduleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public final void setListeners$GranTorino_ProdRelease(CopyOnWriteArraySet<IScheduleListener> copyOnWriteArraySet) {
        Intrinsics.checkNotNullParameter(copyOnWriteArraySet, "<set-?>");
        this.listeners = copyOnWriteArraySet;
    }
}
