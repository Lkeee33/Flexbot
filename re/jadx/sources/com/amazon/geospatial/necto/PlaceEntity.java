package com.amazon.geospatial.necto;

import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bHÆ\u0003J{\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bHÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006."}, d2 = {"Lcom/amazon/geospatial/necto/PlaceEntity;", "", "id", "", "type", "buildingOutline", "Lcom/amazon/geospatial/necto/NectoGeometry;", "parcel", "geofence", "Lcom/amazon/geospatial/necto/NectoGeofence;", "accessPoints", "", "Lcom/amazon/geospatial/necto/NectoAccessPoint;", "paths", "Lcom/amazon/geospatial/necto/NectoPath;", "navHints", "Lcom/amazon/geospatial/necto/NectoNavHint;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/necto/NectoGeometry;Lcom/amazon/geospatial/necto/NectoGeometry;Lcom/amazon/geospatial/necto/NectoGeofence;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getType", "getBuildingOutline", "()Lcom/amazon/geospatial/necto/NectoGeometry;", "getParcel", "getGeofence", "()Lcom/amazon/geospatial/necto/NectoGeofence;", "getAccessPoints", "()Ljava/util/List;", "getPaths", "getNavHints", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaceEntity {
    private final List<NectoAccessPoint> accessPoints;
    private final NectoGeometry buildingOutline;
    private final NectoGeofence geofence;
    private final String id;
    private final List<NectoNavHint> navHints;
    private final NectoGeometry parcel;
    private final List<NectoPath> paths;
    private final String type;

    public PlaceEntity(String str, String str2, NectoGeometry nectoGeometry, NectoGeometry nectoGeometry2, NectoGeofence nectoGeofence, List<NectoAccessPoint> list, List<NectoPath> list2, List<NectoNavHint> list3) {
        this.id = str;
        this.type = str2;
        this.buildingOutline = nectoGeometry;
        this.parcel = nectoGeometry2;
        this.geofence = nectoGeofence;
        this.accessPoints = list;
        this.paths = list2;
        this.navHints = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaceEntity copy$default(PlaceEntity placeEntity, String str, String str2, NectoGeometry nectoGeometry, NectoGeometry nectoGeometry2, NectoGeofence nectoGeofence, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = placeEntity.id;
        }
        if ((i2 & 2) != 0) {
            str2 = placeEntity.type;
        }
        if ((i2 & 4) != 0) {
            nectoGeometry = placeEntity.buildingOutline;
        }
        if ((i2 & 8) != 0) {
            nectoGeometry2 = placeEntity.parcel;
        }
        if ((i2 & 16) != 0) {
            nectoGeofence = placeEntity.geofence;
        }
        if ((i2 & 32) != 0) {
            list = placeEntity.accessPoints;
        }
        if ((i2 & 64) != 0) {
            list2 = placeEntity.paths;
        }
        if ((i2 & 128) != 0) {
            list3 = placeEntity.navHints;
        }
        List list4 = list2;
        List list5 = list3;
        NectoGeofence nectoGeofence2 = nectoGeofence;
        List list6 = list;
        return placeEntity.copy(str, str2, nectoGeometry, nectoGeometry2, nectoGeofence2, list6, list4, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NectoGeometry getBuildingOutline() {
        return this.buildingOutline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NectoGeometry getParcel() {
        return this.parcel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NectoGeofence getGeofence() {
        return this.geofence;
    }

    public final List<NectoAccessPoint> component6() {
        return this.accessPoints;
    }

    public final List<NectoPath> component7() {
        return this.paths;
    }

    public final List<NectoNavHint> component8() {
        return this.navHints;
    }

    public final PlaceEntity copy(String id, String type, NectoGeometry buildingOutline, NectoGeometry parcel, NectoGeofence geofence, List<NectoAccessPoint> accessPoints, List<NectoPath> paths, List<NectoNavHint> navHints) {
        return new PlaceEntity(id, type, buildingOutline, parcel, geofence, accessPoints, paths, navHints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceEntity)) {
            return false;
        }
        PlaceEntity placeEntity = (PlaceEntity) other;
        return Intrinsics.areEqual(this.id, placeEntity.id) && Intrinsics.areEqual(this.type, placeEntity.type) && Intrinsics.areEqual(this.buildingOutline, placeEntity.buildingOutline) && Intrinsics.areEqual(this.parcel, placeEntity.parcel) && Intrinsics.areEqual(this.geofence, placeEntity.geofence) && Intrinsics.areEqual(this.accessPoints, placeEntity.accessPoints) && Intrinsics.areEqual(this.paths, placeEntity.paths) && Intrinsics.areEqual(this.navHints, placeEntity.navHints);
    }

    public final List<NectoAccessPoint> getAccessPoints() {
        return this.accessPoints;
    }

    public final NectoGeometry getBuildingOutline() {
        return this.buildingOutline;
    }

    public final NectoGeofence getGeofence() {
        return this.geofence;
    }

    public final String getId() {
        return this.id;
    }

    public final List<NectoNavHint> getNavHints() {
        return this.navHints;
    }

    public final NectoGeometry getParcel() {
        return this.parcel;
    }

    public final List<NectoPath> getPaths() {
        return this.paths;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        NectoGeometry nectoGeometry = this.buildingOutline;
        int iHashCode3 = (iHashCode2 + (nectoGeometry == null ? 0 : nectoGeometry.hashCode())) * 31;
        NectoGeometry nectoGeometry2 = this.parcel;
        int iHashCode4 = (iHashCode3 + (nectoGeometry2 == null ? 0 : nectoGeometry2.hashCode())) * 31;
        NectoGeofence nectoGeofence = this.geofence;
        int iHashCode5 = (iHashCode4 + (nectoGeofence == null ? 0 : nectoGeofence.hashCode())) * 31;
        List<NectoAccessPoint> list = this.accessPoints;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<NectoPath> list2 = this.paths;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<NectoNavHint> list3 = this.navHints;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.type;
        NectoGeometry nectoGeometry = this.buildingOutline;
        NectoGeometry nectoGeometry2 = this.parcel;
        NectoGeofence nectoGeofence = this.geofence;
        List<NectoAccessPoint> list = this.accessPoints;
        List<NectoPath> list2 = this.paths;
        List<NectoNavHint> list3 = this.navHints;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PlaceEntity(id=", str, ", type=", str2, ", buildingOutline=");
        sbM.append(nectoGeometry);
        sbM.append(", parcel=");
        sbM.append(nectoGeometry2);
        sbM.append(", geofence=");
        sbM.append(nectoGeofence);
        sbM.append(", accessPoints=");
        sbM.append(list);
        sbM.append(", paths=");
        return ArraySet$$ExternalSyntheticOutline0.m(sbM, list2, ", navHints=", list3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
