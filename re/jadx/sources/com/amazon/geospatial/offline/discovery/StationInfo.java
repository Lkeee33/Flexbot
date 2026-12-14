package com.amazon.geospatial.offline.discovery;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006#"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/StationInfo;", "", "regionId", "", "regionName", "boundingBox", "Lcom/amazon/geospatial/offline/discovery/RegionBoundingBox;", "action", "metadata", "Lcom/amazon/geospatial/offline/discovery/BoundingBoxMetadata;", "isRecommendedUsingOperatingArea", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/discovery/RegionBoundingBox;Ljava/lang/String;Lcom/amazon/geospatial/offline/discovery/BoundingBoxMetadata;Z)V", "getRegionId", "()Ljava/lang/String;", "getRegionName", "getBoundingBox", "()Lcom/amazon/geospatial/offline/discovery/RegionBoundingBox;", "getAction", "getMetadata", "()Lcom/amazon/geospatial/offline/discovery/BoundingBoxMetadata;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StationInfo {
    private final String action;
    private final RegionBoundingBox boundingBox;
    private final boolean isRecommendedUsingOperatingArea;
    private final BoundingBoxMetadata metadata;
    private final String regionId;
    private final String regionName;

    public StationInfo(String regionId, String regionName, RegionBoundingBox boundingBox, String action, BoundingBoxMetadata metadata, boolean z2) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.regionId = regionId;
        this.regionName = regionName;
        this.boundingBox = boundingBox;
        this.action = action;
        this.metadata = metadata;
        this.isRecommendedUsingOperatingArea = z2;
    }

    public static /* synthetic */ StationInfo copy$default(StationInfo stationInfo, String str, String str2, RegionBoundingBox regionBoundingBox, String str3, BoundingBoxMetadata boundingBoxMetadata, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stationInfo.regionId;
        }
        if ((i2 & 2) != 0) {
            str2 = stationInfo.regionName;
        }
        if ((i2 & 4) != 0) {
            regionBoundingBox = stationInfo.boundingBox;
        }
        if ((i2 & 8) != 0) {
            str3 = stationInfo.action;
        }
        if ((i2 & 16) != 0) {
            boundingBoxMetadata = stationInfo.metadata;
        }
        if ((i2 & 32) != 0) {
            z2 = stationInfo.isRecommendedUsingOperatingArea;
        }
        BoundingBoxMetadata boundingBoxMetadata2 = boundingBoxMetadata;
        boolean z3 = z2;
        return stationInfo.copy(str, str2, regionBoundingBox, str3, boundingBoxMetadata2, z3);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BoundingBoxMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsRecommendedUsingOperatingArea() {
        return this.isRecommendedUsingOperatingArea;
    }

    public final StationInfo copy(String regionId, String regionName, RegionBoundingBox boundingBox, String action, BoundingBoxMetadata metadata, boolean isRecommendedUsingOperatingArea) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new StationInfo(regionId, regionName, boundingBox, action, metadata, isRecommendedUsingOperatingArea);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StationInfo)) {
            return false;
        }
        StationInfo stationInfo = (StationInfo) other;
        return Intrinsics.areEqual(this.regionId, stationInfo.regionId) && Intrinsics.areEqual(this.regionName, stationInfo.regionName) && Intrinsics.areEqual(this.boundingBox, stationInfo.boundingBox) && Intrinsics.areEqual(this.action, stationInfo.action) && Intrinsics.areEqual(this.metadata, stationInfo.metadata) && this.isRecommendedUsingOperatingArea == stationInfo.isRecommendedUsingOperatingArea;
    }

    public final String getAction() {
        return this.action;
    }

    public final RegionBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final BoundingBoxMetadata getMetadata() {
        return this.metadata;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRecommendedUsingOperatingArea) + ((this.metadata.hashCode() + c$$ExternalSyntheticOutline0.m((this.boundingBox.hashCode() + c$$ExternalSyntheticOutline0.m(this.regionId.hashCode() * 31, 31, this.regionName)) * 31, 31, this.action)) * 31);
    }

    public final boolean isRecommendedUsingOperatingArea() {
        return this.isRecommendedUsingOperatingArea;
    }

    public String toString() {
        String str = this.regionId;
        String str2 = this.regionName;
        RegionBoundingBox regionBoundingBox = this.boundingBox;
        String str3 = this.action;
        BoundingBoxMetadata boundingBoxMetadata = this.metadata;
        boolean z2 = this.isRecommendedUsingOperatingArea;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StationInfo(regionId=", str, ", regionName=", str2, ", boundingBox=");
        sbM.append(regionBoundingBox);
        sbM.append(", action=");
        sbM.append(str3);
        sbM.append(", metadata=");
        sbM.append(boundingBoxMetadata);
        sbM.append(", isRecommendedUsingOperatingArea=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
