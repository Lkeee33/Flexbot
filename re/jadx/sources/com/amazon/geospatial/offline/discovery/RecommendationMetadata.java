package com.amazon.geospatial.offline.discovery;

import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/RecommendationMetadata;", "", "rsmVersion", "", "navpackFormatVersion", "", "", "zLevel", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRsmVersion", "()Ljava/lang/String;", "getNavpackFormatVersion", "()Ljava/util/List;", "getZLevel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecommendationMetadata {
    private final List<Integer> navpackFormatVersion;
    private final String rsmVersion;
    private final List<Integer> zLevel;

    public RecommendationMetadata(String str, List<Integer> list, List<Integer> list2) {
        this.rsmVersion = str;
        this.navpackFormatVersion = list;
        this.zLevel = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendationMetadata copy$default(RecommendationMetadata recommendationMetadata, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recommendationMetadata.rsmVersion;
        }
        if ((i2 & 2) != 0) {
            list = recommendationMetadata.navpackFormatVersion;
        }
        if ((i2 & 4) != 0) {
            list2 = recommendationMetadata.zLevel;
        }
        return recommendationMetadata.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRsmVersion() {
        return this.rsmVersion;
    }

    public final List<Integer> component2() {
        return this.navpackFormatVersion;
    }

    public final List<Integer> component3() {
        return this.zLevel;
    }

    public final RecommendationMetadata copy(String rsmVersion, List<Integer> navpackFormatVersion, List<Integer> zLevel) {
        return new RecommendationMetadata(rsmVersion, navpackFormatVersion, zLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationMetadata)) {
            return false;
        }
        RecommendationMetadata recommendationMetadata = (RecommendationMetadata) other;
        return Intrinsics.areEqual(this.rsmVersion, recommendationMetadata.rsmVersion) && Intrinsics.areEqual(this.navpackFormatVersion, recommendationMetadata.navpackFormatVersion) && Intrinsics.areEqual(this.zLevel, recommendationMetadata.zLevel);
    }

    public final List<Integer> getNavpackFormatVersion() {
        return this.navpackFormatVersion;
    }

    public final String getRsmVersion() {
        return this.rsmVersion;
    }

    public final List<Integer> getZLevel() {
        return this.zLevel;
    }

    public int hashCode() {
        String str = this.rsmVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.navpackFormatVersion;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.zLevel;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        String str = this.rsmVersion;
        List<Integer> list = this.navpackFormatVersion;
        return D$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("RecommendationMetadata(rsmVersion=", str, ", navpackFormatVersion=", ", zLevel=", list), this.zLevel, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
