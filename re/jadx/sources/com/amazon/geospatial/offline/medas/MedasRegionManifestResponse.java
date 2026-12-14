package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasRegionManifestResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0013JX\u0010\u0019\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0004HÖ\u0081\u0004R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasRegionManifestResponse;", "", "mapPackUrls", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "navPackUrls", "dbTilePack", "Lcom/amazon/geospatial/offline/medas/MedasTilePack;", "expirationTime", "", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/amazon/geospatial/offline/medas/MedasTilePack;Ljava/lang/Integer;)V", "getMapPackUrls", "()Ljava/util/ArrayList;", "getNavPackUrls", "getDbTilePack", "()Lcom/amazon/geospatial/offline/medas/MedasTilePack;", "getExpirationTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/amazon/geospatial/offline/medas/MedasTilePack;Ljava/lang/Integer;)Lcom/amazon/geospatial/offline/medas/MedasRegionManifestResponse;", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasRegionManifestResponse {
    private final MedasTilePack dbTilePack;
    private final Integer expirationTime;
    private final ArrayList<String> mapPackUrls;
    private final ArrayList<String> navPackUrls;

    public MedasRegionManifestResponse(ArrayList<String> mapPackUrls, ArrayList<String> navPackUrls, MedasTilePack dbTilePack, Integer num) {
        Intrinsics.checkNotNullParameter(mapPackUrls, "mapPackUrls");
        Intrinsics.checkNotNullParameter(navPackUrls, "navPackUrls");
        Intrinsics.checkNotNullParameter(dbTilePack, "dbTilePack");
        this.mapPackUrls = mapPackUrls;
        this.navPackUrls = navPackUrls;
        this.dbTilePack = dbTilePack;
        this.expirationTime = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MedasRegionManifestResponse copy$default(MedasRegionManifestResponse medasRegionManifestResponse, ArrayList arrayList, ArrayList arrayList2, MedasTilePack medasTilePack, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = medasRegionManifestResponse.mapPackUrls;
        }
        if ((i2 & 2) != 0) {
            arrayList2 = medasRegionManifestResponse.navPackUrls;
        }
        if ((i2 & 4) != 0) {
            medasTilePack = medasRegionManifestResponse.dbTilePack;
        }
        if ((i2 & 8) != 0) {
            num = medasRegionManifestResponse.expirationTime;
        }
        return medasRegionManifestResponse.copy(arrayList, arrayList2, medasTilePack, num);
    }

    public final ArrayList<String> component1() {
        return this.mapPackUrls;
    }

    public final ArrayList<String> component2() {
        return this.navPackUrls;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MedasTilePack getDbTilePack() {
        return this.dbTilePack;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getExpirationTime() {
        return this.expirationTime;
    }

    public final MedasRegionManifestResponse copy(ArrayList<String> mapPackUrls, ArrayList<String> navPackUrls, MedasTilePack dbTilePack, Integer expirationTime) {
        Intrinsics.checkNotNullParameter(mapPackUrls, "mapPackUrls");
        Intrinsics.checkNotNullParameter(navPackUrls, "navPackUrls");
        Intrinsics.checkNotNullParameter(dbTilePack, "dbTilePack");
        return new MedasRegionManifestResponse(mapPackUrls, navPackUrls, dbTilePack, expirationTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasRegionManifestResponse)) {
            return false;
        }
        MedasRegionManifestResponse medasRegionManifestResponse = (MedasRegionManifestResponse) other;
        return Intrinsics.areEqual(this.mapPackUrls, medasRegionManifestResponse.mapPackUrls) && Intrinsics.areEqual(this.navPackUrls, medasRegionManifestResponse.navPackUrls) && Intrinsics.areEqual(this.dbTilePack, medasRegionManifestResponse.dbTilePack) && Intrinsics.areEqual(this.expirationTime, medasRegionManifestResponse.expirationTime);
    }

    public final MedasTilePack getDbTilePack() {
        return this.dbTilePack;
    }

    public final Integer getExpirationTime() {
        return this.expirationTime;
    }

    public final ArrayList<String> getMapPackUrls() {
        return this.mapPackUrls;
    }

    public final ArrayList<String> getNavPackUrls() {
        return this.navPackUrls;
    }

    public int hashCode() {
        int iHashCode = (this.dbTilePack.hashCode() + DescriptorProtos$$ExternalSyntheticOutline0.m(this.navPackUrls, this.mapPackUrls.hashCode() * 31, 31)) * 31;
        Integer num = this.expirationTime;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "MedasRegionManifestResponse(mapPackUrls=" + this.mapPackUrls + ", navPackUrls=" + this.navPackUrls + ", dbTilePack=" + this.dbTilePack + ", expirationTime=" + this.expirationTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
