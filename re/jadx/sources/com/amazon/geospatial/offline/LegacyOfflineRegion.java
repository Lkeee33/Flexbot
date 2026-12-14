package com.amazon.geospatial.offline;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.geo.client.navigation.LatLngBounds;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyOfflineRegion.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u0019\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0000HÆ\u0003J{\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0000HÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/amazon/geospatial/offline/LegacyOfflineRegion;", "", "boundingBox", "Lcom/amazon/geo/client/navigation/LatLngBounds;", "regionId", "", "regionName", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", MetricsConfigurationConstants.SIZE_KEY, "", "etag", "state", "Lcom/amazon/geospatial/offline/OfflineRegionState;", "stylesheetUrls", "remoteRegion", "<init>", "(Lcom/amazon/geo/client/navigation/LatLngBounds;Ljava/lang/String;Ljava/util/ArrayList;JLjava/lang/String;Lcom/amazon/geospatial/offline/OfflineRegionState;Ljava/util/ArrayList;Lcom/amazon/geospatial/offline/LegacyOfflineRegion;)V", "getBoundingBox", "()Lcom/amazon/geo/client/navigation/LatLngBounds;", "getRegionId", "()Ljava/lang/String;", "getRegionName", "()Ljava/util/ArrayList;", "getSize", "()J", "getEtag", "getState", "()Lcom/amazon/geospatial/offline/OfflineRegionState;", "getStylesheetUrls", "getRemoteRegion", "()Lcom/amazon/geospatial/offline/LegacyOfflineRegion;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LegacyOfflineRegion {
    private final LatLngBounds boundingBox;
    private final String etag;
    private final String regionId;
    private final ArrayList<String> regionName;
    private final LegacyOfflineRegion remoteRegion;
    private final long size;
    private final OfflineRegionState state;
    private final ArrayList<String> stylesheetUrls;

    public LegacyOfflineRegion(LatLngBounds boundingBox, String regionId, ArrayList<String> regionName, long j2, String etag, OfflineRegionState state, ArrayList<String> stylesheetUrls, LegacyOfflineRegion legacyOfflineRegion) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(etag, "etag");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(stylesheetUrls, "stylesheetUrls");
        this.boundingBox = boundingBox;
        this.regionId = regionId;
        this.regionName = regionName;
        this.size = j2;
        this.etag = etag;
        this.state = state;
        this.stylesheetUrls = stylesheetUrls;
        this.remoteRegion = legacyOfflineRegion;
    }

    public /* synthetic */ LegacyOfflineRegion(LatLngBounds latLngBounds, String str, ArrayList arrayList, long j2, String str2, OfflineRegionState offlineRegionState, ArrayList arrayList2, LegacyOfflineRegion legacyOfflineRegion, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(latLngBounds, str, arrayList, j2, str2, offlineRegionState, arrayList2, (i2 & 128) != 0 ? null : legacyOfflineRegion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegacyOfflineRegion copy$default(LegacyOfflineRegion legacyOfflineRegion, LatLngBounds latLngBounds, String str, ArrayList arrayList, long j2, String str2, OfflineRegionState offlineRegionState, ArrayList arrayList2, LegacyOfflineRegion legacyOfflineRegion2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            latLngBounds = legacyOfflineRegion.boundingBox;
        }
        if ((i2 & 2) != 0) {
            str = legacyOfflineRegion.regionId;
        }
        if ((i2 & 4) != 0) {
            arrayList = legacyOfflineRegion.regionName;
        }
        if ((i2 & 8) != 0) {
            j2 = legacyOfflineRegion.size;
        }
        if ((i2 & 16) != 0) {
            str2 = legacyOfflineRegion.etag;
        }
        if ((i2 & 32) != 0) {
            offlineRegionState = legacyOfflineRegion.state;
        }
        if ((i2 & 64) != 0) {
            arrayList2 = legacyOfflineRegion.stylesheetUrls;
        }
        if ((i2 & 128) != 0) {
            legacyOfflineRegion2 = legacyOfflineRegion.remoteRegion;
        }
        long j3 = j2;
        ArrayList arrayList3 = arrayList;
        return legacyOfflineRegion.copy(latLngBounds, str, arrayList3, j3, str2, offlineRegionState, arrayList2, legacyOfflineRegion2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLngBounds getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    public final ArrayList<String> component3() {
        return this.regionName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OfflineRegionState getState() {
        return this.state;
    }

    public final ArrayList<String> component7() {
        return this.stylesheetUrls;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LegacyOfflineRegion getRemoteRegion() {
        return this.remoteRegion;
    }

    public final LegacyOfflineRegion copy(LatLngBounds boundingBox, String regionId, ArrayList<String> regionName, long size, String etag, OfflineRegionState state, ArrayList<String> stylesheetUrls, LegacyOfflineRegion remoteRegion) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(etag, "etag");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(stylesheetUrls, "stylesheetUrls");
        return new LegacyOfflineRegion(boundingBox, regionId, regionName, size, etag, state, stylesheetUrls, remoteRegion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyOfflineRegion)) {
            return false;
        }
        LegacyOfflineRegion legacyOfflineRegion = (LegacyOfflineRegion) other;
        return Intrinsics.areEqual(this.boundingBox, legacyOfflineRegion.boundingBox) && Intrinsics.areEqual(this.regionId, legacyOfflineRegion.regionId) && Intrinsics.areEqual(this.regionName, legacyOfflineRegion.regionName) && this.size == legacyOfflineRegion.size && Intrinsics.areEqual(this.etag, legacyOfflineRegion.etag) && this.state == legacyOfflineRegion.state && Intrinsics.areEqual(this.stylesheetUrls, legacyOfflineRegion.stylesheetUrls) && Intrinsics.areEqual(this.remoteRegion, legacyOfflineRegion.remoteRegion);
    }

    public final LatLngBounds getBoundingBox() {
        return this.boundingBox;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final ArrayList<String> getRegionName() {
        return this.regionName;
    }

    public final LegacyOfflineRegion getRemoteRegion() {
        return this.remoteRegion;
    }

    public final long getSize() {
        return this.size;
    }

    public final OfflineRegionState getState() {
        return this.state;
    }

    public final ArrayList<String> getStylesheetUrls() {
        return this.stylesheetUrls;
    }

    public int hashCode() {
        int iM = DescriptorProtos$$ExternalSyntheticOutline0.m(this.stylesheetUrls, (this.state.hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(DescriptorProtos$$ExternalSyntheticOutline0.m(this.regionName, c$$ExternalSyntheticOutline0.m(this.boundingBox.hashCode() * 31, 31, this.regionId), 31), 31, this.size), 31, this.etag)) * 31, 31);
        LegacyOfflineRegion legacyOfflineRegion = this.remoteRegion;
        return iM + (legacyOfflineRegion == null ? 0 : legacyOfflineRegion.hashCode());
    }

    public String toString() {
        return "LegacyOfflineRegion(boundingBox=" + this.boundingBox + ", regionId=" + this.regionId + ", regionName=" + this.regionName + ", size=" + this.size + ", etag=" + this.etag + ", state=" + this.state + ", stylesheetUrls=" + this.stylesheetUrls + ", remoteRegion=" + this.remoteRegion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
