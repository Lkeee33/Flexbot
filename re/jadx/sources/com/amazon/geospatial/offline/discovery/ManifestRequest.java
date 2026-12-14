package com.amazon.geospatial.offline.discovery;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/ManifestRequest;", "", "buildVersionOnDevice", "", "metadata", "Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;)V", "getBuildVersionOnDevice", "()Ljava/lang/String;", "getMetadata", "()Lcom/amazon/geospatial/offline/discovery/ManifestMetadata;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManifestRequest {
    private final String buildVersionOnDevice;
    private final ManifestMetadata metadata;

    public ManifestRequest(String buildVersionOnDevice, ManifestMetadata metadata) {
        Intrinsics.checkNotNullParameter(buildVersionOnDevice, "buildVersionOnDevice");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.buildVersionOnDevice = buildVersionOnDevice;
        this.metadata = metadata;
    }

    public static /* synthetic */ ManifestRequest copy$default(ManifestRequest manifestRequest, String str, ManifestMetadata manifestMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manifestRequest.buildVersionOnDevice;
        }
        if ((i2 & 2) != 0) {
            manifestMetadata = manifestRequest.metadata;
        }
        return manifestRequest.copy(str, manifestMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBuildVersionOnDevice() {
        return this.buildVersionOnDevice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ManifestMetadata getMetadata() {
        return this.metadata;
    }

    public final ManifestRequest copy(String buildVersionOnDevice, ManifestMetadata metadata) {
        Intrinsics.checkNotNullParameter(buildVersionOnDevice, "buildVersionOnDevice");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new ManifestRequest(buildVersionOnDevice, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestRequest)) {
            return false;
        }
        ManifestRequest manifestRequest = (ManifestRequest) other;
        return Intrinsics.areEqual(this.buildVersionOnDevice, manifestRequest.buildVersionOnDevice) && Intrinsics.areEqual(this.metadata, manifestRequest.metadata);
    }

    public final String getBuildVersionOnDevice() {
        return this.buildVersionOnDevice;
    }

    public final ManifestMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return this.metadata.hashCode() + (this.buildVersionOnDevice.hashCode() * 31);
    }

    public String toString() {
        return "ManifestRequest(buildVersionOnDevice=" + this.buildVersionOnDevice + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
