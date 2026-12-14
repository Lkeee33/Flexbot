package com.amazon.geospatial.offline.discovery;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/BoundingBoxRequest;", "", "metadata", "Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;", "stationsOnDevice", "", "Lcom/amazon/geospatial/offline/discovery/StationInfoRequest;", "<init>", "(Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;Ljava/util/List;)V", "getMetadata", "()Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;", "getStationsOnDevice", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BoundingBoxRequest {
    private final ManifestMetadata metadata;
    private final List<StationInfoRequest> stationsOnDevice;

    public BoundingBoxRequest(ManifestMetadata metadata, List<StationInfoRequest> stationsOnDevice) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(stationsOnDevice, "stationsOnDevice");
        this.metadata = metadata;
        this.stationsOnDevice = stationsOnDevice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BoundingBoxRequest copy$default(BoundingBoxRequest boundingBoxRequest, ManifestMetadata manifestMetadata, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            manifestMetadata = boundingBoxRequest.metadata;
        }
        if ((i2 & 2) != 0) {
            list = boundingBoxRequest.stationsOnDevice;
        }
        return boundingBoxRequest.copy(manifestMetadata, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ManifestMetadata getMetadata() {
        return this.metadata;
    }

    public final List<StationInfoRequest> component2() {
        return this.stationsOnDevice;
    }

    public final BoundingBoxRequest copy(ManifestMetadata metadata, List<StationInfoRequest> stationsOnDevice) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(stationsOnDevice, "stationsOnDevice");
        return new BoundingBoxRequest(metadata, stationsOnDevice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundingBoxRequest)) {
            return false;
        }
        BoundingBoxRequest boundingBoxRequest = (BoundingBoxRequest) other;
        return Intrinsics.areEqual(this.metadata, boundingBoxRequest.metadata) && Intrinsics.areEqual(this.stationsOnDevice, boundingBoxRequest.stationsOnDevice);
    }

    public final ManifestMetadata getMetadata() {
        return this.metadata;
    }

    public final List<StationInfoRequest> getStationsOnDevice() {
        return this.stationsOnDevice;
    }

    public int hashCode() {
        return this.stationsOnDevice.hashCode() + (this.metadata.hashCode() * 31);
    }

    public String toString() {
        return "BoundingBoxRequest(metadata=" + this.metadata + ", stationsOnDevice=" + this.stationsOnDevice + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
