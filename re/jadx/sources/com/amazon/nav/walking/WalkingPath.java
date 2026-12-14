package com.amazon.nav.walking;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import com.amazon.location.model.Distance;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalkingPath.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/amazon/nav/walking/WalkingPath;", "", "id", "", "addressId", PlaceEnrichmentDaoImpl.COL_PLACE_ID, RabbitGeoStudioLaunchContext.PARAM_PATH, "", "Lcom/amazon/location/model/geofence/LatLng;", "distance", "Lcom/amazon/location/model/Distance;", "travelTimeSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/amazon/location/model/Distance;D)V", "getId", "()Ljava/lang/String;", "getAddressId", "getPlaceId", "getPath", "()Ljava/util/List;", "getDistance", "()Lcom/amazon/location/model/Distance;", "getTravelTimeSeconds", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WalkingPath {
    private final String addressId;
    private final Distance distance;
    private final String id;
    private final List<LatLng> path;
    private final String placeId;
    private final double travelTimeSeconds;

    public WalkingPath(String id, String str, String str2, List<LatLng> path, Distance distance, double d2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(distance, "distance");
        this.id = id;
        this.addressId = str;
        this.placeId = str2;
        this.path = path;
        this.distance = distance;
        this.travelTimeSeconds = d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WalkingPath copy$default(WalkingPath walkingPath, String str, String str2, String str3, List list, Distance distance, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = walkingPath.id;
        }
        if ((i2 & 2) != 0) {
            str2 = walkingPath.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = walkingPath.placeId;
        }
        if ((i2 & 8) != 0) {
            list = walkingPath.path;
        }
        if ((i2 & 16) != 0) {
            distance = walkingPath.distance;
        }
        if ((i2 & 32) != 0) {
            d2 = walkingPath.travelTimeSeconds;
        }
        double d3 = d2;
        Distance distance2 = distance;
        String str4 = str3;
        return walkingPath.copy(str, str2, str4, list, distance2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    public final List<LatLng> component4() {
        return this.path;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Distance getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getTravelTimeSeconds() {
        return this.travelTimeSeconds;
    }

    public final WalkingPath copy(String id, String addressId, String placeId, List<LatLng> path, Distance distance, double travelTimeSeconds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(distance, "distance");
        return new WalkingPath(id, addressId, placeId, path, distance, travelTimeSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalkingPath)) {
            return false;
        }
        WalkingPath walkingPath = (WalkingPath) other;
        return Intrinsics.areEqual(this.id, walkingPath.id) && Intrinsics.areEqual(this.addressId, walkingPath.addressId) && Intrinsics.areEqual(this.placeId, walkingPath.placeId) && Intrinsics.areEqual(this.path, walkingPath.path) && Intrinsics.areEqual(this.distance, walkingPath.distance) && Double.compare(this.travelTimeSeconds, walkingPath.travelTimeSeconds) == 0;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final Distance getDistance() {
        return this.distance;
    }

    public final String getId() {
        return this.id;
    }

    public final List<LatLng> getPath() {
        return this.path;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final double getTravelTimeSeconds() {
        return this.travelTimeSeconds;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.addressId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeId;
        return Double.hashCode(this.travelTimeSeconds) + ((this.distance.hashCode() + B$$ExternalSyntheticOutline0.m((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.path)) * 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.addressId;
        String str3 = this.placeId;
        List<LatLng> list = this.path;
        Distance distance = this.distance;
        double d2 = this.travelTimeSeconds;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("WalkingPath(id=", str, ", addressId=", str2, ", placeId=");
        D$$ExternalSyntheticOutline1.m(str3, ", path=", ", distance=", sbM, list);
        sbM.append(distance);
        sbM.append(", travelTimeSeconds=");
        sbM.append(d2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
