package com.amazon.nav.feedback;

import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeedbackAddressStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nav/feedback/FeedbackAddressStore;", "", "storeAddress", "", "latLng", "Lcom/amazon/location/model/geofence/LatLng;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "addressId", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeedbackAddressStore {
    void storeAddress(LatLng latLng, String address, String addressId);
}
