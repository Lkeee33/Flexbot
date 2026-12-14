package com.amazon.visualnav.internal.feedback;

import com.amazon.geo.routingv2.elcamino.RouteStore;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.nav.feedback.FeedbackAddressStore;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackAddressStoreImpl.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/visualnav/internal/feedback/FeedbackAddressStoreImpl;", "Lcom/amazon/nav/feedback/FeedbackAddressStore;", "routeStore", "Lcom/amazon/geo/routingv2/elcamino/RouteStore;", "<init>", "(Lcom/amazon/geo/routingv2/elcamino/RouteStore;)V", "storeAddress", "", "latLng", "Lcom/amazon/location/model/geofence/LatLng;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "addressId", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeedbackAddressStoreImpl implements FeedbackAddressStore {
    private final RouteStore routeStore;

    public FeedbackAddressStoreImpl(RouteStore routeStore) {
        Intrinsics.checkNotNullParameter(routeStore, "routeStore");
        this.routeStore = routeStore;
    }

    @Override // com.amazon.nav.feedback.FeedbackAddressStore
    public void storeAddress(LatLng latLng, String address, String addressId) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(address, "address");
        this.routeStore.storeAddress(address, addressId, latLng.getLatitude(), latLng.getLatitude());
    }
}
