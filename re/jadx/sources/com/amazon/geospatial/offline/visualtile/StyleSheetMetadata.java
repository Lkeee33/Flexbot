package com.amazon.geospatial.offline.visualtile;

import a.F$$ExternalSyntheticOutline2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StylesheetResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/StyleSheetMetadata;", "", "requestUrl", "", "response", "expiration", "", "modified", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "getRequestUrl", "()Ljava/lang/String;", "getResponse", "getExpiration", "()J", "getModified", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StyleSheetMetadata {
    private final long expiration;
    private final long modified;
    private final String requestUrl;
    private final String response;

    public StyleSheetMetadata(String requestUrl, String response, long j2, long j3) {
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(response, "response");
        this.requestUrl = requestUrl;
        this.response = response;
        this.expiration = j2;
        this.modified = j3;
    }

    public static /* synthetic */ StyleSheetMetadata copy$default(StyleSheetMetadata styleSheetMetadata, String str, String str2, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = styleSheetMetadata.requestUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = styleSheetMetadata.response;
        }
        if ((i2 & 4) != 0) {
            j2 = styleSheetMetadata.expiration;
        }
        if ((i2 & 8) != 0) {
            j3 = styleSheetMetadata.modified;
        }
        long j4 = j3;
        return styleSheetMetadata.copy(str, str2, j2, j4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestUrl() {
        return this.requestUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpiration() {
        return this.expiration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getModified() {
        return this.modified;
    }

    public final StyleSheetMetadata copy(String requestUrl, String response, long expiration, long modified) {
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(response, "response");
        return new StyleSheetMetadata(requestUrl, response, expiration, modified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(StyleSheetMetadata.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.geospatial.offline.visualtile.StyleSheetMetadata");
        return Intrinsics.areEqual(this.requestUrl, ((StyleSheetMetadata) other).requestUrl);
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final long getModified() {
        return this.modified;
    }

    public final String getRequestUrl() {
        return this.requestUrl;
    }

    public final String getResponse() {
        return this.response;
    }

    public int hashCode() {
        return this.requestUrl.hashCode();
    }

    public String toString() {
        String str = this.requestUrl;
        String str2 = this.response;
        long j2 = this.expiration;
        long j3 = this.modified;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StyleSheetMetadata(requestUrl=", str, ", response=", str2, ", expiration=");
        sbM.append(j2);
        return F$$ExternalSyntheticOutline2.m(j3, ", modified=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
