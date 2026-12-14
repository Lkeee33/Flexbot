package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasManifestRequestPayload.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasManifestRequestPayload;", "", "regionId", "", "metadata", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getRegionId", "()Ljava/lang/String;", "getMetadata", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasManifestRequestPayload {
    private final Map<String, String> metadata;
    private final String regionId;

    public MedasManifestRequestPayload(String regionId, Map<String, String> metadata) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.regionId = regionId;
        this.metadata = metadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MedasManifestRequestPayload copy$default(MedasManifestRequestPayload medasManifestRequestPayload, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = medasManifestRequestPayload.regionId;
        }
        if ((i2 & 2) != 0) {
            map = medasManifestRequestPayload.metadata;
        }
        return medasManifestRequestPayload.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    public final Map<String, String> component2() {
        return this.metadata;
    }

    public final MedasManifestRequestPayload copy(String regionId, Map<String, String> metadata) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new MedasManifestRequestPayload(regionId, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasManifestRequestPayload)) {
            return false;
        }
        MedasManifestRequestPayload medasManifestRequestPayload = (MedasManifestRequestPayload) other;
        return Intrinsics.areEqual(this.regionId, medasManifestRequestPayload.regionId) && Intrinsics.areEqual(this.metadata, medasManifestRequestPayload.metadata);
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public int hashCode() {
        return this.metadata.hashCode() + (this.regionId.hashCode() * 31);
    }

    public String toString() {
        return "MedasManifestRequestPayload(regionId=" + this.regionId + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
