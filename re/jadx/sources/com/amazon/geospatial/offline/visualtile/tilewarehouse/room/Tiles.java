package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: Tiles.kt */
/* JADX INFO: loaded from: classes24.dex */
@Entity(indices = {@Index(unique = true, value = {"url_template", "pixel_ratio", "z", "x", "y"}), @Index(name = "tiles_accessed", value = {"accessed"})}, tableName = "tiles")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u0098\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u00106J\u0014\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010:\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001a¨\u0006<"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Tiles;", "", "id", "", "urlTemplate", "", "pixelRatio", "", "z", "x", "y", "expires", "modified", "etag", "data", "", "compressed", "accessed", "mustRevalidate", "<init>", "(JLjava/lang/String;IIIILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;[BIJI)V", "getId", "()J", "getUrlTemplate", "()Ljava/lang/String;", "getPixelRatio", "()I", "getZ", "getX", "getY", "getExpires", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModified", "getEtag", "getData", "()[B", "getCompressed", "getAccessed", "getMustRevalidate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(JLjava/lang/String;IIIILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;[BIJI)Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Tiles;", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Tiles {
    private final long accessed;

    @ColumnInfo(defaultValue = WebrtcBuildVersion.maint_version)
    private final int compressed;

    @ColumnInfo(typeAffinity = 5)
    private final byte[] data;
    private final String etag;
    private final Long expires;

    @PrimaryKey(autoGenerate = true)
    private final long id;
    private final Long modified;

    @ColumnInfo(defaultValue = WebrtcBuildVersion.maint_version, name = "must_revalidate")
    private final int mustRevalidate;

    @ColumnInfo(name = "pixel_ratio")
    private final int pixelRatio;

    @ColumnInfo(name = "url_template")
    private final String urlTemplate;
    private final int x;
    private final int y;
    private final int z;

    public Tiles(long j2, String urlTemplate, int i2, int i3, int i4, int i5, Long l2, Long l3, String str, byte[] bArr, int i6, long j3, int i7) {
        Intrinsics.checkNotNullParameter(urlTemplate, "urlTemplate");
        this.id = j2;
        this.urlTemplate = urlTemplate;
        this.pixelRatio = i2;
        this.z = i3;
        this.x = i4;
        this.y = i5;
        this.expires = l2;
        this.modified = l3;
        this.etag = str;
        this.data = bArr;
        this.compressed = i6;
        this.accessed = j3;
        this.mustRevalidate = i7;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getCompressed() {
        return this.compressed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getAccessed() {
        return this.accessed;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getMustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrlTemplate() {
        return this.urlTemplate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPixelRatio() {
        return this.pixelRatio;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getExpires() {
        return this.expires;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getModified() {
        return this.modified;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    public final Tiles copy(long id, String urlTemplate, int pixelRatio, int z2, int x2, int y2, Long expires, Long modified, String etag, byte[] data, int compressed, long accessed, int mustRevalidate) {
        Intrinsics.checkNotNullParameter(urlTemplate, "urlTemplate");
        return new Tiles(id, urlTemplate, pixelRatio, z2, x2, y2, expires, modified, etag, data, compressed, accessed, mustRevalidate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tiles)) {
            return false;
        }
        Tiles tiles = (Tiles) other;
        return this.id == tiles.id && Intrinsics.areEqual(this.urlTemplate, tiles.urlTemplate) && this.pixelRatio == tiles.pixelRatio && this.z == tiles.z && this.x == tiles.x && this.y == tiles.y && Intrinsics.areEqual(this.expires, tiles.expires) && Intrinsics.areEqual(this.modified, tiles.modified) && Intrinsics.areEqual(this.etag, tiles.etag) && Intrinsics.areEqual(this.data, tiles.data) && this.compressed == tiles.compressed && this.accessed == tiles.accessed && this.mustRevalidate == tiles.mustRevalidate;
    }

    public final long getAccessed() {
        return this.accessed;
    }

    public final int getCompressed() {
        return this.compressed;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final Long getExpires() {
        return this.expires;
    }

    public final long getId() {
        return this.id;
    }

    public final Long getModified() {
        return this.modified;
    }

    public final int getMustRevalidate() {
        return this.mustRevalidate;
    }

    public final int getPixelRatio() {
        return this.pixelRatio;
    }

    public final String getUrlTemplate() {
        return this.urlTemplate;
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
        int iM = F$$ExternalSyntheticOutline0.m(this.y, F$$ExternalSyntheticOutline0.m(this.x, F$$ExternalSyntheticOutline0.m(this.z, F$$ExternalSyntheticOutline0.m(this.pixelRatio, c$$ExternalSyntheticOutline0.m(Long.hashCode(this.id) * 31, 31, this.urlTemplate), 31), 31), 31), 31);
        Long l2 = this.expires;
        int iHashCode = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.modified;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.etag;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        byte[] bArr = this.data;
        return Integer.hashCode(this.mustRevalidate) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.compressed, (iHashCode3 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31, 31), 31, this.accessed);
    }

    public String toString() {
        long j2 = this.id;
        String str = this.urlTemplate;
        int i2 = this.pixelRatio;
        int i3 = this.z;
        int i4 = this.x;
        int i5 = this.y;
        Long l2 = this.expires;
        Long l3 = this.modified;
        String str2 = this.etag;
        String string = Arrays.toString(this.data);
        int i6 = this.compressed;
        long j3 = this.accessed;
        int i7 = this.mustRevalidate;
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "Tiles(id=", ", urlTemplate=", str);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i2, i3, ", pixelRatio=", ", z=", sbM);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i4, i5, ", x=", ", y=", sbM);
        sbM.append(", expires=");
        sbM.append(l2);
        sbM.append(", modified=");
        sbM.append(l3);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", etag=", str2, ", data=", string);
        sbM.append(", compressed=");
        sbM.append(i6);
        sbM.append(", accessed=");
        sbM.append(j3);
        sbM.append(", mustRevalidate=");
        sbM.append(i7);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
