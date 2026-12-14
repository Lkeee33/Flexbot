package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasArtifactRequest;", "", "regionInfo", "", "Lcom/amazon/geospatial/offline/medas/ArtifactRequestRegionInfo;", "requestContext", "Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestContext;", "metadata", "Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestMetadata;", "<init>", "(Ljava/util/List;Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestContext;Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestMetadata;)V", "getRegionInfo", "()Ljava/util/List;", "getRequestContext", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestContext;", "getMetadata", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactRequestMetadata;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasArtifactRequest {
    private final MedasArtifactRequestMetadata metadata;
    private final List<ArtifactRequestRegionInfo> regionInfo;
    private final MedasArtifactRequestContext requestContext;

    public MedasArtifactRequest(List<ArtifactRequestRegionInfo> regionInfo, MedasArtifactRequestContext medasArtifactRequestContext, MedasArtifactRequestMetadata medasArtifactRequestMetadata) {
        Intrinsics.checkNotNullParameter(regionInfo, "regionInfo");
        this.regionInfo = regionInfo;
        this.requestContext = medasArtifactRequestContext;
        this.metadata = medasArtifactRequestMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MedasArtifactRequest copy$default(MedasArtifactRequest medasArtifactRequest, List list, MedasArtifactRequestContext medasArtifactRequestContext, MedasArtifactRequestMetadata medasArtifactRequestMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = medasArtifactRequest.regionInfo;
        }
        if ((i2 & 2) != 0) {
            medasArtifactRequestContext = medasArtifactRequest.requestContext;
        }
        if ((i2 & 4) != 0) {
            medasArtifactRequestMetadata = medasArtifactRequest.metadata;
        }
        return medasArtifactRequest.copy(list, medasArtifactRequestContext, medasArtifactRequestMetadata);
    }

    public final List<ArtifactRequestRegionInfo> component1() {
        return this.regionInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MedasArtifactRequestContext getRequestContext() {
        return this.requestContext;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MedasArtifactRequestMetadata getMetadata() {
        return this.metadata;
    }

    public final MedasArtifactRequest copy(List<ArtifactRequestRegionInfo> regionInfo, MedasArtifactRequestContext requestContext, MedasArtifactRequestMetadata metadata) {
        Intrinsics.checkNotNullParameter(regionInfo, "regionInfo");
        return new MedasArtifactRequest(regionInfo, requestContext, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasArtifactRequest)) {
            return false;
        }
        MedasArtifactRequest medasArtifactRequest = (MedasArtifactRequest) other;
        return Intrinsics.areEqual(this.regionInfo, medasArtifactRequest.regionInfo) && Intrinsics.areEqual(this.requestContext, medasArtifactRequest.requestContext) && Intrinsics.areEqual(this.metadata, medasArtifactRequest.metadata);
    }

    public final MedasArtifactRequestMetadata getMetadata() {
        return this.metadata;
    }

    public final List<ArtifactRequestRegionInfo> getRegionInfo() {
        return this.regionInfo;
    }

    public final MedasArtifactRequestContext getRequestContext() {
        return this.requestContext;
    }

    public int hashCode() {
        int iHashCode = this.regionInfo.hashCode() * 31;
        MedasArtifactRequestContext medasArtifactRequestContext = this.requestContext;
        int iHashCode2 = (iHashCode + (medasArtifactRequestContext == null ? 0 : medasArtifactRequestContext.hashCode())) * 31;
        MedasArtifactRequestMetadata medasArtifactRequestMetadata = this.metadata;
        return iHashCode2 + (medasArtifactRequestMetadata != null ? medasArtifactRequestMetadata.hashCode() : 0);
    }

    public String toString() {
        return "MedasArtifactRequest(regionInfo=" + this.regionInfo + ", requestContext=" + this.requestContext + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
