package com.amazon.location.interfaces.geofence;

import com.amazon.location.model.geofence.AddGeofenceInfo;
import com.amazon.location.model.geofence.GeofenceStatusCheckInfo;
import com.amazon.location.model.geofence.GeofenceStatusResult;
import com.amazon.location.model.geofence.SubscribeGeofenceInfo;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/geofence/GeofenceManager;", "", "addGeofenceListener", "", "subscribeGeofenceInfo", "Lcom/amazon/location/model/geofence/SubscribeGeofenceInfo;", "addGeofenceListenerV2", "addGeofenceGenericV2", "addGeofenceInfo", "Lcom/amazon/location/model/geofence/AddGeofenceInfo;", "removeGeofenceListener", "removeGeofence", "geofenceAddressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "checkGeofenceStatusResult", "Lcom/amazon/location/model/geofence/GeofenceStatusResult;", "geofenceInfo", "Lcom/amazon/location/model/geofence/GeofenceStatusCheckInfo;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceManager {
    static /* synthetic */ void removeGeofence$default(GeofenceManager geofenceManager, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeGeofence");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        geofenceManager.removeGeofence(str, str2);
    }

    @Deprecated
    void addGeofenceGenericV2(AddGeofenceInfo addGeofenceInfo);

    void addGeofenceListener(SubscribeGeofenceInfo subscribeGeofenceInfo);

    @Deprecated
    void addGeofenceListenerV2(SubscribeGeofenceInfo subscribeGeofenceInfo);

    GeofenceStatusResult checkGeofenceStatusResult(GeofenceStatusCheckInfo geofenceInfo);

    @Deprecated
    void removeGeofence(String geofenceAddressId, String placeId);

    void removeGeofenceListener(SubscribeGeofenceInfo subscribeGeofenceInfo);
}
