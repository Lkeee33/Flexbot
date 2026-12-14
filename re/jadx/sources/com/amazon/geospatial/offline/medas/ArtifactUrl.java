package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/amazon/geospatial/offline/medas/ArtifactUrl;", "", "fileUrl", "", "type", "Lcom/amazon/geospatial/offline/medas/ArtifactUrlType;", "subCategory", "Lcom/amazon/geospatial/offline/medas/ArtifactSubCategory;", "checksum", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/offline/medas/ArtifactUrlType;Lcom/amazon/geospatial/offline/medas/ArtifactSubCategory;Ljava/lang/String;)V", "getFileUrl", "()Ljava/lang/String;", "getType", "()Lcom/amazon/geospatial/offline/medas/ArtifactUrlType;", "getSubCategory", "()Lcom/amazon/geospatial/offline/medas/ArtifactSubCategory;", "getChecksum", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArtifactUrl {
    private final String checksum;
    private final String fileUrl;
    private final ArtifactSubCategory subCategory;
    private final ArtifactUrlType type;

    public ArtifactUrl(String fileUrl, ArtifactUrlType type, ArtifactSubCategory subCategory, String str) {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subCategory, "subCategory");
        this.fileUrl = fileUrl;
        this.type = type;
        this.subCategory = subCategory;
        this.checksum = str;
    }

    public /* synthetic */ ArtifactUrl(String str, ArtifactUrlType artifactUrlType, ArtifactSubCategory artifactSubCategory, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, artifactUrlType, artifactSubCategory, (i2 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ ArtifactUrl copy$default(ArtifactUrl artifactUrl, String str, ArtifactUrlType artifactUrlType, ArtifactSubCategory artifactSubCategory, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = artifactUrl.fileUrl;
        }
        if ((i2 & 2) != 0) {
            artifactUrlType = artifactUrl.type;
        }
        if ((i2 & 4) != 0) {
            artifactSubCategory = artifactUrl.subCategory;
        }
        if ((i2 & 8) != 0) {
            str2 = artifactUrl.checksum;
        }
        return artifactUrl.copy(str, artifactUrlType, artifactSubCategory, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArtifactUrlType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ArtifactSubCategory getSubCategory() {
        return this.subCategory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChecksum() {
        return this.checksum;
    }

    public final ArtifactUrl copy(String fileUrl, ArtifactUrlType type, ArtifactSubCategory subCategory, String checksum) {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subCategory, "subCategory");
        return new ArtifactUrl(fileUrl, type, subCategory, checksum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtifactUrl)) {
            return false;
        }
        ArtifactUrl artifactUrl = (ArtifactUrl) other;
        return Intrinsics.areEqual(this.fileUrl, artifactUrl.fileUrl) && this.type == artifactUrl.type && this.subCategory == artifactUrl.subCategory && Intrinsics.areEqual(this.checksum, artifactUrl.checksum);
    }

    public final String getChecksum() {
        return this.checksum;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final ArtifactSubCategory getSubCategory() {
        return this.subCategory;
    }

    public final ArtifactUrlType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.subCategory.hashCode() + ((this.type.hashCode() + (this.fileUrl.hashCode() * 31)) * 31)) * 31;
        String str = this.checksum;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ArtifactUrl(fileUrl=" + this.fileUrl + ", type=" + this.type + ", subCategory=" + this.subCategory + ", checksum=" + this.checksum + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
