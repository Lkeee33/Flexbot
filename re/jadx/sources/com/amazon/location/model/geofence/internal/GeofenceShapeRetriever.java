package com.amazon.location.model.geofence.internal;

import com.amazon.location.annotations.internal.GeospatialInternalAPI;
import com.amazon.location.model.geofence.Geofence;
import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.location.model.geofence.region.GeometricRegionShape;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceShapeRetriever.kt */
/* JADX INFO: loaded from: classes25.dex */
@GeospatialInternalAPI
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/model/geofence/internal/GeofenceShapeRetriever;", "", "overrideGeofenceShape", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "", "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "shape", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape;", "clearGeofenceShapeOverrides", "getGeofenceShape", "geofence", "Lcom/amazon/location/model/geofence/Geofence;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceShapeRetriever {
    void clearGeofenceShapeOverrides();

    GeometricRegionShape getGeofenceShape(Geofence geofence);

    void overrideGeofenceShape(String placeId, GeofenceType geofenceType, GeometricRegionShape shape);
}
