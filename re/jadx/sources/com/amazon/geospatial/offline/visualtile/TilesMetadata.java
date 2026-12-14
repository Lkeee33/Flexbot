package com.amazon.geospatial.offline.visualtile;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.geospatial.offline.visualtile.download.DownloadRequestType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import com.google.crypto.tink.aead.AesGcmProtoSerialization$$ExternalSyntheticLambda2;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: VisualTilesMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b4\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010=\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010A\u001a\u00020\bHÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J¬\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010EJ\u0014\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0083\u0004J\n\u0010J\u001a\u00020\bHÖ\u0081\u0004J\n\u0010K\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0018\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b%\u0010#\"\u0004\b&\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010*R\u001a\u0010\u0010\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010*R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010\u0013\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u00101R\u0014\u0010\u0014\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0014\u0010\u0015\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001e¨\u0006L"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/TilesMetadata;", "Lcom/amazon/geospatial/offline/visualtile/VisualTilesMetadata;", "metadataType", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", "templateURL", "", Constants.URL_ENCODING, "pixelRatio", "", "z", "x", "y", "expires", "", "modified", "etag", "dataFilePath", "data", "", "compressed", "accessed", "mustRevalidate", "<init>", "(Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;[BIJI)V", "getMetadataType", "()Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", "getTemplateURL", "()Ljava/lang/String;", "getUrl", "getPixelRatio", "()I", "getZ", "getX", "getY", "getExpires", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModified", "setModified", "(Ljava/lang/Long;)V", "getEtag", "setEtag", "(Ljava/lang/String;)V", "getDataFilePath", "setDataFilePath", "getData", "()[B", "getCompressed", "setCompressed", "(I)V", "getAccessed", "()J", "getMustRevalidate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;[BIJI)Lcom/amazon/geospatial/offline/visualtile/TilesMetadata;", "equals", "", "other", "", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TilesMetadata implements VisualTilesMetadata {
    private final long accessed;
    private int compressed;
    private final byte[] data;
    private String dataFilePath;
    private String etag;
    private final Long expires;
    private final DownloadRequestType metadataType;
    private Long modified;
    private final int mustRevalidate;
    private final int pixelRatio;
    private final String templateURL;
    private final String url;
    private final int x;
    private final int y;
    private final int z;

    public TilesMetadata(DownloadRequestType metadataType, String templateURL, String url, int i2, int i3, int i4, int i5, Long l2, Long l3, String str, String dataFilePath, byte[] bArr, int i6, long j2, int i7) {
        Intrinsics.checkNotNullParameter(metadataType, "metadataType");
        Intrinsics.checkNotNullParameter(templateURL, "templateURL");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dataFilePath, "dataFilePath");
        this.metadataType = metadataType;
        this.templateURL = templateURL;
        this.url = url;
        this.pixelRatio = i2;
        this.z = i3;
        this.x = i4;
        this.y = i5;
        this.expires = l2;
        this.modified = l3;
        this.etag = str;
        this.dataFilePath = dataFilePath;
        this.data = bArr;
        this.compressed = i6;
        this.accessed = j2;
        this.mustRevalidate = i7;
    }

    public /* synthetic */ TilesMetadata(DownloadRequestType downloadRequestType, String str, String str2, int i2, int i3, int i4, int i5, Long l2, Long l3, String str3, String str4, byte[] bArr, int i6, long j2, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(downloadRequestType, str, str2, (i8 & 8) != 0 ? 1 : i2, i3, i4, i5, (i8 & 128) != 0 ? null : l2, (i8 & 256) != 0 ? null : l3, (i8 & 512) != 0 ? null : str3, (i8 & 1024) != 0 ? "" : str4, (i8 & 2048) != 0 ? null : bArr, (i8 & 4096) != 0 ? 1 : i6, j2, (i8 & 16384) != 0 ? 1 : i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DownloadRequestType getMetadataType() {
        return this.metadataType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDataFilePath() {
        return this.dataFilePath;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getCompressed() {
        return this.compressed;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getAccessed() {
        return this.accessed;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getMustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTemplateURL() {
        return this.templateURL;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPixelRatio() {
        return this.pixelRatio;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getExpires() {
        return this.expires;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getModified() {
        return this.modified;
    }

    public final TilesMetadata copy(DownloadRequestType metadataType, String templateURL, String url, int pixelRatio, int z2, int x2, int y2, Long expires, Long modified, String etag, String dataFilePath, byte[] data, int compressed, long accessed, int mustRevalidate) {
        Intrinsics.checkNotNullParameter(metadataType, "metadataType");
        Intrinsics.checkNotNullParameter(templateURL, "templateURL");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dataFilePath, "dataFilePath");
        return new TilesMetadata(metadataType, templateURL, url, pixelRatio, z2, x2, y2, expires, modified, etag, dataFilePath, data, compressed, accessed, mustRevalidate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TilesMetadata)) {
            return false;
        }
        TilesMetadata tilesMetadata = (TilesMetadata) other;
        return this.metadataType == tilesMetadata.metadataType && Intrinsics.areEqual(this.templateURL, tilesMetadata.templateURL) && Intrinsics.areEqual(this.url, tilesMetadata.url) && this.pixelRatio == tilesMetadata.pixelRatio && this.z == tilesMetadata.z && this.x == tilesMetadata.x && this.y == tilesMetadata.y && Intrinsics.areEqual(this.expires, tilesMetadata.expires) && Intrinsics.areEqual(this.modified, tilesMetadata.modified) && Intrinsics.areEqual(this.etag, tilesMetadata.etag) && Intrinsics.areEqual(this.dataFilePath, tilesMetadata.dataFilePath) && Intrinsics.areEqual(this.data, tilesMetadata.data) && this.compressed == tilesMetadata.compressed && this.accessed == tilesMetadata.accessed && this.mustRevalidate == tilesMetadata.mustRevalidate;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public long getAccessed() {
        return this.accessed;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public int getCompressed() {
        return this.compressed;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public byte[] getData() {
        return this.data;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public String getDataFilePath() {
        return this.dataFilePath;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public String getEtag() {
        return this.etag;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public Long getExpires() {
        return this.expires;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public DownloadRequestType getMetadataType() {
        return this.metadataType;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public Long getModified() {
        return this.modified;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public int getMustRevalidate() {
        return this.mustRevalidate;
    }

    public final int getPixelRatio() {
        return this.pixelRatio;
    }

    public final String getTemplateURL() {
        return this.templateURL;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public String getUrl() {
        return this.url;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int getZ() {
        return this.z;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.y, F$$ExternalSyntheticOutline0.m(this.x, F$$ExternalSyntheticOutline0.m(this.z, F$$ExternalSyntheticOutline0.m(this.pixelRatio, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.metadataType.hashCode() * 31, 31, this.templateURL), 31, this.url), 31), 31), 31), 31);
        Long l2 = this.expires;
        int iHashCode = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.modified;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.etag;
        int iM2 = c$$ExternalSyntheticOutline0.m((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.dataFilePath);
        byte[] bArr = this.data;
        return Integer.hashCode(this.mustRevalidate) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.compressed, (iM2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31, 31), 31, this.accessed);
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public void setCompressed(int i2) {
        this.compressed = i2;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public void setDataFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataFilePath = str;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public void setEtag(String str) {
        this.etag = str;
    }

    @Override // com.amazon.geospatial.offline.visualtile.VisualTilesMetadata
    public void setModified(Long l2) {
        this.modified = l2;
    }

    public String toString() {
        DownloadRequestType downloadRequestType = this.metadataType;
        String str = this.templateURL;
        String str2 = this.url;
        int i2 = this.pixelRatio;
        int i3 = this.z;
        int i4 = this.x;
        int i5 = this.y;
        Long l2 = this.expires;
        Long l3 = this.modified;
        String str3 = this.etag;
        String str4 = this.dataFilePath;
        String string = Arrays.toString(this.data);
        int i6 = this.compressed;
        long j2 = this.accessed;
        int i7 = this.mustRevalidate;
        StringBuilder sb = new StringBuilder("TilesMetadata(metadataType=");
        sb.append(downloadRequestType);
        sb.append(", templateURL=");
        sb.append(str);
        sb.append(", url=");
        F$$ExternalSyntheticOutline3.m(i2, str2, ", pixelRatio=", ", z=", sb);
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", x=", ", y=", sb);
        sb.append(i5);
        sb.append(", expires=");
        sb.append(l2);
        sb.append(", modified=");
        StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, l3, ", etag=", str3, ", dataFilePath=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", data=", string, ", compressed=");
        sb.append(i6);
        sb.append(", accessed=");
        sb.append(j2);
        return AesGcmProtoSerialization$$ExternalSyntheticLambda2.m(sb, ", mustRevalidate=", i7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
