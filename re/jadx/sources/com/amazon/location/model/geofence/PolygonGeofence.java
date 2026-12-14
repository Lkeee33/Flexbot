package com.amazon.location.model.geofence;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.location.model.geofence.region.GeometricRegionShape;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Geofence.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÄ\u0003J:\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÀ\u0001¢\u0006\u0002\b\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/amazon/location/model/geofence/PolygonGeofence;", "Lcom/amazon/location/model/geofence/Geofence;", "addressId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "type", "Lcom/amazon/location/model/geofence/GeofenceType;", "shape", "Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Polygon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/GeofenceType;Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Polygon;)V", "getAddressId", "()Ljava/lang/String;", "getPlaceId", "getType", "()Lcom/amazon/location/model/geofence/GeofenceType;", "getShape", "()Lcom/amazon/location/model/geofence/region/GeometricRegionShape$Polygon;", "component1", "component2", "component3", "component4", "copy", "copy$LocationAndroidModel_release", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PolygonGeofence extends Geofence {
    public static final Parcelable.Creator<PolygonGeofence> CREATOR = new Creator();
    private final String addressId;
    private final String placeId;
    private final GeometricRegionShape.Polygon shape;
    private final GeofenceType type;

    /* JADX INFO: compiled from: Geofence.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PolygonGeofence> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PolygonGeofence createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PolygonGeofence(parcel.readString(), parcel.readString(), GeofenceType.valueOf(parcel.readString()), GeometricRegionShape.Polygon.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PolygonGeofence[] newArray(int i2) {
            return new PolygonGeofence[i2];
        }
    }

    public PolygonGeofence(String str, String str2, GeofenceType type, GeometricRegionShape.Polygon shape) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.addressId = str;
        this.placeId = str2;
        this.type = type;
        this.shape = shape;
    }

    public static /* synthetic */ PolygonGeofence copy$LocationAndroidModel_release$default(PolygonGeofence polygonGeofence, String str, String str2, GeofenceType geofenceType, GeometricRegionShape.Polygon polygon, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = polygonGeofence.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = polygonGeofence.placeId;
        }
        if ((i2 & 4) != 0) {
            geofenceType = polygonGeofence.type;
        }
        if ((i2 & 8) != 0) {
            polygon = polygonGeofence.shape;
        }
        return polygonGeofence.copy$LocationAndroidModel_release(str, str2, geofenceType, polygon);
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
    public final GeofenceType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GeometricRegionShape.Polygon getShape() {
        return this.shape;
    }

    public final PolygonGeofence copy$LocationAndroidModel_release(String addressId, String placeId, GeofenceType type, GeometricRegionShape.Polygon shape) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return new PolygonGeofence(addressId, placeId, type, shape);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolygonGeofence)) {
            return false;
        }
        PolygonGeofence polygonGeofence = (PolygonGeofence) other;
        return Intrinsics.areEqual(this.addressId, polygonGeofence.addressId) && Intrinsics.areEqual(this.placeId, polygonGeofence.placeId) && this.type == polygonGeofence.type && Intrinsics.areEqual(this.shape, polygonGeofence.shape);
    }

    @Override // com.amazon.location.model.geofence.Geofence
    public String getAddressId() {
        return this.addressId;
    }

    @Override // com.amazon.location.model.geofence.Geofence
    public String getPlaceId() {
        return this.placeId;
    }

    @Override // com.amazon.location.model.geofence.Geofence
    public GeometricRegionShape.Polygon getShape() {
        return this.shape;
    }

    @Override // com.amazon.location.model.geofence.Geofence
    public GeofenceType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeId;
        return this.shape.hashCode() + ((this.type.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public String toString() {
        String str = this.addressId;
        String str2 = this.placeId;
        GeofenceType geofenceType = this.type;
        GeometricRegionShape.Polygon polygon = this.shape;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PolygonGeofence(addressId=", str, ", placeId=", str2, ", type=");
        sbM.append(geofenceType);
        sbM.append(", shape=");
        sbM.append(polygon);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.addressId);
        dest.writeString(this.placeId);
        dest.writeString(this.type.name());
        this.shape.writeToParcel(dest, flags);
    }
}
