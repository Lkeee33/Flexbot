package com.amazon.location.interfaces.geofence;

import com.amazon.location.model.geofence.Geofence;
import com.amazon.location.model.geofence.parameters.GeofenceRequestQuery;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/geofence/GeofenceProvider;", "", "getGeofence", "Lcom/amazon/location/model/geofence/Geofence;", "request", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceProvider {
    Geofence getGeofence(GeofenceRequestQuery request);
}
