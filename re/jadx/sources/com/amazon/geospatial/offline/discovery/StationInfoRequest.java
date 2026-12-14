package com.amazon.geospatial.offline.discovery;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/StationInfoRequest;", "", "regionId", "", "regionName", "boundingBox", "Lcom/amazon/geospatial/offline/discovery/RegionBoundingBox;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/discovery/RegionBoundingBox;)V", "getRegionId", "()Ljava/lang/String;", "getRegionName", "getBoundingBox", "()Lcom/amazon/geospatial/offline/discovery/RegionBoundingBox;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StationInfoRequest {
    private final RegionBoundingBox boundingBox;
    private final String regionId;
    private final String regionName;

    public StationInfoRequest(String regionId, String regionName, RegionBoundingBox boundingBox) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        this.regionId = regionId;
        this.regionName = regionName;
        this.boundingBox = boundingBox;
    }

    public static /* synthetic */ StationInfoRequest copy$default(StationInfoRequest stationInfoRequest, String str, String str2, RegionBoundingBox regionBoundingBox, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stationInfoRequest.regionId;
        }
        if ((i2 & 2) != 0) {
            str2 = stationInfoRequest.regionName;
        }
        if ((i2 & 4) != 0) {
            regionBoundingBox = stationInfoRequest.boundingBox;
        }
        return stationInfoRequest.copy(str, str2, regionBoundingBox);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RegionBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final StationInfoRequest copy(String regionId, String regionName, RegionBoundingBox boundingBox) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        return new StationInfoRequest(regionId, regionName, boundingBox);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StationInfoRequest)) {
            return false;
        }
        StationInfoRequest stationInfoRequest = (StationInfoRequest) other;
        return Intrinsics.areEqual(this.regionId, stationInfoRequest.regionId) && Intrinsics.areEqual(this.regionName, stationInfoRequest.regionName) && Intrinsics.areEqual(this.boundingBox, stationInfoRequest.boundingBox);
    }

    public final RegionBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public int hashCode() {
        return this.boundingBox.hashCode() + c$$ExternalSyntheticOutline0.m(this.regionId.hashCode() * 31, 31, this.regionName);
    }

    public String toString() {
        String str = this.regionId;
        String str2 = this.regionName;
        RegionBoundingBox regionBoundingBox = this.boundingBox;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StationInfoRequest(regionId=", str, ", regionName=", str2, ", boundingBox=");
        sbM.append(regionBoundingBox);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
