package com.amazon.rabbit.android.shared.geofence;

import androidx.annotation.CheckResult;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.location.LocationServiceListenerProvider;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: RabbitGeofenceManager.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001(B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0017J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\f\u0010\u0017\u001a\u00020\u0018*\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\u00020$8@X\u0081\u0004¢\u0006\f\u0012\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/shared/geofence/RabbitGeofenceManager;", "Lcom/amazon/rabbit/android/shared/geofence/GeofenceManager;", "locationServiceListenerProvider", "Lcom/amazon/rabbit/android/location/LocationServiceListenerProvider;", "<init>", "(Lcom/amazon/rabbit/android/location/LocationServiceListenerProvider;)V", ExecutionEventDaoConstants.COLUMN_GEOFENCES, "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/amazon/rabbit/android/shared/geofence/Geofence;", "Lcom/amazon/rabbit/android/shared/geofence/RabbitGeofenceManager$GeofenceContext;", "disposable", "Lio/reactivex/rxjava3/disposables/Disposable;", "getDisposable", "()Lio/reactivex/rxjava3/disposables/Disposable;", "setDisposable", "(Lio/reactivex/rxjava3/disposables/Disposable;)V", "subscribeToGeofence", "Lio/reactivex/rxjava3/core/Observable;", "Lcom/amazon/rabbit/android/shared/geofence/GeofenceEvent;", "geofence", "removeGeofence", "", "removeAllGeofences", "toLocation", "Lcom/amazon/location/model/Location;", "updateLocationSubscription", "locationObserver", "Landroidx/lifecycle/Observer;", "getLocationObserver$RabbitAndroidCommon_release$annotations", "()V", "getLocationObserver$RabbitAndroidCommon_release", "()Landroidx/lifecycle/Observer;", "processLocation", "location", "Landroid/location/Location;", "geofenceCount", "", "getGeofenceCount$RabbitAndroidCommon_release$annotations", "getGeofenceCount$RabbitAndroidCommon_release", "()I", "GeofenceContext", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitGeofenceManager implements GeofenceManager {
    public static final int $stable = 8;
    private Disposable disposable;
    private final ConcurrentHashMap<Geofence, GeofenceContext> geofences;
    private final Observer<Location> locationObserver;
    private final LocationServiceListenerProvider locationServiceListenerProvider;

    /* JADX INFO: compiled from: RabbitGeofenceManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000bJ*\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0005\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/shared/geofence/RabbitGeofenceManager$GeofenceContext;", "", "geofenceEvents", "Lio/reactivex/rxjava3/subjects/BehaviorSubject;", "Lcom/amazon/rabbit/android/shared/geofence/GeofenceEvent;", "isInside", "", "<init>", "(Lio/reactivex/rxjava3/subjects/BehaviorSubject;Ljava/lang/Boolean;)V", "getGeofenceEvents", "()Lio/reactivex/rxjava3/subjects/BehaviorSubject;", "()Ljava/lang/Boolean;", "setInside", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Lio/reactivex/rxjava3/subjects/BehaviorSubject;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/shared/geofence/RabbitGeofenceManager$GeofenceContext;", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GeofenceContext {
        private final BehaviorSubject<GeofenceEvent> geofenceEvents;
        private Boolean isInside;

        /* JADX WARN: Multi-variable type inference failed */
        public GeofenceContext() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public GeofenceContext(BehaviorSubject<GeofenceEvent> geofenceEvents, Boolean bool) {
            Intrinsics.checkNotNullParameter(geofenceEvents, "geofenceEvents");
            this.geofenceEvents = geofenceEvents;
            this.isInside = bool;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ GeofenceContext(BehaviorSubject behaviorSubject, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i2 & 1) != 0) {
                behaviorSubject = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubject, "create(...)");
            }
            this(behaviorSubject, (i2 & 2) != 0 ? null : bool);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GeofenceContext copy$default(GeofenceContext geofenceContext, BehaviorSubject behaviorSubject, Boolean bool, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                behaviorSubject = geofenceContext.geofenceEvents;
            }
            if ((i2 & 2) != 0) {
                bool = geofenceContext.isInside;
            }
            return geofenceContext.copy(behaviorSubject, bool);
        }

        public final BehaviorSubject<GeofenceEvent> component1() {
            return this.geofenceEvents;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getIsInside() {
            return this.isInside;
        }

        public final GeofenceContext copy(BehaviorSubject<GeofenceEvent> geofenceEvents, Boolean isInside) {
            Intrinsics.checkNotNullParameter(geofenceEvents, "geofenceEvents");
            return new GeofenceContext(geofenceEvents, isInside);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeofenceContext)) {
                return false;
            }
            GeofenceContext geofenceContext = (GeofenceContext) other;
            return Intrinsics.areEqual(this.geofenceEvents, geofenceContext.geofenceEvents) && Intrinsics.areEqual(this.isInside, geofenceContext.isInside);
        }

        public final BehaviorSubject<GeofenceEvent> getGeofenceEvents() {
            return this.geofenceEvents;
        }

        public int hashCode() {
            int iHashCode = this.geofenceEvents.hashCode() * 31;
            Boolean bool = this.isInside;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        public final Boolean isInside() {
            return this.isInside;
        }

        public final void setInside(Boolean bool) {
            this.isInside = bool;
        }

        public String toString() {
            return "GeofenceContext(geofenceEvents=" + this.geofenceEvents + ", isInside=" + this.isInside + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Inject
    public RabbitGeofenceManager(LocationServiceListenerProvider locationServiceListenerProvider) {
        Intrinsics.checkNotNullParameter(locationServiceListenerProvider, "locationServiceListenerProvider");
        this.locationServiceListenerProvider = locationServiceListenerProvider;
        this.geofences = new ConcurrentHashMap<>();
        this.locationObserver = new Observer() { // from class: com.amazon.rabbit.android.shared.geofence.RabbitGeofenceManager$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RabbitGeofenceManager.locationObserver$lambda$0(this.f$0, (Location) obj);
            }
        };
    }

    @VisibleForTesting
    public static /* synthetic */ void getGeofenceCount$RabbitAndroidCommon_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLocationObserver$RabbitAndroidCommon_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void locationObserver$lambda$0(RabbitGeofenceManager rabbitGeofenceManager, Location it) {
        Intrinsics.checkNotNullParameter(it, "it");
        android.location.Location androidLocation = it.toAndroidLocation();
        if (androidLocation != null) {
            rabbitGeofenceManager.processLocation(androidLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processLocation(android.location.Location location) {
        Set<Map.Entry<Geofence, GeofenceContext>> setEntrySet = this.geofences.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Geofence geofence = (Geofence) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            GeofenceContext geofenceContext = (GeofenceContext) value;
            Boolean boolIsInside = geofenceContext.isInside();
            if (toLocation(geofence).toAndroidLocation().distanceTo(location) <= geofence.getRadius() + ((double) (location.hasAccuracy() ? Math.abs(location.getAccuracy()) : 0.0f))) {
                Boolean bool = Boolean.TRUE;
                geofenceContext.setInside(bool);
                if (!Intrinsics.areEqual(boolIsInside, bool)) {
                    geofenceContext.getGeofenceEvents().onNext(GeofenceEvent.INSTANCE.entered(geofence));
                }
            } else {
                Boolean bool2 = Boolean.FALSE;
                geofenceContext.setInside(bool2);
                if (!Intrinsics.areEqual(boolIsInside, bool2)) {
                    geofenceContext.getGeofenceEvents().onNext(GeofenceEvent.INSTANCE.exited(geofence));
                }
            }
        }
    }

    private final Location toLocation(Geofence geofence) {
        DateTime dateTimeNow = DateTime.now();
        Intrinsics.checkNotNullExpressionValue(dateTimeNow, "now(...)");
        return new Location(dateTimeNow, 0.0d, geofence.getLatitude(), geofence.getLongitude(), 0.0d, 0L, "Geofence");
    }

    private final void updateLocationSubscription() {
        if (this.disposable == null && !this.geofences.isEmpty()) {
            this.disposable = this.locationServiceListenerProvider.getLocationObservable().observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.amazon.rabbit.android.shared.geofence.RabbitGeofenceManager.updateLocationSubscription.1
                @Override // io.reactivex.rxjava3.functions.Consumer
                public final void accept(Location location) {
                    Intrinsics.checkNotNullParameter(location, "location");
                    RabbitGeofenceManager.this.processLocation(location.toAndroidLocation());
                }
            }, new Consumer() { // from class: com.amazon.rabbit.android.shared.geofence.RabbitGeofenceManager.updateLocationSubscription.2
                @Override // io.reactivex.rxjava3.functions.Consumer
                public final void accept(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    RLog.e("RabbitGeofenceManager", "Error with location subscription", throwable);
                }
            });
            return;
        }
        if (this.disposable == null || !this.geofences.isEmpty()) {
            return;
        }
        Disposable disposable = this.disposable;
        Intrinsics.checkNotNull(disposable);
        disposable.dispose();
        this.disposable = null;
    }

    public final Disposable getDisposable() {
        return this.disposable;
    }

    public final int getGeofenceCount$RabbitAndroidCommon_release() {
        return this.geofences.size();
    }

    public final Observer<Location> getLocationObserver$RabbitAndroidCommon_release() {
        return this.locationObserver;
    }

    @Override // com.amazon.rabbit.android.shared.geofence.GeofenceManager
    public void removeAllGeofences() {
        Collection<GeofenceContext> collectionValues = this.geofences.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((GeofenceContext) it.next()).getGeofenceEvents().onComplete();
        }
        this.geofences.clear();
        updateLocationSubscription();
    }

    @Override // com.amazon.rabbit.android.shared.geofence.GeofenceManager
    public void removeGeofence(Geofence geofence) {
        BehaviorSubject<GeofenceEvent> geofenceEvents;
        Intrinsics.checkNotNullParameter(geofence, "geofence");
        GeofenceContext geofenceContextRemove = this.geofences.remove(geofence);
        if (geofenceContextRemove != null && (geofenceEvents = geofenceContextRemove.getGeofenceEvents()) != null) {
            geofenceEvents.onComplete();
        }
        updateLocationSubscription();
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.android.shared.geofence.GeofenceManager
    @CheckResult
    public Observable<GeofenceEvent> subscribeToGeofence(Geofence geofence) {
        BehaviorSubject<GeofenceEvent> geofenceEvents;
        Intrinsics.checkNotNullParameter(geofence, "geofence");
        GeofenceContext geofenceContext = this.geofences.get(geofence);
        if (geofenceContext == null || (geofenceEvents = geofenceContext.getGeofenceEvents()) == null) {
            GeofenceContext geofenceContext2 = new GeofenceContext(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            this.geofences.put(geofence, geofenceContext2);
            geofenceEvents = geofenceContext2.getGeofenceEvents();
        }
        updateLocationSubscription();
        return geofenceEvents;
    }
}
