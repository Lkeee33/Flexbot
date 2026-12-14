package com.amazon.majixplatform.external;

import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsCrashListenersTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/external/MapsCrashListenersTracker;", "", "listeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/amazon/majixplatform/external/MapsCrashListener;", "getListeners", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "addListener", "", "mapsCrashListener", "removeListener", "onAppCrashed", "ex", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsCrashListenersTracker {
    void addListener(MapsCrashListener mapsCrashListener);

    CopyOnWriteArraySet<MapsCrashListener> getListeners();

    void onAppCrashed(Throwable ex);

    void removeListener(MapsCrashListener mapsCrashListener);
}
