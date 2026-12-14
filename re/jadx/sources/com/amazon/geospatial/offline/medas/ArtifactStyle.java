package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasArtifactResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/offline/medas/ArtifactStyle;", "", Constants.URL_ENCODING, "", com.facebook.hermes.intl.Constants.SENSITIVITY_VARIANT, "Lcom/amazon/geospatial/offline/medas/VisualizationStyleVariant;", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/offline/medas/VisualizationStyleVariant;)V", "getUrl", "()Ljava/lang/String;", "getVariant", "()Lcom/amazon/geospatial/offline/medas/VisualizationStyleVariant;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArtifactStyle {
    private final String url;
    private final VisualizationStyleVariant variant;

    public ArtifactStyle(String url, VisualizationStyleVariant variant) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(variant, "variant");
        this.url = url;
        this.variant = variant;
    }

    public static /* synthetic */ ArtifactStyle copy$default(ArtifactStyle artifactStyle, String str, VisualizationStyleVariant visualizationStyleVariant, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = artifactStyle.url;
        }
        if ((i2 & 2) != 0) {
            visualizationStyleVariant = artifactStyle.variant;
        }
        return artifactStyle.copy(str, visualizationStyleVariant);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VisualizationStyleVariant getVariant() {
        return this.variant;
    }

    public final ArtifactStyle copy(String url, VisualizationStyleVariant variant) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(variant, "variant");
        return new ArtifactStyle(url, variant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArtifactStyle)) {
            return false;
        }
        ArtifactStyle artifactStyle = (ArtifactStyle) other;
        return Intrinsics.areEqual(this.url, artifactStyle.url) && this.variant == artifactStyle.variant;
    }

    public final String getUrl() {
        return this.url;
    }

    public final VisualizationStyleVariant getVariant() {
        return this.variant;
    }

    public int hashCode() {
        return this.variant.hashCode() + (this.url.hashCode() * 31);
    }

    public String toString() {
        return "ArtifactStyle(url=" + this.url + ", variant=" + this.variant + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
