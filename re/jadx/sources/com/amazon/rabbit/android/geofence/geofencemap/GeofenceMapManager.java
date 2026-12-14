package com.amazon.rabbit.android.geofence.geofencemap;

import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.geofence.experiments.GeofenceBlockType;
import com.amazon.rabbit.android.map.AddressPlaceInfo;
import com.amazon.rabbit.android.map.LatLng;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceMapManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH&Jc\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/geofence/geofencemap/GeofenceMapManager;", "", "initializeGeofence", "", "centerPosition", "Lcom/amazon/rabbit/android/map/LatLng;", "radius", "", "stopSequenceNumber", "", "isInsideGeofence", "", "geofenceCorrectionLatLng", "addressPlaceInfoList", "", "Lcom/amazon/rabbit/android/map/AddressPlaceInfo;", "initializeDisplayGeofence", "geocodePosition", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "correctionRadius", "(Lcom/amazon/rabbit/android/map/LatLng;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/GeofenceType;Lcom/amazon/rabbit/android/map/LatLng;Ljava/util/List;ZLjava/lang/Double;)V", "updateGeofenceCircle", "updateContinueButton", "showGeofenceInstructions", "blockType", "Lcom/amazon/rabbit/android/geofence/experiments/GeofenceBlockType;", "updateGeofenceCorrectionLatLng", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GeofenceMapManager {
    void initializeDisplayGeofence(LatLng geocodePosition, int stopSequenceNumber, String addressId, String placeId, GeofenceType geofenceType, LatLng geofenceCorrectionLatLng, List<AddressPlaceInfo> addressPlaceInfoList, boolean isInsideGeofence, Double correctionRadius);

    void initializeGeofence(LatLng centerPosition, double radius, int stopSequenceNumber, boolean isInsideGeofence, LatLng geofenceCorrectionLatLng, List<AddressPlaceInfo> addressPlaceInfoList);

    void showGeofenceInstructions(GeofenceBlockType blockType);

    void updateContinueButton(boolean isInsideGeofence);

    void updateGeofenceCircle(boolean isInsideGeofence);

    void updateGeofenceCorrectionLatLng(LatLng geofenceCorrectionLatLng);
}
