package com.amazon.nav.walking;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalkingPathRequest.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nav/walking/WalkingWaypoint;", "", "Coordinate", "CurrentLocation", "ParkedVehicle", "Lcom/amazon/nav/walking/WalkingWaypoint$Coordinate;", "Lcom/amazon/nav/walking/WalkingWaypoint$CurrentLocation;", "Lcom/amazon/nav/walking/WalkingWaypoint$ParkedVehicle;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WalkingWaypoint {

    /* JADX INFO: compiled from: WalkingPathRequest.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/nav/walking/WalkingWaypoint$Coordinate;", "Lcom/amazon/nav/walking/WalkingWaypoint;", "latLng", "Lcom/amazon/location/model/geofence/LatLng;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Ljava/lang/String;Ljava/lang/String;)V", "getLatLng", "()Lcom/amazon/location/model/geofence/LatLng;", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Coordinate implements WalkingWaypoint {
        private final String addressId;
        private final LatLng latLng;
        private final String placeId;

        public Coordinate(LatLng latLng, String str, String str2) {
            Intrinsics.checkNotNullParameter(latLng, "latLng");
            this.latLng = latLng;
            this.addressId = str;
            this.placeId = str2;
        }

        public /* synthetic */ Coordinate(LatLng latLng, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(latLng, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
        }

        public static /* synthetic */ Coordinate copy$default(Coordinate coordinate, LatLng latLng, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                latLng = coordinate.latLng;
            }
            if ((i2 & 2) != 0) {
                str = coordinate.addressId;
            }
            if ((i2 & 4) != 0) {
                str2 = coordinate.placeId;
            }
            return coordinate.copy(latLng, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LatLng getLatLng() {
            return this.latLng;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAddressId() {
            return this.addressId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        public final Coordinate copy(LatLng latLng, String addressId, String placeId) {
            Intrinsics.checkNotNullParameter(latLng, "latLng");
            return new Coordinate(latLng, addressId, placeId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinate)) {
                return false;
            }
            Coordinate coordinate = (Coordinate) other;
            return Intrinsics.areEqual(this.latLng, coordinate.latLng) && Intrinsics.areEqual(this.addressId, coordinate.addressId) && Intrinsics.areEqual(this.placeId, coordinate.placeId);
        }

        public final String getAddressId() {
            return this.addressId;
        }

        public final LatLng getLatLng() {
            return this.latLng;
        }

        public final String getPlaceId() {
            return this.placeId;
        }

        public int hashCode() {
            int iHashCode = this.latLng.hashCode() * 31;
            String str = this.addressId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.placeId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            LatLng latLng = this.latLng;
            String str = this.addressId;
            String str2 = this.placeId;
            StringBuilder sb = new StringBuilder("Coordinate(latLng=");
            sb.append(latLng);
            sb.append(", addressId=");
            sb.append(str);
            sb.append(", placeId=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WalkingPathRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/nav/walking/WalkingWaypoint$CurrentLocation;", "Lcom/amazon/nav/walking/WalkingWaypoint;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CurrentLocation implements WalkingWaypoint {
        public static final CurrentLocation INSTANCE = new CurrentLocation();

        private CurrentLocation() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CurrentLocation);
        }

        public int hashCode() {
            return -2122782435;
        }

        public String toString() {
            return "CurrentLocation";
        }
    }

    /* JADX INFO: compiled from: WalkingPathRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/nav/walking/WalkingWaypoint$ParkedVehicle;", "Lcom/amazon/nav/walking/WalkingWaypoint;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ParkedVehicle implements WalkingWaypoint {
        public static final ParkedVehicle INSTANCE = new ParkedVehicle();

        private ParkedVehicle() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ParkedVehicle);
        }

        public int hashCode() {
            return -384207502;
        }

        public String toString() {
            return "ParkedVehicle";
        }
    }
}
