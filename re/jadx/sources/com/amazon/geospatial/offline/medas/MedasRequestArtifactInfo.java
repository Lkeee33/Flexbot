package com.amazon.geospatial.offline.medas;

import a.Z$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasRequestArtifactInfo;", "", "buildVersion", "", "category", "Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;", "etag", "lastDownloadedTimeEpoch", "", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;Ljava/lang/String;J)V", "getBuildVersion", "()Ljava/lang/String;", "getCategory", "()Lcom/amazon/geospatial/offline/medas/MedasArtifactCategory;", "getEtag", "getLastDownloadedTimeEpoch", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasRequestArtifactInfo {
    private final String buildVersion;
    private final MedasArtifactCategory category;
    private final String etag;
    private final long lastDownloadedTimeEpoch;

    public MedasRequestArtifactInfo(String str, MedasArtifactCategory category, String str2, long j2) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.buildVersion = str;
        this.category = category;
        this.etag = str2;
        this.lastDownloadedTimeEpoch = j2;
    }

    public /* synthetic */ MedasRequestArtifactInfo(String str, MedasArtifactCategory medasArtifactCategory, String str2, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, medasArtifactCategory, (i2 & 4) != 0 ? null : str2, j2);
    }

    public static /* synthetic */ MedasRequestArtifactInfo copy$default(MedasRequestArtifactInfo medasRequestArtifactInfo, String str, MedasArtifactCategory medasArtifactCategory, String str2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = medasRequestArtifactInfo.buildVersion;
        }
        if ((i2 & 2) != 0) {
            medasArtifactCategory = medasRequestArtifactInfo.category;
        }
        if ((i2 & 4) != 0) {
            str2 = medasRequestArtifactInfo.etag;
        }
        if ((i2 & 8) != 0) {
            j2 = medasRequestArtifactInfo.lastDownloadedTimeEpoch;
        }
        String str3 = str2;
        return medasRequestArtifactInfo.copy(str, medasArtifactCategory, str3, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBuildVersion() {
        return this.buildVersion;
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
    public final long getLastDownloadedTimeEpoch() {
        return this.lastDownloadedTimeEpoch;
    }

    public final MedasRequestArtifactInfo copy(String buildVersion, MedasArtifactCategory category, String etag, long lastDownloadedTimeEpoch) {
        Intrinsics.checkNotNullParameter(category, "category");
        return new MedasRequestArtifactInfo(buildVersion, category, etag, lastDownloadedTimeEpoch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasRequestArtifactInfo)) {
            return false;
        }
        MedasRequestArtifactInfo medasRequestArtifactInfo = (MedasRequestArtifactInfo) other;
        return Intrinsics.areEqual(this.buildVersion, medasRequestArtifactInfo.buildVersion) && this.category == medasRequestArtifactInfo.category && Intrinsics.areEqual(this.etag, medasRequestArtifactInfo.etag) && this.lastDownloadedTimeEpoch == medasRequestArtifactInfo.lastDownloadedTimeEpoch;
    }

    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final MedasArtifactCategory getCategory() {
        return this.category;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final long getLastDownloadedTimeEpoch() {
        return this.lastDownloadedTimeEpoch;
    }

    public int hashCode() {
        String str = this.buildVersion;
        int iHashCode = (this.category.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.etag;
        return Long.hashCode(this.lastDownloadedTimeEpoch) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.buildVersion;
        MedasArtifactCategory medasArtifactCategory = this.category;
        String str2 = this.etag;
        long j2 = this.lastDownloadedTimeEpoch;
        StringBuilder sb = new StringBuilder("MedasRequestArtifactInfo(buildVersion=");
        sb.append(str);
        sb.append(", category=");
        sb.append(medasArtifactCategory);
        sb.append(", etag=");
        Z$$ExternalSyntheticOutline0.m(j2, str2, ", lastDownloadedTimeEpoch=", sb);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
