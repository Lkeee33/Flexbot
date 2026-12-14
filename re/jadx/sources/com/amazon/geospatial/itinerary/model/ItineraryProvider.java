package com.amazon.geospatial.itinerary.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: ItineraryProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/itinerary/model/ItineraryProvider;", "", "requestItineraryUpdates", "", "listener", "Lcom/amazon/geospatial/itinerary/model/ItineraryProvider$OnItineraryUpdatedListener;", "removeItineraryUpdates", "OnItineraryUpdatedListener", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItineraryProvider {

    /* JADX INFO: compiled from: ItineraryProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/itinerary/model/ItineraryProvider$OnItineraryUpdatedListener;", "", "onItineraryUpdated", "", "itinerary", "Lcom/amazon/geospatial/itinerary/model/Itinerary;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnItineraryUpdatedListener {
        void onItineraryUpdated(Itinerary itinerary);
    }

    void removeItineraryUpdates(OnItineraryUpdatedListener listener);

    void requestItineraryUpdates(OnItineraryUpdatedListener listener);
}
