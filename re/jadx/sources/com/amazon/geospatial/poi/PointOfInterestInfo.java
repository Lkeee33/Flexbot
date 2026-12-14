package com.amazon.geospatial.poi;

import com.amazon.location.model.geofence.LatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointOfInterestInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/geospatial/poi/PointOfInterestInfo;", "", "name", "", "id", "requestId", "location", "Lcom/amazon/location/model/geofence/LatLng;", "roadEntryPoint", "hoursOfOperation", "", "Lcom/amazon/geospatial/poi/PoiOperatingHours;", "poiAddress", "Lcom/amazon/geospatial/poi/PoiAddress;", "amenities", "Lcom/amazon/geospatial/poi/PoiAmenity;", "operatingHours", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/location/model/geofence/LatLng;Lcom/amazon/location/model/geofence/LatLng;Ljava/util/List;Lcom/amazon/geospatial/poi/PoiAddress;Ljava/util/List;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getId", "getRequestId", "getLocation", "()Lcom/amazon/location/model/geofence/LatLng;", "getRoadEntryPoint", "getHoursOfOperation", "()Ljava/util/List;", "getPoiAddress", "()Lcom/amazon/geospatial/poi/PoiAddress;", "getAmenities", "getOperatingHours", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PointOfInterestInfo {
    private final List<PoiAmenity> amenities;
    private final List<PoiOperatingHours> hoursOfOperation;
    private final String id;
    private final LatLng location;
    private final String name;
    private final String operatingHours;
    private final PoiAddress poiAddress;
    private final String requestId;
    private final LatLng roadEntryPoint;

    /* JADX WARN: Multi-variable type inference failed */
    public PointOfInterestInfo(String name, String id, String str, LatLng location, LatLng latLng, List<PoiOperatingHours> hoursOfOperation, PoiAddress poiAddress, List<? extends PoiAmenity> amenities, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(hoursOfOperation, "hoursOfOperation");
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        this.name = name;
        this.id = id;
        this.requestId = str;
        this.location = location;
        this.roadEntryPoint = latLng;
        this.hoursOfOperation = hoursOfOperation;
        this.poiAddress = poiAddress;
        this.amenities = amenities;
        this.operatingHours = str2;
    }

    public /* synthetic */ PointOfInterestInfo(String str, String str2, String str3, LatLng latLng, LatLng latLng2, List list, PoiAddress poiAddress, List list2, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, latLng, (i2 & 16) != 0 ? null : latLng2, (i2 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? null : poiAddress, (i2 & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i2 & 256) != 0 ? null : str4);
    }

    public final List<PoiAmenity> getAmenities() {
        return this.amenities;
    }

    public final List<PoiOperatingHours> getHoursOfOperation() {
        return this.hoursOfOperation;
    }

    public final String getId() {
        return this.id;
    }

    public final LatLng getLocation() {
        return this.location;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOperatingHours() {
        return this.operatingHours;
    }

    public final PoiAddress getPoiAddress() {
        return this.poiAddress;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final LatLng getRoadEntryPoint() {
        return this.roadEntryPoint;
    }
}
