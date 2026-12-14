package com.amazon.majixplatform.internal;

import com.amazon.majixplatform.external.MapsCrashListener;
import com.amazon.majixplatform.external.MapsCrashListenersTracker;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsCrashListenersTrackerImpl.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/amazon/majixplatform/internal/MapsCrashListenersTrackerImpl;", "Lcom/amazon/majixplatform/external/MapsCrashListenersTracker;", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/amazon/majixplatform/external/MapsCrashListener;", "<init>", "(Ljava/util/concurrent/CopyOnWriteArraySet;)V", "getListeners", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "addListener", "", "mapsCrashListener", "removeListener", "onAppCrashed", "ex", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsCrashListenersTrackerImpl implements MapsCrashListenersTracker {
    private final CopyOnWriteArraySet<MapsCrashListener> listeners;

    /* JADX WARN: Multi-variable type inference failed */
    public MapsCrashListenersTrackerImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MapsCrashListenersTrackerImpl(CopyOnWriteArraySet<MapsCrashListener> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.listeners = listeners;
    }

    public /* synthetic */ MapsCrashListenersTrackerImpl(CopyOnWriteArraySet copyOnWriteArraySet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new CopyOnWriteArraySet() : copyOnWriteArraySet);
    }

    @Override // com.amazon.majixplatform.external.MapsCrashListenersTracker
    public void addListener(MapsCrashListener mapsCrashListener) {
        Intrinsics.checkNotNullParameter(mapsCrashListener, "mapsCrashListener");
        getListeners().add(mapsCrashListener);
    }

    @Override // com.amazon.majixplatform.external.MapsCrashListenersTracker
    public CopyOnWriteArraySet<MapsCrashListener> getListeners() {
        return this.listeners;
    }

    @Override // com.amazon.majixplatform.external.MapsCrashListenersTracker
    public void onAppCrashed(Throwable ex) {
        Iterator<T> it = getListeners().iterator();
        while (it.hasNext()) {
            ((MapsCrashListener) it.next()).onAppCrashed(ex);
        }
    }

    @Override // com.amazon.majixplatform.external.MapsCrashListenersTracker
    public void removeListener(MapsCrashListener mapsCrashListener) {
        Intrinsics.checkNotNullParameter(mapsCrashListener, "mapsCrashListener");
        getListeners().remove(mapsCrashListener);
    }
}
