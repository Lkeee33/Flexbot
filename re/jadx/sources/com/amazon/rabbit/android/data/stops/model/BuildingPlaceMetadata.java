package com.amazon.rabbit.android.data.stops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.PlaceAssociationConfidence;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Substop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/BuildingPlaceMetadata;", "", "buildingPlaceId", "", "floorId", "entranceId", "buildingAssociationConfidence", "Lcom/amazon/rabbit/itinerarycontract/PlaceAssociationConfidence;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/itinerarycontract/PlaceAssociationConfidence;)V", "getBuildingPlaceId", "()Ljava/lang/String;", "getFloorId", "getEntranceId", "getBuildingAssociationConfidence", "()Lcom/amazon/rabbit/itinerarycontract/PlaceAssociationConfidence;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BuildingPlaceMetadata {
    private final PlaceAssociationConfidence buildingAssociationConfidence;
    private final String buildingPlaceId;
    private final String entranceId;
    private final String floorId;

    public BuildingPlaceMetadata(String buildingPlaceId, String str, String str2, PlaceAssociationConfidence placeAssociationConfidence) {
        Intrinsics.checkNotNullParameter(buildingPlaceId, "buildingPlaceId");
        this.buildingPlaceId = buildingPlaceId;
        this.floorId = str;
        this.entranceId = str2;
        this.buildingAssociationConfidence = placeAssociationConfidence;
    }

    public /* synthetic */ BuildingPlaceMetadata(String str, String str2, String str3, PlaceAssociationConfidence placeAssociationConfidence, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : placeAssociationConfidence);
    }

    public static /* synthetic */ BuildingPlaceMetadata copy$default(BuildingPlaceMetadata buildingPlaceMetadata, String str, String str2, String str3, PlaceAssociationConfidence placeAssociationConfidence, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = buildingPlaceMetadata.buildingPlaceId;
        }
        if ((i2 & 2) != 0) {
            str2 = buildingPlaceMetadata.floorId;
        }
        if ((i2 & 4) != 0) {
            str3 = buildingPlaceMetadata.entranceId;
        }
        if ((i2 & 8) != 0) {
            placeAssociationConfidence = buildingPlaceMetadata.buildingAssociationConfidence;
        }
        return buildingPlaceMetadata.copy(str, str2, str3, placeAssociationConfidence);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFloorId() {
        return this.floorId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntranceId() {
        return this.entranceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlaceAssociationConfidence getBuildingAssociationConfidence() {
        return this.buildingAssociationConfidence;
    }

    public final BuildingPlaceMetadata copy(String buildingPlaceId, String floorId, String entranceId, PlaceAssociationConfidence buildingAssociationConfidence) {
        Intrinsics.checkNotNullParameter(buildingPlaceId, "buildingPlaceId");
        return new BuildingPlaceMetadata(buildingPlaceId, floorId, entranceId, buildingAssociationConfidence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildingPlaceMetadata)) {
            return false;
        }
        BuildingPlaceMetadata buildingPlaceMetadata = (BuildingPlaceMetadata) other;
        return Intrinsics.areEqual(this.buildingPlaceId, buildingPlaceMetadata.buildingPlaceId) && Intrinsics.areEqual(this.floorId, buildingPlaceMetadata.floorId) && Intrinsics.areEqual(this.entranceId, buildingPlaceMetadata.entranceId) && this.buildingAssociationConfidence == buildingPlaceMetadata.buildingAssociationConfidence;
    }

    public final PlaceAssociationConfidence getBuildingAssociationConfidence() {
        return this.buildingAssociationConfidence;
    }

    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    public final String getEntranceId() {
        return this.entranceId;
    }

    public final String getFloorId() {
        return this.floorId;
    }

    public int hashCode() {
        int iHashCode = this.buildingPlaceId.hashCode() * 31;
        String str = this.floorId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.entranceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PlaceAssociationConfidence placeAssociationConfidence = this.buildingAssociationConfidence;
        return iHashCode3 + (placeAssociationConfidence != null ? placeAssociationConfidence.hashCode() : 0);
    }

    public String toString() {
        String str = this.buildingPlaceId;
        String str2 = this.floorId;
        String str3 = this.entranceId;
        PlaceAssociationConfidence placeAssociationConfidence = this.buildingAssociationConfidence;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BuildingPlaceMetadata(buildingPlaceId=", str, ", floorId=", str2, ", entranceId=");
        sbM.append(str3);
        sbM.append(", buildingAssociationConfidence=");
        sbM.append(placeAssociationConfidence);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
