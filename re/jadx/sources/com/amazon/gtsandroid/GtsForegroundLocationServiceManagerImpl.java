package com.amazon.gtsandroid;

import com.amazon.rabbit.android.data.sync.SntpClient;
import com.amazon.rabbit.android.location.LocationServiceListenerProvider;
import com.amazon.rabbit.android.log.RLog;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GtsForegroundLocationServiceManagerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/gtsandroid/GtsForegroundLocationServiceManagerImpl;", "Lcom/amazon/gtsandroid/GtsForegroundLocationServiceManager;", "sntpClient", "Lcom/amazon/rabbit/android/data/sync/SntpClient;", "locationServiceListenerProvider", "Lcom/amazon/rabbit/android/location/LocationServiceListenerProvider;", "schedulerObserveOn", "Lio/reactivex/rxjava3/core/Scheduler;", "schedulersSubscribeOn", "<init>", "(Lcom/amazon/rabbit/android/data/sync/SntpClient;Lcom/amazon/rabbit/android/location/LocationServiceListenerProvider;Lio/reactivex/rxjava3/core/Scheduler;Lio/reactivex/rxjava3/core/Scheduler;)V", "lastLocationOrRestartTime", "", "getLastLocationOrRestartTime", "()J", "setLastLocationOrRestartTime", "(J)V", "isForegroundServiceRunning", "", "()Z", "setForegroundServiceRunning", "(Z)V", "GeoTraceServiceAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GtsForegroundLocationServiceManagerImpl implements GtsForegroundLocationServiceManager {
    private volatile boolean isForegroundServiceRunning;
    private volatile long lastLocationOrRestartTime;

    @Inject
    public GtsForegroundLocationServiceManagerImpl(SntpClient sntpClient, LocationServiceListenerProvider locationServiceListenerProvider, Scheduler schedulerObserveOn, Scheduler schedulersSubscribeOn) {
        Intrinsics.checkNotNullParameter(sntpClient, "sntpClient");
        Intrinsics.checkNotNullParameter(locationServiceListenerProvider, "locationServiceListenerProvider");
        Intrinsics.checkNotNullParameter(schedulerObserveOn, "schedulerObserveOn");
        Intrinsics.checkNotNullParameter(schedulersSubscribeOn, "schedulersSubscribeOn");
        locationServiceListenerProvider.getLocationServiceRunningObservable().observeOn(schedulerObserveOn).subscribeOn(schedulersSubscribeOn).subscribe(new Consumer() { // from class: com.amazon.gtsandroid.GtsForegroundLocationServiceManagerImpl.1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public /* bridge */ /* synthetic */ void accept(Object obj) {
                accept(((Boolean) obj).booleanValue());
            }

            public final void accept(boolean z2) {
                GtsForegroundLocationServiceManagerImpl.this.setForegroundServiceRunning(z2);
            }
        }, new Consumer() { // from class: com.amazon.gtsandroid.GtsForegroundLocationServiceManagerImpl.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                RLog.e("GtsForegroundLocationServiceManagerImpl", "Error with provider subscription", throwable);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GtsForegroundLocationServiceManagerImpl(SntpClient sntpClient, LocationServiceListenerProvider locationServiceListenerProvider, Scheduler scheduler, Scheduler scheduler2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 4) != 0) {
            scheduler = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(scheduler, "mainThread(...)");
        }
        if ((i2 & 8) != 0) {
            scheduler2 = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(scheduler2, "io(...)");
        }
        this(sntpClient, locationServiceListenerProvider, scheduler, scheduler2);
    }

    public final long getLastLocationOrRestartTime() {
        return this.lastLocationOrRestartTime;
    }

    @Override // com.amazon.gtsandroid.GtsForegroundLocationServiceManager
    /* JADX INFO: renamed from: isForegroundServiceRunning, reason: from getter */
    public boolean getIsForegroundServiceRunning() {
        return this.isForegroundServiceRunning;
    }

    @Override // com.amazon.gtsandroid.GtsForegroundLocationServiceManager
    public void setForegroundServiceRunning(boolean z2) {
        this.isForegroundServiceRunning = z2;
    }

    public final void setLastLocationOrRestartTime(long j2) {
        this.lastLocationOrRestartTime = j2;
    }
}
