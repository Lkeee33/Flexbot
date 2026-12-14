package com.amazon.geospatial.offline.discovery;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/Recommendation;", "", "buildVersion", "", "status", "recommendedAction", "metadata", "Lcom/amazon/geospatial/offline/discovery/RecommendationMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/discovery/RecommendationMetadata;)V", "getBuildVersion", "()Ljava/lang/String;", "getStatus", "getRecommendedAction", "getMetadata", "()Lcom/amazon/geospatial/offline/discovery/RecommendationMetadata;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Recommendation {
    private final String buildVersion;
    private final RecommendationMetadata metadata;
    private final String recommendedAction;
    private final String status;

    public Recommendation(String str, String str2, String str3, RecommendationMetadata recommendationMetadata) {
        this.buildVersion = str;
        this.status = str2;
        this.recommendedAction = str3;
        this.metadata = recommendationMetadata;
    }

    public static /* synthetic */ Recommendation copy$default(Recommendation recommendation, String str, String str2, String str3, RecommendationMetadata recommendationMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recommendation.buildVersion;
        }
        if ((i2 & 2) != 0) {
            str2 = recommendation.status;
        }
        if ((i2 & 4) != 0) {
            str3 = recommendation.recommendedAction;
        }
        if ((i2 & 8) != 0) {
            recommendationMetadata = recommendation.metadata;
        }
        return recommendation.copy(str, str2, str3, recommendationMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBuildVersion() {
        return this.buildVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRecommendedAction() {
        return this.recommendedAction;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RecommendationMetadata getMetadata() {
        return this.metadata;
    }

    public final Recommendation copy(String buildVersion, String status, String recommendedAction, RecommendationMetadata metadata) {
        return new Recommendation(buildVersion, status, recommendedAction, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Recommendation)) {
            return false;
        }
        Recommendation recommendation = (Recommendation) other;
        return Intrinsics.areEqual(this.buildVersion, recommendation.buildVersion) && Intrinsics.areEqual(this.status, recommendation.status) && Intrinsics.areEqual(this.recommendedAction, recommendation.recommendedAction) && Intrinsics.areEqual(this.metadata, recommendation.metadata);
    }

    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final RecommendationMetadata getMetadata() {
        return this.metadata;
    }

    public final String getRecommendedAction() {
        return this.recommendedAction;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.buildVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recommendedAction;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        RecommendationMetadata recommendationMetadata = this.metadata;
        return iHashCode3 + (recommendationMetadata != null ? recommendationMetadata.hashCode() : 0);
    }

    public String toString() {
        String str = this.buildVersion;
        String str2 = this.status;
        String str3 = this.recommendedAction;
        RecommendationMetadata recommendationMetadata = this.metadata;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Recommendation(buildVersion=", str, ", status=", str2, ", recommendedAction=");
        sbM.append(str3);
        sbM.append(", metadata=");
        sbM.append(recommendationMetadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
