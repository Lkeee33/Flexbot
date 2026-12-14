package com.amazon.geospatial.offline.medas;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/geospatial/offline/medas/ResponseRegionMetadata;", "", "regionId", "", "regionName", "boundingBox", "Lcom/amazon/geospatial/offline/medas/MedasBoundingBox;", "releaseId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/medas/MedasBoundingBox;Ljava/lang/String;)V", "getRegionId", "()Ljava/lang/String;", "getRegionName", "getBoundingBox", "()Lcom/amazon/geospatial/offline/medas/MedasBoundingBox;", "getReleaseId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ResponseRegionMetadata {
    private final MedasBoundingBox boundingBox;
    private final String regionId;
    private final String regionName;
    private final String releaseId;

    public ResponseRegionMetadata(String regionId, String regionName, MedasBoundingBox boundingBox, String releaseId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(releaseId, "releaseId");
        this.regionId = regionId;
        this.regionName = regionName;
        this.boundingBox = boundingBox;
        this.releaseId = releaseId;
    }

    public static /* synthetic */ ResponseRegionMetadata copy$default(ResponseRegionMetadata responseRegionMetadata, String str, String str2, MedasBoundingBox medasBoundingBox, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = responseRegionMetadata.regionId;
        }
        if ((i2 & 2) != 0) {
            str2 = responseRegionMetadata.regionName;
        }
        if ((i2 & 4) != 0) {
            medasBoundingBox = responseRegionMetadata.boundingBox;
        }
        if ((i2 & 8) != 0) {
            str3 = responseRegionMetadata.releaseId;
        }
        return responseRegionMetadata.copy(str, str2, medasBoundingBox, str3);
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
    public final MedasBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReleaseId() {
        return this.releaseId;
    }

    public final ResponseRegionMetadata copy(String regionId, String regionName, MedasBoundingBox boundingBox, String releaseId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(releaseId, "releaseId");
        return new ResponseRegionMetadata(regionId, regionName, boundingBox, releaseId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseRegionMetadata)) {
            return false;
        }
        ResponseRegionMetadata responseRegionMetadata = (ResponseRegionMetadata) other;
        return Intrinsics.areEqual(this.regionId, responseRegionMetadata.regionId) && Intrinsics.areEqual(this.regionName, responseRegionMetadata.regionName) && Intrinsics.areEqual(this.boundingBox, responseRegionMetadata.boundingBox) && Intrinsics.areEqual(this.releaseId, responseRegionMetadata.releaseId);
    }

    public final MedasBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public final String getReleaseId() {
        return this.releaseId;
    }

    public int hashCode() {
        return this.releaseId.hashCode() + ((this.boundingBox.hashCode() + c$$ExternalSyntheticOutline0.m(this.regionId.hashCode() * 31, 31, this.regionName)) * 31);
    }

    public String toString() {
        String str = this.regionId;
        String str2 = this.regionName;
        MedasBoundingBox medasBoundingBox = this.boundingBox;
        String str3 = this.releaseId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ResponseRegionMetadata(regionId=", str, ", regionName=", str2, ", boundingBox=");
        sbM.append(medasBoundingBox);
        sbM.append(", releaseId=");
        sbM.append(str3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
