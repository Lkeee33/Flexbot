package com.amazon.geospatial.necto;

import com.amazon.geospatial.itinerary.model.AccessPointType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015JJ\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015¨\u0006$"}, d2 = {"Lcom/amazon/geospatial/necto/NectoAccessPoint;", "", "id", "", "type", "Lcom/amazon/geospatial/itinerary/model/AccessPointType;", "importance", "", "latitude", "", "longitude", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/itinerary/model/AccessPointType;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/amazon/geospatial/itinerary/model/AccessPointType;", "getImportance", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/amazon/geospatial/itinerary/model/AccessPointType;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/geospatial/necto/NectoAccessPoint;", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoAccessPoint {
    private final String id;
    private final Integer importance;
    private final Double latitude;
    private final Double longitude;
    private final AccessPointType type;

    public NectoAccessPoint(String str, AccessPointType accessPointType, Integer num, Double d2, Double d3) {
        this.id = str;
        this.type = accessPointType;
        this.importance = num;
        this.latitude = d2;
        this.longitude = d3;
    }

    public static /* synthetic */ NectoAccessPoint copy$default(NectoAccessPoint nectoAccessPoint, String str, AccessPointType accessPointType, Integer num, Double d2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nectoAccessPoint.id;
        }
        if ((i2 & 2) != 0) {
            accessPointType = nectoAccessPoint.type;
        }
        if ((i2 & 4) != 0) {
            num = nectoAccessPoint.importance;
        }
        if ((i2 & 8) != 0) {
            d2 = nectoAccessPoint.latitude;
        }
        if ((i2 & 16) != 0) {
            d3 = nectoAccessPoint.longitude;
        }
        Double d4 = d3;
        Integer num2 = num;
        return nectoAccessPoint.copy(str, accessPointType, num2, d2, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AccessPointType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getImportance() {
        return this.importance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final NectoAccessPoint copy(String id, AccessPointType type, Integer importance, Double latitude, Double longitude) {
        return new NectoAccessPoint(id, type, importance, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NectoAccessPoint)) {
            return false;
        }
        NectoAccessPoint nectoAccessPoint = (NectoAccessPoint) other;
        return Intrinsics.areEqual(this.id, nectoAccessPoint.id) && this.type == nectoAccessPoint.type && Intrinsics.areEqual(this.importance, nectoAccessPoint.importance) && Intrinsics.areEqual((Object) this.latitude, (Object) nectoAccessPoint.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) nectoAccessPoint.longitude);
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getImportance() {
        return this.importance;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final AccessPointType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AccessPointType accessPointType = this.type;
        int iHashCode2 = (iHashCode + (accessPointType == null ? 0 : accessPointType.hashCode())) * 31;
        Integer num = this.importance;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        return iHashCode4 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "NectoAccessPoint(id=" + this.id + ", type=" + this.type + ", importance=" + this.importance + ", latitude=" + this.latitude + ", longitude=" + this.longitude + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
