package com.amazon.geospatial.offline.medas;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasListV3Etag.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasListV3Etag;", "", "regionInfoEtag", "", "navigationEtag", "visualizationEtag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRegionInfoEtag", "()Ljava/lang/String;", "getNavigationEtag", "getVisualizationEtag", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasListV3Etag {
    private final String navigationEtag;
    private final String regionInfoEtag;
    private final String visualizationEtag;

    public MedasListV3Etag(String regionInfoEtag, String navigationEtag, String visualizationEtag) {
        Intrinsics.checkNotNullParameter(regionInfoEtag, "regionInfoEtag");
        Intrinsics.checkNotNullParameter(navigationEtag, "navigationEtag");
        Intrinsics.checkNotNullParameter(visualizationEtag, "visualizationEtag");
        this.regionInfoEtag = regionInfoEtag;
        this.navigationEtag = navigationEtag;
        this.visualizationEtag = visualizationEtag;
    }

    public static /* synthetic */ MedasListV3Etag copy$default(MedasListV3Etag medasListV3Etag, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = medasListV3Etag.regionInfoEtag;
        }
        if ((i2 & 2) != 0) {
            str2 = medasListV3Etag.navigationEtag;
        }
        if ((i2 & 4) != 0) {
            str3 = medasListV3Etag.visualizationEtag;
        }
        return medasListV3Etag.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionInfoEtag() {
        return this.regionInfoEtag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNavigationEtag() {
        return this.navigationEtag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVisualizationEtag() {
        return this.visualizationEtag;
    }

    public final MedasListV3Etag copy(String regionInfoEtag, String navigationEtag, String visualizationEtag) {
        Intrinsics.checkNotNullParameter(regionInfoEtag, "regionInfoEtag");
        Intrinsics.checkNotNullParameter(navigationEtag, "navigationEtag");
        Intrinsics.checkNotNullParameter(visualizationEtag, "visualizationEtag");
        return new MedasListV3Etag(regionInfoEtag, navigationEtag, visualizationEtag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasListV3Etag)) {
            return false;
        }
        MedasListV3Etag medasListV3Etag = (MedasListV3Etag) other;
        return Intrinsics.areEqual(this.regionInfoEtag, medasListV3Etag.regionInfoEtag) && Intrinsics.areEqual(this.navigationEtag, medasListV3Etag.navigationEtag) && Intrinsics.areEqual(this.visualizationEtag, medasListV3Etag.visualizationEtag);
    }

    public final String getNavigationEtag() {
        return this.navigationEtag;
    }

    public final String getRegionInfoEtag() {
        return this.regionInfoEtag;
    }

    public final String getVisualizationEtag() {
        return this.visualizationEtag;
    }

    public int hashCode() {
        return this.visualizationEtag.hashCode() + c$$ExternalSyntheticOutline0.m(this.regionInfoEtag.hashCode() * 31, 31, this.navigationEtag);
    }

    public String toString() {
        String str = this.regionInfoEtag;
        String str2 = this.navigationEtag;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("MedasListV3Etag(regionInfoEtag=", str, ", navigationEtag=", str2, ", visualizationEtag="), this.visualizationEtag, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
