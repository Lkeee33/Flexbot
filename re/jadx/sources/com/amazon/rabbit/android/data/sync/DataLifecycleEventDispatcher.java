package com.amazon.rabbit.android.data.sync;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataLifecycleEventDispatcher.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\tJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\tJ\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventDispatcher;", "", "", "Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventObserver;", "dataLifecycleEventObservers", "<init>", "(Ljava/util/Set;)V", "", "dispatchAppInitialized", "()V", "dispatchTransporterIdChange", "dispatchLogin", "dispatchOnDuty", "dispatchOffDuty", "dispatchWipe", "dispatchClearCache", "dispatchSwitchDevices", "dispatchUserInactive", "dispatchDeregister", "dispatchLogout", "Lcom/amazon/rabbit/android/data/sync/MemoryPressureEvent;", "event", "dispatchMemoryPressure", "(Lcom/amazon/rabbit/android/data/sync/MemoryPressureEvent;)V", "Ljava/util/Set;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DataLifecycleEventDispatcher {
    private static final String TAG = "DataLifecycleEventDispatcher";
    private final Set<DataLifecycleEventObserver> dataLifecycleEventObservers;
    public static final int $stable = 8;

    @Inject
    public DataLifecycleEventDispatcher(Set<DataLifecycleEventObserver> dataLifecycleEventObservers) {
        Intrinsics.checkNotNullParameter(dataLifecycleEventObservers, "dataLifecycleEventObservers");
        this.dataLifecycleEventObservers = dataLifecycleEventObservers;
    }

    public void dispatchAppInitialized() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onAppInitialized();
        }
    }

    public void dispatchClearCache() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onClearCache();
        }
    }

    public void dispatchDeregister() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onDeregister();
        }
    }

    public void dispatchLogin() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onLogin();
        }
    }

    public void dispatchLogout() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onLogout();
        }
    }

    public void dispatchMemoryPressure(MemoryPressureEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (DataLifecycleEventObserver dataLifecycleEventObserver : this.dataLifecycleEventObservers) {
            try {
                dataLifecycleEventObserver.onMemoryPressure(event);
            } catch (Exception e2) {
                RLog.e(TAG, "MemoryPressure observer failed: ".concat(dataLifecycleEventObserver.getClass().getSimpleName()), e2);
            }
        }
    }

    public void dispatchOffDuty() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onOffDuty();
        }
    }

    public void dispatchOnDuty() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onOnDuty();
        }
    }

    public void dispatchSwitchDevices() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onSwitchDevices();
        }
    }

    public void dispatchTransporterIdChange() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onTransporterIdChange();
        }
    }

    public void dispatchUserInactive() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onUserInactive();
        }
    }

    public void dispatchWipe() {
        Iterator<T> it = this.dataLifecycleEventObservers.iterator();
        while (it.hasNext()) {
            ((DataLifecycleEventObserver) it.next()).onWipe();
        }
    }
}
