package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasListRegionsResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasListRegionsResponse;", "", "regions", "", "Lcom/amazon/geospatial/offline/medas/MedasRegionInfo;", "<init>", "([Lcom/amazon/geospatial/offline/medas/MedasRegionInfo;)V", "getRegions", "()[Lcom/amazon/geospatial/offline/medas/MedasRegionInfo;", "[Lcom/amazon/geospatial/offline/medas/MedasRegionInfo;", "equals", "", "other", "hashCode", "", "component1", "copy", "([Lcom/amazon/geospatial/offline/medas/MedasRegionInfo;)Lcom/amazon/geospatial/offline/medas/MedasListRegionsResponse;", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasListRegionsResponse {
    private final MedasRegionInfo[] regions;

    public MedasListRegionsResponse(MedasRegionInfo[] regions) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        this.regions = regions;
    }

    public static /* synthetic */ MedasListRegionsResponse copy$default(MedasListRegionsResponse medasListRegionsResponse, MedasRegionInfo[] medasRegionInfoArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            medasRegionInfoArr = medasListRegionsResponse.regions;
        }
        return medasListRegionsResponse.copy(medasRegionInfoArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MedasRegionInfo[] getRegions() {
        return this.regions;
    }

    public final MedasListRegionsResponse copy(MedasRegionInfo[] regions) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        return new MedasListRegionsResponse(regions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(MedasListRegionsResponse.class, other != null ? other.getClass() : null)) {
            return false;
        }
        MedasRegionInfo[] medasRegionInfoArr = this.regions;
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.geospatial.offline.medas.MedasListRegionsResponse");
        return Arrays.equals(medasRegionInfoArr, ((MedasListRegionsResponse) other).regions);
    }

    public final MedasRegionInfo[] getRegions() {
        return this.regions;
    }

    public int hashCode() {
        return Arrays.hashCode(this.regions);
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("MedasListRegionsResponse(regions=", Arrays.toString(this.regions), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
