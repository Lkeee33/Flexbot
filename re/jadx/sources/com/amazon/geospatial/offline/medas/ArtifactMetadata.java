package com.amazon.geospatial.offline.medas;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/amazon/geospatial/offline/medas/ArtifactMetadata;", "", "etag", "", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/geospatial/offline/medas/ArtifactSize;", "buildVersion", "styles", "", "Lcom/amazon/geospatial/offline/medas/ArtifactStyle;", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/offline/medas/ArtifactSize;Ljava/lang/String;Ljava/util/List;)V", "getEtag", "()Ljava/lang/String;", "getSize", "()Lcom/amazon/geospatial/offline/medas/ArtifactSize;", "getBuildVersion", "getStyles", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArtifactMetadata {
    private final String buildVersion;
    private final String etag;
    private final ArtifactSize size;
    private final List<ArtifactStyle> styles;

    public ArtifactMetadata() {
        this(null, null, null, null, 15, null);
    }

    public ArtifactMetadata(String etag, ArtifactSize size, String buildVersion, List<ArtifactStyle> list) {
        Intrinsics.checkNotNullParameter(etag, "etag");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(buildVersion, "buildVersion");
        this.etag = etag;
        this.size = size;
        this.buildVersion = buildVersion;
        this.styles = list;
    }

    public /* synthetic */ ArtifactMetadata(String str, ArtifactSize artifactSize, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? new ArtifactSize(null, null, null, 0L, 0L) : artifactSize, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtifactMetadata copy$default(ArtifactMetadata artifactMetadata, String str, ArtifactSize artifactSize, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = artifactMetadata.etag;
        }
        if ((i2 & 2) != 0) {
            artifactSize = artifactMetadata.size;
        }
        if ((i2 & 4) != 0) {
            str2 = artifactMetadata.buildVersion;
        }
        if ((i2 & 8) != 0) {
            list = artifactMetadata.styles;
        }
        return artifactMetadata.copy(str, artifactSize, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArtifactSize getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final List<ArtifactStyle> component4() {
        return this.styles;
    }

    public final ArtifactMetadata copy(String etag, ArtifactSize size, String buildVersion, List<ArtifactStyle> styles) {
        Intrinsics.checkNotNullParameter(etag, "etag");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(buildVersion, "buildVersion");
        return new ArtifactMetadata(etag, size, buildVersion, styles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtifactMetadata)) {
            return false;
        }
        ArtifactMetadata artifactMetadata = (ArtifactMetadata) other;
        return Intrinsics.areEqual(this.etag, artifactMetadata.etag) && Intrinsics.areEqual(this.size, artifactMetadata.size) && Intrinsics.areEqual(this.buildVersion, artifactMetadata.buildVersion) && Intrinsics.areEqual(this.styles, artifactMetadata.styles);
    }

    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final ArtifactSize getSize() {
        return this.size;
    }

    public final List<ArtifactStyle> getStyles() {
        return this.styles;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.size.hashCode() + (this.etag.hashCode() * 31)) * 31, 31, this.buildVersion);
        List<ArtifactStyle> list = this.styles;
        return iM + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        String str = this.etag;
        ArtifactSize artifactSize = this.size;
        String str2 = this.buildVersion;
        List<ArtifactStyle> list = this.styles;
        StringBuilder sb = new StringBuilder("ArtifactMetadata(etag=");
        sb.append(str);
        sb.append(", size=");
        sb.append(artifactSize);
        sb.append(", buildVersion=");
        return Z$$ExternalSyntheticOutline0.m(str2, ", styles=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, list);
    }
}
