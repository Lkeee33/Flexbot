package com.amazon.location.model.geofence.parameters;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.location.model.geofence.GeofenceType;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceRequestQuery.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00132\u00020\u0001:\u0006\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "", "<init>", "()V", "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "getGeofenceType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "addressId", "", "getAddressId", "()Ljava/lang/String;", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "getPlaceId", "Delivery", "NeighborDelivery", "Arrival", "Arrived", "Station", "Companion", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Arrival;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Arrived;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Delivery;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$NeighborDelivery;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Station;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GeofenceRequestQuery {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: GeofenceRequestQuery.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Arrival;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "fallbackGeocode", "Lcom/amazon/location/model/geofence/LatLng;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/LatLng;)V", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "getFallbackGeocode", "()Lcom/amazon/location/model/geofence/LatLng;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Arrival extends GeofenceRequestQuery {
        private final String addressId;
        private final LatLng fallbackGeocode;
        private final String placeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Arrival(String addressId, String str, LatLng latLng) {
            super(null);
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            this.addressId = addressId;
            this.placeId = str;
            this.fallbackGeocode = latLng;
        }

        public static /* synthetic */ Arrival copy$default(Arrival arrival, String str, String str2, LatLng latLng, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = arrival.addressId;
            }
            if ((i2 & 2) != 0) {
                str2 = arrival.placeId;
            }
            if ((i2 & 4) != 0) {
                latLng = arrival.fallbackGeocode;
            }
            return arrival.copy(str, str2, latLng);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LatLng getFallbackGeocode() {
            return this.fallbackGeocode;
        }

        public final Arrival copy(String addressId, String placeId, LatLng fallbackGeocode) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return new Arrival(addressId, placeId, fallbackGeocode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Arrival)) {
                return false;
            }
            Arrival arrival = (Arrival) other;
            return Intrinsics.areEqual(this.addressId, arrival.addressId) && Intrinsics.areEqual(this.placeId, arrival.placeId) && Intrinsics.areEqual(this.fallbackGeocode, arrival.fallbackGeocode);
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getAddressId() {
            return this.addressId;
        }

        public final LatLng getFallbackGeocode() {
            return this.fallbackGeocode;
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getPlaceId() {
            return this.placeId;
        }

        public int hashCode() {
            int iHashCode = this.addressId.hashCode() * 31;
            String str = this.placeId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LatLng latLng = this.fallbackGeocode;
            return iHashCode2 + (latLng != null ? latLng.hashCode() : 0);
        }

        public String toString() {
            String str = this.addressId;
            String str2 = this.placeId;
            LatLng latLng = this.fallbackGeocode;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Arrival(addressId=", str, ", placeId=", str2, ", fallbackGeocode=");
            sbM.append(latLng);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: GeofenceRequestQuery.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Arrived;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "fallbackGeocode", "Lcom/amazon/location/model/geofence/LatLng;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/LatLng;)V", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "getFallbackGeocode", "()Lcom/amazon/location/model/geofence/LatLng;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Arrived extends GeofenceRequestQuery {
        private final String addressId;
        private final LatLng fallbackGeocode;
        private final String placeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Arrived(String addressId, String str, LatLng latLng) {
            super(null);
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            this.addressId = addressId;
            this.placeId = str;
            this.fallbackGeocode = latLng;
        }

        public static /* synthetic */ Arrived copy$default(Arrived arrived, String str, String str2, LatLng latLng, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = arrived.addressId;
            }
            if ((i2 & 2) != 0) {
                str2 = arrived.placeId;
            }
            if ((i2 & 4) != 0) {
                latLng = arrived.fallbackGeocode;
            }
            return arrived.copy(str, str2, latLng);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LatLng getFallbackGeocode() {
            return this.fallbackGeocode;
        }

        public final Arrived copy(String addressId, String placeId, LatLng fallbackGeocode) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return new Arrived(addressId, placeId, fallbackGeocode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Arrived)) {
                return false;
            }
            Arrived arrived = (Arrived) other;
            return Intrinsics.areEqual(this.addressId, arrived.addressId) && Intrinsics.areEqual(this.placeId, arrived.placeId) && Intrinsics.areEqual(this.fallbackGeocode, arrived.fallbackGeocode);
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getAddressId() {
            return this.addressId;
        }

        public final LatLng getFallbackGeocode() {
            return this.fallbackGeocode;
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getPlaceId() {
            return this.placeId;
        }

        public int hashCode() {
            int iHashCode = this.addressId.hashCode() * 31;
            String str = this.placeId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LatLng latLng = this.fallbackGeocode;
            return iHashCode2 + (latLng != null ? latLng.hashCode() : 0);
        }

        public String toString() {
            String str = this.addressId;
            String str2 = this.placeId;
            LatLng latLng = this.fallbackGeocode;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Arrived(addressId=", str, ", placeId=", str2, ", fallbackGeocode=");
            sbM.append(latLng);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: GeofenceRequestQuery.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "geofenceType", "Lcom/amazon/location/model/geofence/GeofenceType;", "fallbackGeocode", "Lcom/amazon/location/model/geofence/LatLng;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: GeofenceRequestQuery.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GeofenceType.values().length];
                try {
                    iArr[GeofenceType.DELIVERY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GeofenceType.NEIGHBOR_DELIVERY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GeofenceType.ARRIVAL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[GeofenceType.ARRIVED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[GeofenceType.STATION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[GeofenceType.UNKNOWN.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GeofenceRequestQuery from$default(Companion companion, String str, String str2, GeofenceType geofenceType, LatLng latLng, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                latLng = null;
            }
            return companion.from(str, str2, geofenceType, latLng);
        }

        public final GeofenceRequestQuery from(String addressId, String placeId, GeofenceType geofenceType, LatLng fallbackGeocode) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            Intrinsics.checkNotNullParameter(geofenceType, "geofenceType");
            switch (WhenMappings.$EnumSwitchMapping$0[geofenceType.ordinal()]) {
                case 1:
                    return new Delivery(addressId, placeId);
                case 2:
                    return new NeighborDelivery(addressId, placeId);
                case 3:
                    return new Arrival(addressId, placeId, fallbackGeocode);
                case 4:
                    return new Arrived(addressId, placeId, fallbackGeocode);
                case 5:
                    return new Station(addressId, fallbackGeocode, null);
                case 6:
                    return new Arrival(addressId, placeId, fallbackGeocode);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: compiled from: GeofenceRequestQuery.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Delivery;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Delivery extends GeofenceRequestQuery {
        private final String addressId;
        private final String placeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Delivery(String addressId, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            this.addressId = addressId;
            this.placeId = str;
        }

        public static /* synthetic */ Delivery copy$default(Delivery delivery, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = delivery.addressId;
            }
            if ((i2 & 2) != 0) {
                str2 = delivery.placeId;
            }
            return delivery.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        public final Delivery copy(String addressId, String placeId) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return new Delivery(addressId, placeId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Delivery)) {
                return false;
            }
            Delivery delivery = (Delivery) other;
            return Intrinsics.areEqual(this.addressId, delivery.addressId) && Intrinsics.areEqual(this.placeId, delivery.placeId);
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getAddressId() {
            return this.addressId;
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getPlaceId() {
            return this.placeId;
        }

        public int hashCode() {
            int iHashCode = this.addressId.hashCode() * 31;
            String str = this.placeId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Delivery(addressId=", this.addressId, ", placeId=", this.placeId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: GeofenceRequestQuery.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$NeighborDelivery;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NeighborDelivery extends GeofenceRequestQuery {
        private final String addressId;
        private final String placeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NeighborDelivery(String addressId, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            this.addressId = addressId;
            this.placeId = str;
        }

        public static /* synthetic */ NeighborDelivery copy$default(NeighborDelivery neighborDelivery, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = neighborDelivery.addressId;
            }
            if ((i2 & 2) != 0) {
                str2 = neighborDelivery.placeId;
            }
            return neighborDelivery.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        public final NeighborDelivery copy(String addressId, String placeId) {
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return new NeighborDelivery(addressId, placeId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NeighborDelivery)) {
                return false;
            }
            NeighborDelivery neighborDelivery = (NeighborDelivery) other;
            return Intrinsics.areEqual(this.addressId, neighborDelivery.addressId) && Intrinsics.areEqual(this.placeId, neighborDelivery.placeId);
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getAddressId() {
            return this.addressId;
        }

        @Override // com.amazon.location.model.geofence.parameters.GeofenceRequestQuery
        public String getPlaceId() {
            return this.placeId;
        }

        public int hashCode() {
            int iHashCode = this.addressId.hashCode() * 31;
            String str = this.placeId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("NeighborDelivery(addressId=", this.addressId, ", placeId=", this.placeId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: GeofenceRequestQuery.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Station;", "Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery;", EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, "", "fallbackGeocode", "Lcom/amazon/location/model/geofence/LatLng;", "fallbackRadius", "", "<init>", "(Ljava/lang/String;Lcom/amazon/location/model/geofence/LatLng;Ljava/lang/Double;)V", "getStationCode", "()Ljava/lang/String;", "getFallbackGeocode", "()Lcom/amazon/location/model/geofence/LatLng;", "getFallbackRadius", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/amazon/location/model/geofence/LatLng;Ljava/lang/Double;)Lcom/amazon/location/model/geofence/parameters/GeofenceRequestQuery$Station;", "equals", "", "other", "", "hashCode", "", "toString", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Station extends GeofenceRequestQuery {
        private final LatLng fallbackGeocode;
        private final Double fallbackRadius;
        private final String stationCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Station(String stationCode, LatLng latLng, Double d2) {
            super(null);
            Intrinsics.checkNotNullParameter(stationCode, "stationCode");
            this.stationCode = stationCode;
            this.fallbackGeocode = latLng;
            this.fallbackRadius = d2;
        }

        public static /* synthetic */ Station copy$default(Station station, String str, LatLng latLng, Double d2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = station.stationCode;
            }
            if ((i2 & 2) != 0) {
                latLng = station.fallbackGeocode;
            }
            if ((i2 & 4) != 0) {
                d2 = station.fallbackRadius;
            }
            return station.copy(str, latLng, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStationCode() {
            return this.stationCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LatLng getFallbackGeocode() {
            return this.fallbackGeocode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getFallbackRadius() {
            return this.fallbackRadius;
        }

        public final Station copy(String stationCode, LatLng fallbackGeocode, Double fallbackRadius) {
            Intrinsics.checkNotNullParameter(stationCode, "stationCode");
            return new Station(stationCode, fallbackGeocode, fallbackRadius);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Station)) {
                return false;
            }
            Station station = (Station) other;
            return Intrinsics.areEqual(this.stationCode, station.stationCode) && Intrinsics.areEqual(this.fallbackGeocode, station.fallbackGeocode) && Intrinsics.areEqual((Object) this.fallbackRadius, (Object) station.fallbackRadius);
        }

        public final LatLng getFallbackGeocode() {
            return this.fallbackGeocode;
        }

        public final Double getFallbackRadius() {
            return this.fallbackRadius;
        }

        public final String getStationCode() {
            return this.stationCode;
        }

        public int hashCode() {
            int iHashCode = this.stationCode.hashCode() * 31;
            LatLng latLng = this.fallbackGeocode;
            int iHashCode2 = (iHashCode + (latLng == null ? 0 : latLng.hashCode())) * 31;
            Double d2 = this.fallbackRadius;
            return iHashCode2 + (d2 != null ? d2.hashCode() : 0);
        }

        public String toString() {
            return "Station(stationCode=" + this.stationCode + ", fallbackGeocode=" + this.fallbackGeocode + ", fallbackRadius=" + this.fallbackRadius + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private GeofenceRequestQuery() {
    }

    public /* synthetic */ GeofenceRequestQuery(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public String getAddressId() {
        if (this instanceof Delivery) {
            return ((Delivery) this).getAddressId();
        }
        if (this instanceof NeighborDelivery) {
            return ((NeighborDelivery) this).getAddressId();
        }
        if (this instanceof Arrival) {
            return ((Arrival) this).getAddressId();
        }
        if (this instanceof Arrived) {
            return ((Arrived) this).getAddressId();
        }
        if (this instanceof Station) {
            return ((Station) this).getStationCode();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final GeofenceType getGeofenceType() {
        if (this instanceof Delivery) {
            return GeofenceType.DELIVERY;
        }
        if (this instanceof NeighborDelivery) {
            return GeofenceType.NEIGHBOR_DELIVERY;
        }
        if (this instanceof Arrival) {
            return GeofenceType.ARRIVAL;
        }
        if (this instanceof Arrived) {
            return GeofenceType.ARRIVED;
        }
        if (this instanceof Station) {
            return GeofenceType.STATION;
        }
        throw new NoWhenBranchMatchedException();
    }

    public String getPlaceId() {
        if (this instanceof Delivery) {
            return ((Delivery) this).getPlaceId();
        }
        if (this instanceof NeighborDelivery) {
            return ((NeighborDelivery) this).getPlaceId();
        }
        if (this instanceof Arrival) {
            return ((Arrival) this).getPlaceId();
        }
        if (this instanceof Arrived) {
            return ((Arrived) this).getPlaceId();
        }
        if (this instanceof Station) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
