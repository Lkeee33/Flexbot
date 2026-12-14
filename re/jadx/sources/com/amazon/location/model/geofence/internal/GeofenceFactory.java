package com.amazon.location.model.geofence.internal;

import com.amazon.location.annotations.internal.GeospatialInternalAPI;
import com.amazon.location.model.geofence.Geofence;
import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.location.model.geofence.region.GeometricRegionShape;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceFactory.kt */
/* JADX INFO: loaded from: classes25.dex */
@GeospatialInternalAPI
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/model/geofence/internal/GeofenceFactory;", "", "createGeofence", "Lcom/amazon/location/model/geofence/Geofence;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "regionShape", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceFactory {
    Geofence createGeofence(String addressId, String placeId, GeofenceType geofenceType, GeometricRegionShape regionShape);
}
