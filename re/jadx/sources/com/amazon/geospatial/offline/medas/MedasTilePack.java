package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedasTilePack.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003¢\u0006\u0002\u0010\u0012J@\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasTilePack;", "", Constants.URL_ENCODING, "", "minZoom", "", "maxZoom", "styleSheetUrls", "", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;[Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getMinZoom", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMaxZoom", "getStyleSheetUrls", "()[Ljava/lang/String;", "[Ljava/lang/String;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;[Ljava/lang/String;)Lcom/amazon/geospatial/offline/medas/MedasTilePack;", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasTilePack {
    private final Double maxZoom;
    private final Double minZoom;
    private final String[] styleSheetUrls;
    private final String url;

    public MedasTilePack(String url, Double d2, Double d3, String[] styleSheetUrls) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(styleSheetUrls, "styleSheetUrls");
        this.url = url;
        this.minZoom = d2;
        this.maxZoom = d3;
        this.styleSheetUrls = styleSheetUrls;
    }

    public static /* synthetic */ MedasTilePack copy$default(MedasTilePack medasTilePack, String str, Double d2, Double d3, String[] strArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = medasTilePack.url;
        }
        if ((i2 & 2) != 0) {
            d2 = medasTilePack.minZoom;
        }
        if ((i2 & 4) != 0) {
            d3 = medasTilePack.maxZoom;
        }
        if ((i2 & 8) != 0) {
            strArr = medasTilePack.styleSheetUrls;
        }
        return medasTilePack.copy(str, d2, d3, strArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getMinZoom() {
        return this.minZoom;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getMaxZoom() {
        return this.maxZoom;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String[] getStyleSheetUrls() {
        return this.styleSheetUrls;
    }

    public final MedasTilePack copy(String url, Double minZoom, Double maxZoom, String[] styleSheetUrls) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(styleSheetUrls, "styleSheetUrls");
        return new MedasTilePack(url, minZoom, maxZoom, styleSheetUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(MedasTilePack.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.geospatial.offline.medas.MedasTilePack");
        MedasTilePack medasTilePack = (MedasTilePack) other;
        return Intrinsics.areEqual(this.url, medasTilePack.url) && Intrinsics.areEqual(this.minZoom, medasTilePack.minZoom) && Intrinsics.areEqual(this.maxZoom, medasTilePack.maxZoom) && Arrays.equals(this.styleSheetUrls, medasTilePack.styleSheetUrls);
    }

    public final Double getMaxZoom() {
        return this.maxZoom;
    }

    public final Double getMinZoom() {
        return this.minZoom;
    }

    public final String[] getStyleSheetUrls() {
        return this.styleSheetUrls;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        Double d2 = this.minZoom;
        int iHashCode2 = (iHashCode + (d2 != null ? Double.hashCode(d2.doubleValue()) : 0)) * 31;
        Double d3 = this.maxZoom;
        return ((iHashCode2 + (d3 != null ? Double.hashCode(d3.doubleValue()) : 0)) * 31) + Arrays.hashCode(this.styleSheetUrls);
    }

    public String toString() {
        return "MedasTilePack(url=" + this.url + ", minZoom=" + this.minZoom + ", maxZoom=" + this.maxZoom + ", styleSheetUrls=" + Arrays.toString(this.styleSheetUrls) + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
