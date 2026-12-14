package com.amazon.geospatial.offline.discovery;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/CellInfo;", "", "regionId", "", "recommendedBuildVersion", "metadata", "", "Lcom/amazon/geospatial/offline/discovery/CellInfoMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getRegionId", "()Ljava/lang/String;", "getRecommendedBuildVersion", "getMetadata", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellInfo {
    private final List<CellInfoMetadata> metadata;
    private final String recommendedBuildVersion;
    private final String regionId;

    public CellInfo(String regionId, String recommendedBuildVersion, List<CellInfoMetadata> metadata) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(recommendedBuildVersion, "recommendedBuildVersion");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.regionId = regionId;
        this.recommendedBuildVersion = recommendedBuildVersion;
        this.metadata = metadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CellInfo copy$default(CellInfo cellInfo, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cellInfo.regionId;
        }
        if ((i2 & 2) != 0) {
            str2 = cellInfo.recommendedBuildVersion;
        }
        if ((i2 & 4) != 0) {
            list = cellInfo.metadata;
        }
        return cellInfo.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRecommendedBuildVersion() {
        return this.recommendedBuildVersion;
    }

    public final List<CellInfoMetadata> component3() {
        return this.metadata;
    }

    public final CellInfo copy(String regionId, String recommendedBuildVersion, List<CellInfoMetadata> metadata) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(recommendedBuildVersion, "recommendedBuildVersion");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new CellInfo(regionId, recommendedBuildVersion, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellInfo)) {
            return false;
        }
        CellInfo cellInfo = (CellInfo) other;
        return Intrinsics.areEqual(this.regionId, cellInfo.regionId) && Intrinsics.areEqual(this.recommendedBuildVersion, cellInfo.recommendedBuildVersion) && Intrinsics.areEqual(this.metadata, cellInfo.metadata);
    }

    public final List<CellInfoMetadata> getMetadata() {
        return this.metadata;
    }

    public final String getRecommendedBuildVersion() {
        return this.recommendedBuildVersion;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public int hashCode() {
        return this.metadata.hashCode() + c$$ExternalSyntheticOutline0.m(this.regionId.hashCode() * 31, 31, this.recommendedBuildVersion);
    }

    public String toString() {
        String str = this.regionId;
        String str2 = this.recommendedBuildVersion;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("CellInfo(regionId=", str, ", recommendedBuildVersion=", str2, ", metadata="), this.metadata, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
