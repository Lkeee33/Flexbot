package com.amazon.geospatial.offline.medas;

import a.Z$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasServerRecommendationArtifactInfo;", "", "action", "Lcom/amazon/geospatial/offline/medas/MedasArtifactAction;", "category", "Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;", "etag", "", "buildVersion", "", "<init>", "(Lcom/amazon/geospatial/offline/medas/MedasArtifactAction;Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;Ljava/lang/String;J)V", "getAction", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactAction;", "getCategory", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;", "getEtag", "()Ljava/lang/String;", "getBuildVersion", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasServerRecommendationArtifactInfo {
    private final MedasArtifactAction action;
    private final long buildVersion;
    private final MedasArtifactCategory category;
    private final String etag;

    public MedasServerRecommendationArtifactInfo() {
        this(null, null, null, 0L, 15, null);
    }

    public MedasServerRecommendationArtifactInfo(MedasArtifactAction action, MedasArtifactCategory category, String str, long j2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(category, "category");
        this.action = action;
        this.category = category;
        this.etag = str;
        this.buildVersion = j2;
    }

    public /* synthetic */ MedasServerRecommendationArtifactInfo(MedasArtifactAction medasArtifactAction, MedasArtifactCategory medasArtifactCategory, String str, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MedasArtifactAction.UNKNOWN : medasArtifactAction, (i2 & 2) != 0 ? MedasArtifactCategory.UNKNOWN : medasArtifactCategory, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? -1L : j2);
    }

    public static /* synthetic */ MedasServerRecommendationArtifactInfo copy$default(MedasServerRecommendationArtifactInfo medasServerRecommendationArtifactInfo, MedasArtifactAction medasArtifactAction, MedasArtifactCategory medasArtifactCategory, String str, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            medasArtifactAction = medasServerRecommendationArtifactInfo.action;
        }
        if ((i2 & 2) != 0) {
            medasArtifactCategory = medasServerRecommendationArtifactInfo.category;
        }
        if ((i2 & 4) != 0) {
            str = medasServerRecommendationArtifactInfo.etag;
        }
        if ((i2 & 8) != 0) {
            j2 = medasServerRecommendationArtifactInfo.buildVersion;
        }
        String str2 = str;
        return medasServerRecommendationArtifactInfo.copy(medasArtifactAction, medasArtifactCategory, str2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MedasArtifactAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MedasArtifactCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getBuildVersion() {
        return this.buildVersion;
    }

    public final MedasServerRecommendationArtifactInfo copy(MedasArtifactAction action, MedasArtifactCategory category, String etag, long buildVersion) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(category, "category");
        return new MedasServerRecommendationArtifactInfo(action, category, etag, buildVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasServerRecommendationArtifactInfo)) {
            return false;
        }
        MedasServerRecommendationArtifactInfo medasServerRecommendationArtifactInfo = (MedasServerRecommendationArtifactInfo) other;
        return this.action == medasServerRecommendationArtifactInfo.action && this.category == medasServerRecommendationArtifactInfo.category && Intrinsics.areEqual(this.etag, medasServerRecommendationArtifactInfo.etag) && this.buildVersion == medasServerRecommendationArtifactInfo.buildVersion;
    }

    public final MedasArtifactAction getAction() {
        return this.action;
    }

    public final long getBuildVersion() {
        return this.buildVersion;
    }

    public final MedasArtifactCategory getCategory() {
        return this.category;
    }

    public final String getEtag() {
        return this.etag;
    }

    public int hashCode() {
        int iHashCode = (this.category.hashCode() + (this.action.hashCode() * 31)) * 31;
        String str = this.etag;
        return Long.hashCode(this.buildVersion) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        MedasArtifactAction medasArtifactAction = this.action;
        MedasArtifactCategory medasArtifactCategory = this.category;
        String str = this.etag;
        long j2 = this.buildVersion;
        StringBuilder sb = new StringBuilder("MedasServerRecommendationArtifactInfo(action=");
        sb.append(medasArtifactAction);
        sb.append(", category=");
        sb.append(medasArtifactCategory);
        sb.append(", etag=");
        Z$$ExternalSyntheticOutline0.m(j2, str, ", buildVersion=", sb);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
