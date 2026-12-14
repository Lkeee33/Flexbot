package com.amazon.rabbit.android.data.deg;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: BuildingPlaceMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/BuildingPlaceMetadata;", "", "buildingPlaceId", "", "entranceId", "floorId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBuildingPlaceId", "()Ljava/lang/String;", "getEntranceId", "getFloorId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class BuildingPlaceMetadata {
    private final String buildingPlaceId;
    private final String entranceId;
    private final String floorId;

    public BuildingPlaceMetadata(String buildingPlaceId, String str, String str2) {
        Intrinsics.checkNotNullParameter(buildingPlaceId, "buildingPlaceId");
        this.buildingPlaceId = buildingPlaceId;
        this.entranceId = str;
        this.floorId = str2;
    }

    public static /* synthetic */ BuildingPlaceMetadata copy$default(BuildingPlaceMetadata buildingPlaceMetadata, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = buildingPlaceMetadata.buildingPlaceId;
        }
        if ((i2 & 2) != 0) {
            str2 = buildingPlaceMetadata.entranceId;
        }
        if ((i2 & 4) != 0) {
            str3 = buildingPlaceMetadata.floorId;
        }
        return buildingPlaceMetadata.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBuildingPlaceId() {
        return this.buildingPlaceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntranceId() {
        return this.entranceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFloorId() {
        return this.floorId;
    }

    public final BuildingPlaceMetadata copy(String buildingPlaceId, String entranceId, String floorId) {
        Intrinsics.checkNotNullParameter(buildingPlaceId, "buildingPlaceId");
        return new BuildingPlaceMetadata(buildingPlaceId, entranceId, floorId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildingPlaceMetadata)) {
            return false;
        }
        BuildingPlaceMetadata buildingPlaceMetadata = (BuildingPlaceMetadata) other;
        return Intrinsics.areEqual(this.buildingPlaceId, buildingPlaceMetadata.buildingPlaceId) && Intrinsics.areEqual(this.entranceId, buildingPlaceMetadata.entranceId) && Intrinsics.areEqual(this.floorId, buildingPlaceMetadata.floorId);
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
        String str = this.entranceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.floorId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.buildingPlaceId;
        String str2 = this.entranceId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("BuildingPlaceMetadata(buildingPlaceId=", str, ", entranceId=", str2, ", floorId="), this.floorId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
