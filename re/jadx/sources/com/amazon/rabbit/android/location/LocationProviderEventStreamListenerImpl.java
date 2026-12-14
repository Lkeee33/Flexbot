package com.amazon.rabbit.android.location;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.location.model.Location;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationProviderEventStreamListenerImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/location/LocationProviderEventStreamListenerImpl;", "Lcom/amazon/rabbit/android/location/LocationProviderEventStream;", "<init>", "()V", "locationUpdatesSubject", "Lio/reactivex/rxjava3/subjects/BehaviorSubject;", "Lcom/amazon/location/model/Location;", "getLocationUpdatesSubject", "()Lio/reactivex/rxjava3/subjects/BehaviorSubject;", "locationProviderEnabledSubject", "", "getLocationProviderEnabledSubject", "locationServiceRunningSubject", "getLocationServiceRunningSubject", "locationFromLegacyProviderSubject", "getLocationFromLegacyProviderSubject", "locationServiceObservableProvider", "Lcom/amazon/rabbit/android/location/LocationServiceListenerProvider;", "getLocationServiceObservableProvider", "()Lcom/amazon/rabbit/android/location/LocationServiceListenerProvider;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationProviderEventStreamListenerImpl implements LocationProviderEventStream {
    public static final int $stable = 8;
    private final BehaviorSubject<Location> locationFromLegacyProviderSubject;
    private final BehaviorSubject<Boolean> locationProviderEnabledSubject;
    private final LocationServiceListenerProvider locationServiceObservableProvider;
    private final BehaviorSubject<Boolean> locationServiceRunningSubject;
    private final BehaviorSubject<Location> locationUpdatesSubject;

    @Inject
    public LocationProviderEventStreamListenerImpl() {
        BehaviorSubject<Location> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.locationUpdatesSubject = behaviorSubjectCreate;
        BehaviorSubject<Boolean> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.locationProviderEnabledSubject = behaviorSubjectCreate2;
        BehaviorSubject<Boolean> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.locationServiceRunningSubject = behaviorSubjectCreate3;
        BehaviorSubject<Location> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.locationFromLegacyProviderSubject = behaviorSubjectCreate4;
        this.locationServiceObservableProvider = new LocationServiceListenerProvider(this) { // from class: com.amazon.rabbit.android.location.LocationProviderEventStreamListenerImpl$locationServiceObservableProvider$1
            private final Observable<Location> locationFromLegacyProviderObservable;
            private final Observable<Location> locationObservable;
            private final Observable<Boolean> locationServiceRunningObservable;
            private final Observable<Boolean> locationServiceStateObservable;

            {
                Observable<Boolean> observableHide = this.getLocationProviderEnabledSubject().hide();
                Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
                this.locationServiceStateObservable = observableHide;
                Observable<Location> observableHide2 = this.getLocationUpdatesSubject().hide();
                Intrinsics.checkNotNullExpressionValue(observableHide2, "hide(...)");
                this.locationObservable = observableHide2;
                Observable<Boolean> observableHide3 = this.getLocationServiceRunningSubject().hide();
                Intrinsics.checkNotNullExpressionValue(observableHide3, "hide(...)");
                this.locationServiceRunningObservable = observableHide3;
                Observable<Location> observableHide4 = this.getLocationFromLegacyProviderSubject().hide();
                Intrinsics.checkNotNullExpressionValue(observableHide4, "hide(...)");
                this.locationFromLegacyProviderObservable = observableHide4;
            }

            @Override // com.amazon.rabbit.android.location.LocationServiceListenerProvider
            public Observable<Location> getLocationFromLegacyProviderObservable() {
                return this.locationFromLegacyProviderObservable;
            }

            @Override // com.amazon.rabbit.android.location.LocationServiceListenerProvider
            public Observable<Location> getLocationObservable() {
                return this.locationObservable;
            }

            @Override // com.amazon.rabbit.android.location.LocationServiceListenerProvider
            public Observable<Boolean> getLocationServiceRunningObservable() {
                return this.locationServiceRunningObservable;
            }

            @Override // com.amazon.rabbit.android.location.LocationServiceListenerProvider
            public Observable<Boolean> getLocationServiceStateObservable() {
                return this.locationServiceStateObservable;
            }
        };
    }

    @Override // com.amazon.rabbit.android.location.LocationProviderEventStream
    public BehaviorSubject<Location> getLocationFromLegacyProviderSubject() {
        return this.locationFromLegacyProviderSubject;
    }

    @Override // com.amazon.rabbit.android.location.LocationProviderEventStream
    public BehaviorSubject<Boolean> getLocationProviderEnabledSubject() {
        return this.locationProviderEnabledSubject;
    }

    public final LocationServiceListenerProvider getLocationServiceObservableProvider() {
        return this.locationServiceObservableProvider;
    }

    @Override // com.amazon.rabbit.android.location.LocationProviderEventStream
    public BehaviorSubject<Boolean> getLocationServiceRunningSubject() {
        return this.locationServiceRunningSubject;
    }

    @Override // com.amazon.rabbit.android.location.LocationProviderEventStream
    public BehaviorSubject<Location> getLocationUpdatesSubject() {
        return this.locationUpdatesSubject;
    }
}
