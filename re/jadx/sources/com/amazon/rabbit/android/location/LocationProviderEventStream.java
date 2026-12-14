package com.amazon.rabbit.android.location;

import com.amazon.location.model.Location;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationProviderEventStream.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0006¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/location/LocationProviderEventStream;", "", "locationUpdatesSubject", "Lio/reactivex/rxjava3/subjects/BehaviorSubject;", "Lcom/amazon/location/model/Location;", "getLocationUpdatesSubject", "()Lio/reactivex/rxjava3/subjects/BehaviorSubject;", "locationProviderEnabledSubject", "", "getLocationProviderEnabledSubject", "locationServiceRunningSubject", "getLocationServiceRunningSubject", "locationFromLegacyProviderSubject", "getLocationFromLegacyProviderSubject", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationProviderEventStream {
    BehaviorSubject<Location> getLocationFromLegacyProviderSubject();

    BehaviorSubject<Boolean> getLocationProviderEnabledSubject();

    BehaviorSubject<Boolean> getLocationServiceRunningSubject();

    BehaviorSubject<Location> getLocationUpdatesSubject();
}
