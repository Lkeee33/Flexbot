package com.amazon.geospatial.offline.visualtile;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StylesheetResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u000eH\u0096\u0080\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/StylesheetVariantMetadata;", "", "version", "", Constants.URL_ENCODING, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getUrl", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StylesheetVariantMetadata {
    private static final int HASH_MULTIPLIER = 31;
    private final String url;
    private final String version;

    public StylesheetVariantMetadata(String version, String url) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(url, "url");
        this.version = version;
        this.url = url;
    }

    public static /* synthetic */ StylesheetVariantMetadata copy$default(StylesheetVariantMetadata stylesheetVariantMetadata, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stylesheetVariantMetadata.version;
        }
        if ((i2 & 2) != 0) {
            str2 = stylesheetVariantMetadata.url;
        }
        return stylesheetVariantMetadata.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final StylesheetVariantMetadata copy(String version, String url) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(url, "url");
        return new StylesheetVariantMetadata(version, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(StylesheetVariantMetadata.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.geospatial.offline.visualtile.StylesheetVariantMetadata");
        StylesheetVariantMetadata stylesheetVariantMetadata = (StylesheetVariantMetadata) other;
        return Intrinsics.areEqual(this.version, stylesheetVariantMetadata.version) && Intrinsics.areEqual(this.url, stylesheetVariantMetadata.url);
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.url.hashCode() + (this.version.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("StylesheetVariantMetadata(version=", this.version, ", url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
