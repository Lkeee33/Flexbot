package com.amazon.geospatial.offline.medas;

import a.B$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/amazon/geospatial/offline/medas/ArtifactData;", "", "isCompressed", "", "compression", "", "urls", "", "Lcom/amazon/geospatial/offline/medas/ArtifactUrl;", "source", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "()Z", "getCompression", "()Ljava/lang/String;", "getUrls", "()Ljava/util/List;", "getSource", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArtifactData {
    private final String compression;
    private final boolean isCompressed;
    private final String source;
    private final List<ArtifactUrl> urls;

    public ArtifactData(boolean z2, String str, List<ArtifactUrl> urls, String source) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(source, "source");
        this.isCompressed = z2;
        this.compression = str;
        this.urls = urls;
        this.source = source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtifactData copy$default(ArtifactData artifactData, boolean z2, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = artifactData.isCompressed;
        }
        if ((i2 & 2) != 0) {
            str = artifactData.compression;
        }
        if ((i2 & 4) != 0) {
            list = artifactData.urls;
        }
        if ((i2 & 8) != 0) {
            str2 = artifactData.source;
        }
        return artifactData.copy(z2, str, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCompressed() {
        return this.isCompressed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCompression() {
        return this.compression;
    }

    public final List<ArtifactUrl> component3() {
        return this.urls;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final ArtifactData copy(boolean isCompressed, String compression, List<ArtifactUrl> urls, String source) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ArtifactData(isCompressed, compression, urls, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtifactData)) {
            return false;
        }
        ArtifactData artifactData = (ArtifactData) other;
        return this.isCompressed == artifactData.isCompressed && Intrinsics.areEqual(this.compression, artifactData.compression) && Intrinsics.areEqual(this.urls, artifactData.urls) && Intrinsics.areEqual(this.source, artifactData.source);
    }

    public final String getCompression() {
        return this.compression;
    }

    public final String getSource() {
        return this.source;
    }

    public final List<ArtifactUrl> getUrls() {
        return this.urls;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isCompressed) * 31;
        String str = this.compression;
        return this.source.hashCode() + B$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.urls);
    }

    public final boolean isCompressed() {
        return this.isCompressed;
    }

    public String toString() {
        boolean z2 = this.isCompressed;
        String str = this.compression;
        return FloatFloatMap$$ExternalSyntheticOutline0.m(", source=", this.source, CrashDetailKeys.CLOSED_PARENTHESIS, GraphLocation$$ExternalSyntheticOutline0.m("ArtifactData(isCompressed=", ", compression=", str, ", urls=", z2), this.urls);
    }
}
