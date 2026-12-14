package com.amazon.rabbit.lasthundredyards.models;

import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010@\u001a\u0004\u0018\u00010\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0012\u0010\u0016\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u0012\u0010\u0018\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R\u0016\u0010 \u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0005R\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0012\u0010$\u001a\u00020%X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001e\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030)X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0005R\u0014\u0010.\u001a\u0004\u0018\u00010/X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u0004\u0018\u00010/X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\u0014\u00104\u001a\u0004\u0018\u00010/X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00106\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0005R\u0014\u00108\u001a\u0004\u0018\u000109X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0016\u0010<\u001a\u0004\u0018\u00010=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006AÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/Location;", "", "id", "", "getId", "()Ljava/lang/String;", "name", "getName", "addressLine1", "getAddressLine1", "addressLine2", "getAddressLine2", "addressLine3", "getAddressLine3", "landmark", "getLandmark", "city", "getCity", "state", "getState", "zipCode", "getZipCode", "country", "getCountry", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumber", "locationType", "Lcom/amazon/rabbit/lasthundredyards/models/LocationType;", "getLocationType", "()Lcom/amazon/rabbit/lasthundredyards/models/LocationType;", "locationInfo", "getLocationInfo", "deliveryHint", "getDeliveryHint", "drivingInfo", "getDrivingInfo", "accessInfo", "Lcom/amazon/rabbit/lasthundredyards/models/AccessInfo;", "getAccessInfo", "()Lcom/amazon/rabbit/lasthundredyards/models/AccessInfo;", "safetyAlerts", "", "getSafetyAlerts", "()Ljava/util/Map;", "imageUrl", "getImageUrl", "geocodeForNavigation", "Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "getGeocodeForNavigation", "()Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "geocodeForDoorstep", "getGeocodeForDoorstep", "geocodeForDisplayPin", "getGeocodeForDisplayPin", "alternateName", "getAlternateName", "placeInfo", "Lcom/amazon/rabbit/lasthundredyards/models/PlaceInfo;", "getPlaceInfo", "()Lcom/amazon/rabbit/lasthundredyards/models/PlaceInfo;", EnrichmentsDaoConstants.FLOOR_METADATA_TABLE, "Lcom/amazon/rabbit/lasthundredyards/models/FloorMetadata;", "getFloorMetadata", "()Lcom/amazon/rabbit/lasthundredyards/models/FloorMetadata;", "getBuildingKey", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Location {

    /* JADX INFO: compiled from: Location.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getBuildingKey(Location location) {
            return Location.super.getBuildingKey();
        }

        @Deprecated
        public static String getDeliveryHint(Location location) {
            return Location.super.getDeliveryHint();
        }

        @Deprecated
        public static FloorMetadata getFloorMetadata(Location location) {
            return Location.super.getFloorMetadata();
        }
    }

    AccessInfo getAccessInfo();

    String getAddressLine1();

    String getAddressLine2();

    String getAddressLine3();

    /* JADX INFO: renamed from: getAlternateName */
    String getAlternativeNameTag();

    default String getBuildingKey() {
        return null;
    }

    String getCity();

    String getCountry();

    default String getDeliveryHint() {
        return null;
    }

    String getDrivingInfo();

    default FloorMetadata getFloorMetadata() {
        return null;
    }

    Geocode getGeocodeForDisplayPin();

    Geocode getGeocodeForDoorstep();

    Geocode getGeocodeForNavigation();

    String getId();

    String getImageUrl();

    String getLandmark();

    String getLocationInfo();

    LocationType getLocationType();

    String getName();

    String getPhoneNumber();

    PlaceInfo getPlaceInfo();

    Map<String, String> getSafetyAlerts();

    String getState();

    String getZipCode();
}
