package com.amazon.rabbit.android.data.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/TimeObserver;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "observerTimers", "", "", "Ljava/util/Timer;", "getObserverTimers", "()Ljava/util/Map;", "setObserverTimers", "(Ljava/util/Map;)V", "scheduleTimer", "", "timeInMillis", "", "id", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function0;", "removeTimer", "clearAllTimers", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeObserver {
    public static final int $stable = 8;
    private Map<String, Timer> observerTimers;
    private final WeblabManager weblabManager;

    @Inject
    public TimeObserver(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
        this.observerTimers = new LinkedHashMap();
    }

    public final void clearAllTimers() {
        Iterator<T> it = this.observerTimers.values().iterator();
        while (it.hasNext()) {
            ((Timer) it.next()).cancel();
        }
        this.observerTimers.clear();
    }

    public final Map<String, Timer> getObserverTimers() {
        return this.observerTimers;
    }

    public final void removeTimer(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Timer timer = this.observerTimers.get(id);
        if (timer != null) {
            timer.cancel();
        }
        this.observerTimers.remove(id);
    }

    public final void scheduleTimer(long timeInMillis, String id, final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Timer timer = new Timer();
        timer.schedule(new TimerTask() { // from class: com.amazon.rabbit.android.data.manager.TimeObserver.scheduleTimer.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                callback.invoke();
                timer.cancel();
            }
        }, timeInMillis);
        this.observerTimers.put(id, timer);
    }

    public final void setObserverTimers(Map<String, Timer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.observerTimers = map;
    }
}
