package com.amazon.geospatial.offline.discovery;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/CellUpdateRequest;", "", "metadata", "Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;", "cellIdsOnDevice", "", "Lcom/amazon/geospatial/offline/discovery/OnDeviceRegion;", "<init>", "(Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;Ljava/util/List;)V", "getMetadata", "()Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;", "getCellIdsOnDevice", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellUpdateRequest {
    private final List<OnDeviceRegion> cellIdsOnDevice;
    private final ManifestMetadata metadata;

    public CellUpdateRequest(ManifestMetadata metadata, List<OnDeviceRegion> cellIdsOnDevice) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(cellIdsOnDevice, "cellIdsOnDevice");
        this.metadata = metadata;
        this.cellIdsOnDevice = cellIdsOnDevice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CellUpdateRequest copy$default(CellUpdateRequest cellUpdateRequest, ManifestMetadata manifestMetadata, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            manifestMetadata = cellUpdateRequest.metadata;
        }
        if ((i2 & 2) != 0) {
            list = cellUpdateRequest.cellIdsOnDevice;
        }
        return cellUpdateRequest.copy(manifestMetadata, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ManifestMetadata getMetadata() {
        return this.metadata;
    }

    public final List<OnDeviceRegion> component2() {
        return this.cellIdsOnDevice;
    }

    public final CellUpdateRequest copy(ManifestMetadata metadata, List<OnDeviceRegion> cellIdsOnDevice) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(cellIdsOnDevice, "cellIdsOnDevice");
        return new CellUpdateRequest(metadata, cellIdsOnDevice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellUpdateRequest)) {
            return false;
        }
        CellUpdateRequest cellUpdateRequest = (CellUpdateRequest) other;
        return Intrinsics.areEqual(this.metadata, cellUpdateRequest.metadata) && Intrinsics.areEqual(this.cellIdsOnDevice, cellUpdateRequest.cellIdsOnDevice);
    }

    public final List<OnDeviceRegion> getCellIdsOnDevice() {
        return this.cellIdsOnDevice;
    }

    public final ManifestMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return this.cellIdsOnDevice.hashCode() + (this.metadata.hashCode() * 31);
    }

    public String toString() {
        return "CellUpdateRequest(metadata=" + this.metadata + ", cellIdsOnDevice=" + this.cellIdsOnDevice + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
