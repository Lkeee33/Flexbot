package com.amazon.geospatial.offline.discovery;

import androidx.core.app.NotificationCompat;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/ManifestResponse;", "", NotificationCompat.CATEGORY_RECOMMENDATION, "", "Lcom/amazon/geospatial/offline/discovery/Recommendation;", "manifest", "Lcom/amazon/geospatial/offline/discovery/Manifest;", "<init>", "(Ljava/util/List;Lcom/amazon/geospatial/offline/discovery/Manifest;)V", "getRecommendation", "()Ljava/util/List;", "getManifest", "()Lcom/amazon/geospatial/offline/discovery/Manifest;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManifestResponse {
    private final Manifest manifest;
    private final List<Recommendation> recommendation;

    public ManifestResponse(List<Recommendation> list, Manifest manifest) {
        this.recommendation = list;
        this.manifest = manifest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManifestResponse copy$default(ManifestResponse manifestResponse, List list, Manifest manifest, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = manifestResponse.recommendation;
        }
        if ((i2 & 2) != 0) {
            manifest = manifestResponse.manifest;
        }
        return manifestResponse.copy(list, manifest);
    }

    public final List<Recommendation> component1() {
        return this.recommendation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Manifest getManifest() {
        return this.manifest;
    }

    public final ManifestResponse copy(List<Recommendation> recommendation, Manifest manifest) {
        return new ManifestResponse(recommendation, manifest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestResponse)) {
            return false;
        }
        ManifestResponse manifestResponse = (ManifestResponse) other;
        return Intrinsics.areEqual(this.recommendation, manifestResponse.recommendation) && Intrinsics.areEqual(this.manifest, manifestResponse.manifest);
    }

    public final Manifest getManifest() {
        return this.manifest;
    }

    public final List<Recommendation> getRecommendation() {
        return this.recommendation;
    }

    public int hashCode() {
        List<Recommendation> list = this.recommendation;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Manifest manifest = this.manifest;
        return iHashCode + (manifest != null ? manifest.hashCode() : 0);
    }

    public String toString() {
        return "ManifestResponse(recommendation=" + this.recommendation + ", manifest=" + this.manifest + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
