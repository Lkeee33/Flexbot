package com.amazon.geospatial.offline.medas;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasRegionInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0019\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J[\u0010\u001b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasRegionInfo;", "", "boundingBox", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "regionId", "", "regionName", "regionSize", "Lcom/amazon/geospatial/offline/medas/MedasRegionSize;", "etag", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Lcom/amazon/geospatial/offline/medas/MedasRegionSize;Ljava/lang/String;)V", "getBoundingBox", "()Ljava/util/ArrayList;", "getRegionId", "()Ljava/lang/String;", "getRegionName", "getRegionSize", "()Lcom/amazon/geospatial/offline/medas/MedasRegionSize;", "getEtag", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasRegionInfo {
    private final ArrayList<Double> boundingBox;
    private final String etag;
    private final String regionId;
    private final ArrayList<String> regionName;
    private final MedasRegionSize regionSize;

    public MedasRegionInfo(ArrayList<Double> boundingBox, String regionId, ArrayList<String> regionName, MedasRegionSize regionSize, String etag) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(regionSize, "regionSize");
        Intrinsics.checkNotNullParameter(etag, "etag");
        this.boundingBox = boundingBox;
        this.regionId = regionId;
        this.regionName = regionName;
        this.regionSize = regionSize;
        this.etag = etag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MedasRegionInfo copy$default(MedasRegionInfo medasRegionInfo, ArrayList arrayList, String str, ArrayList arrayList2, MedasRegionSize medasRegionSize, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = medasRegionInfo.boundingBox;
        }
        if ((i2 & 2) != 0) {
            str = medasRegionInfo.regionId;
        }
        if ((i2 & 4) != 0) {
            arrayList2 = medasRegionInfo.regionName;
        }
        if ((i2 & 8) != 0) {
            medasRegionSize = medasRegionInfo.regionSize;
        }
        if ((i2 & 16) != 0) {
            str2 = medasRegionInfo.etag;
        }
        String str3 = str2;
        ArrayList arrayList3 = arrayList2;
        return medasRegionInfo.copy(arrayList, str, arrayList3, medasRegionSize, str3);
    }

    public final ArrayList<Double> component1() {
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
    public final MedasRegionSize getRegionSize() {
        return this.regionSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    public final MedasRegionInfo copy(ArrayList<Double> boundingBox, String regionId, ArrayList<String> regionName, MedasRegionSize regionSize, String etag) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(regionSize, "regionSize");
        Intrinsics.checkNotNullParameter(etag, "etag");
        return new MedasRegionInfo(boundingBox, regionId, regionName, regionSize, etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasRegionInfo)) {
            return false;
        }
        MedasRegionInfo medasRegionInfo = (MedasRegionInfo) other;
        return Intrinsics.areEqual(this.boundingBox, medasRegionInfo.boundingBox) && Intrinsics.areEqual(this.regionId, medasRegionInfo.regionId) && Intrinsics.areEqual(this.regionName, medasRegionInfo.regionName) && Intrinsics.areEqual(this.regionSize, medasRegionInfo.regionSize) && Intrinsics.areEqual(this.etag, medasRegionInfo.etag);
    }

    public final ArrayList<Double> getBoundingBox() {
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

    public final MedasRegionSize getRegionSize() {
        return this.regionSize;
    }

    public int hashCode() {
        return this.etag.hashCode() + ((this.regionSize.hashCode() + DescriptorProtos$$ExternalSyntheticOutline0.m(this.regionName, c$$ExternalSyntheticOutline0.m(this.boundingBox.hashCode() * 31, 31, this.regionId), 31)) * 31);
    }

    public String toString() {
        ArrayList<Double> arrayList = this.boundingBox;
        String str = this.regionId;
        ArrayList<String> arrayList2 = this.regionName;
        MedasRegionSize medasRegionSize = this.regionSize;
        String str2 = this.etag;
        StringBuilder sb = new StringBuilder("MedasRegionInfo(boundingBox=");
        sb.append(arrayList);
        sb.append(", regionId=");
        sb.append(str);
        sb.append(", regionName=");
        sb.append(arrayList2);
        sb.append(", regionSize=");
        sb.append(medasRegionSize);
        sb.append(", etag=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
