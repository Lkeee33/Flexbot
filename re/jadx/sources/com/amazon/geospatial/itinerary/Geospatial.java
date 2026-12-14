package com.amazon.geospatial.itinerary;

import com.amazon.geospatial.itinerary.model.AccessPoint;
import com.amazon.geospatial.itinerary.model.Address;
import com.amazon.geospatial.itinerary.model.AddressDetails;
import com.amazon.geospatial.itinerary.model.Itinerary;
import com.amazon.geospatial.itinerary.model.StopDetails;
import com.amazon.geospatial.itinerary.model.VisualTilePackListener;
import com.amazon.geospatial.necto.IPolygonGeofenceGate;
import com.amazon.location.model.geofence.Geofence;
import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: Geospatial.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u0010\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\u0013\u001a\u00020\u0007H&J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H&J+\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H'¢\u0006\u0002\u0010\u001cJ*\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H&J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\tH&J\u001e\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\tH&J\u0012\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\"\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\tH&J\u001c\u0010.\u001a\u00020\u000b2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t00H&J\u0012\u00101\u001a\u0004\u0018\u00010\t2\u0006\u00102\u001a\u00020\tH&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u00063À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/itinerary/Geospatial;", "", "polygonGeofenceGate", "Lcom/amazon/geospatial/necto/IPolygonGeofenceGate;", "getPolygonGeofenceGate", "()Lcom/amazon/geospatial/necto/IPolygonGeofenceGate;", "addressInItinerary", "", "addressId", "", "addCallback", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/geospatial/itinerary/GeospatialItineraryCallback;", "removeCallback", "getBuildingOutlineByAddressId", "getIsPrimaryParkingEligibleByAddressId", "getAddressById", "Lcom/amazon/geospatial/itinerary/model/Address;", "isCellBasedOnDeviceMapsEnabled", "onItineraryUpdate", "itinerary", "Lcom/amazon/geospatial/itinerary/model/Itinerary;", "getDeliveryCircularGeofence", "Lcom/amazon/location/model/geofence/Geofence;", "radius", "", "padWithLocationAccuracy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;)Lcom/amazon/location/model/geofence/Geofence;", "overrideGeofence", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "type", "Lcom/amazon/location/model/geofence/GeofenceType;", "latLng", "Lcom/amazon/location/model/geofence/LatLng;", "getStopDetails", "Lcom/amazon/geospatial/itinerary/model/StopDetails;", "stopId", "getAddressDetails", "Lcom/amazon/geospatial/itinerary/model/AddressDetails;", "setVisualTilePackListener", "listener", "Lcom/amazon/geospatial/itinerary/model/VisualTilePackListener;", "getPrimaryBuildingEntrances", "", "Lcom/amazon/geospatial/itinerary/model/AccessPoint;", "onStopNavigationContextUpdate", "stopNavigationContextMap", "", "getStopNavigationContext", "stopKey", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Geospatial {

    /* JADX INFO: compiled from: Geospatial.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setVisualTilePackListener(Geospatial geospatial, VisualTilePackListener visualTilePackListener) {
            Geospatial.super.setVisualTilePackListener(visualTilePackListener);
        }
    }

    static /* synthetic */ AddressDetails getAddressDetails$default(Geospatial geospatial, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAddressDetails");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return geospatial.getAddressDetails(str, str2);
    }

    static /* synthetic */ List getPrimaryBuildingEntrances$default(Geospatial geospatial, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrimaryBuildingEntrances");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return geospatial.getPrimaryBuildingEntrances(str, str2);
    }

    void addCallback(GeospatialItineraryCallback callback);

    boolean addressInItinerary(String addressId);

    Address getAddressById(String addressId);

    AddressDetails getAddressDetails(String addressId, String placeId);

    String getBuildingOutlineByAddressId(String addressId);

    @Deprecated
    Geofence getDeliveryCircularGeofence(String addressId, Double radius, Boolean padWithLocationAccuracy);

    boolean getIsPrimaryParkingEligibleByAddressId(String addressId);

    IPolygonGeofenceGate getPolygonGeofenceGate();

    List<AccessPoint> getPrimaryBuildingEntrances(String addressId, String placeId);

    StopDetails getStopDetails(String stopId);

    String getStopNavigationContext(String stopKey);

    boolean isCellBasedOnDeviceMapsEnabled();

    void onItineraryUpdate(Itinerary itinerary);

    void onStopNavigationContextUpdate(Map<String, String> stopNavigationContextMap);

    void overrideGeofence(String addressId, String placeId, GeofenceType type, LatLng latLng);

    void removeCallback(GeospatialItineraryCallback callback);

    default void setVisualTilePackListener(VisualTilePackListener listener) {
    }
}
