package com.amazon.nav.listeners;

import com.amazon.nav.triprequest.TripRequestException;
import com.amazon.nav.triprequest.TripRequestMetadata;
import com.amazon.nav.triprequest.TripRequestReason;
import com.amazon.nav.triprequest.TripResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: TripChangeListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\nH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/nav/listeners/TripChangeListener;", "", "onStartedCalculatingTrip", "", "request", "Lcom/amazon/nav/triprequest/TripRequestMetadata;", "reason", "Lcom/amazon/nav/triprequest/TripRequestReason;", "onTripFetched", "trip", "Lcom/amazon/nav/triprequest/TripResponse;", "onTripFetchedFailed", "requestReason", "ex", "Lcom/amazon/nav/triprequest/TripRequestException;", "onActiveTripChange", "response", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TripChangeListener {
    void onActiveTripChange(TripResponse response);

    void onStartedCalculatingTrip(TripRequestMetadata request, TripRequestReason reason);

    void onTripFetched(TripResponse trip);

    void onTripFetchedFailed(TripRequestMetadata request, TripRequestReason requestReason, TripRequestException ex);
}
