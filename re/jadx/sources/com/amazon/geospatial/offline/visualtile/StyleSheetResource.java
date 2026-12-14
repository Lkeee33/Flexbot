package com.amazon.geospatial.offline.visualtile;

import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StylesheetResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/StyleSheetResource;", "", "resourceUrl", "", "expiration", "", "<init>", "(Ljava/lang/String;J)V", "getResourceUrl", "()Ljava/lang/String;", "getExpiration", "()J", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StyleSheetResource {
    private final long expiration;
    private final String resourceUrl;

    public StyleSheetResource(String resourceUrl, long j2) {
        Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
        this.resourceUrl = resourceUrl;
        this.expiration = j2;
    }

    public static /* synthetic */ StyleSheetResource copy$default(StyleSheetResource styleSheetResource, String str, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = styleSheetResource.resourceUrl;
        }
        if ((i2 & 2) != 0) {
            j2 = styleSheetResource.expiration;
        }
        return styleSheetResource.copy(str, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getExpiration() {
        return this.expiration;
    }

    public final StyleSheetResource copy(String resourceUrl, long expiration) {
        Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
        return new StyleSheetResource(resourceUrl, expiration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(StyleSheetResource.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.geospatial.offline.visualtile.StyleSheetResource");
        return Intrinsics.areEqual(this.resourceUrl, ((StyleSheetResource) other).resourceUrl);
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public int hashCode() {
        return this.resourceUrl.hashCode();
    }

    public String toString() {
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.expiration, "StyleSheetResource(resourceUrl=", this.resourceUrl, ", expiration=");
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
