package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: Resources.kt */
/* JADX INFO: loaded from: classes24.dex */
@Entity(indices = {@Index(unique = true, value = {Constants.URL_ENCODING}), @Index(name = "resources_accessed", value = {"accessed"})}, tableName = "resources")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003Jz\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0016\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017¨\u00063"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Resources;", "", "id", "", Constants.URL_ENCODING, "", "kind", "", "expires", "modified", "etag", "data", "", "compressed", "accessed", "mustRevalidate", "<init>", "(JLjava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;[BIJI)V", "getId", "()J", "getUrl", "()Ljava/lang/String;", "getKind", "()I", "getExpires", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModified", "getEtag", "getData", "()[B", "getCompressed", "getAccessed", "getMustRevalidate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(JLjava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;[BIJI)Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Resources;", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Resources {
    private final long accessed;

    @ColumnInfo(defaultValue = WebrtcBuildVersion.maint_version)
    private final int compressed;

    @ColumnInfo(typeAffinity = 5)
    private final byte[] data;
    private final String etag;
    private final Long expires;

    @PrimaryKey(autoGenerate = true)
    private final long id;
    private final int kind;
    private final Long modified;

    @ColumnInfo(defaultValue = WebrtcBuildVersion.maint_version, name = "must_revalidate")
    private final int mustRevalidate;
    private final String url;

    public Resources(long j2, String url, int i2, Long l2, Long l3, String str, byte[] bArr, int i3, long j3, int i4) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = j2;
        this.url = url;
        this.kind = i2;
        this.expires = l2;
        this.modified = l3;
        this.etag = str;
        this.data = bArr;
        this.compressed = i3;
        this.accessed = j3;
        this.mustRevalidate = i4;
    }

    public static /* synthetic */ Resources copy$default(Resources resources, long j2, String str, int i2, Long l2, Long l3, String str2, byte[] bArr, int i3, long j3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j2 = resources.id;
        }
        return resources.copy(j2, (i5 & 2) != 0 ? resources.url : str, (i5 & 4) != 0 ? resources.kind : i2, (i5 & 8) != 0 ? resources.expires : l2, (i5 & 16) != 0 ? resources.modified : l3, (i5 & 32) != 0 ? resources.etag : str2, (i5 & 64) != 0 ? resources.data : bArr, (i5 & 128) != 0 ? resources.compressed : i3, (i5 & 256) != 0 ? resources.accessed : j3, (i5 & 512) != 0 ? resources.mustRevalidate : i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getExpires() {
        return this.expires;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getModified() {
        return this.modified;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCompressed() {
        return this.compressed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getAccessed() {
        return this.accessed;
    }

    public final Resources copy(long id, String url, int kind, Long expires, Long modified, String etag, byte[] data, int compressed, long accessed, int mustRevalidate) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new Resources(id, url, kind, expires, modified, etag, data, compressed, accessed, mustRevalidate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Resources)) {
            return false;
        }
        Resources resources = (Resources) other;
        return this.id == resources.id && Intrinsics.areEqual(this.url, resources.url) && this.kind == resources.kind && Intrinsics.areEqual(this.expires, resources.expires) && Intrinsics.areEqual(this.modified, resources.modified) && Intrinsics.areEqual(this.etag, resources.etag) && Intrinsics.areEqual(this.data, resources.data) && this.compressed == resources.compressed && this.accessed == resources.accessed && this.mustRevalidate == resources.mustRevalidate;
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

    public final int getKind() {
        return this.kind;
    }

    public final Long getModified() {
        return this.modified;
    }

    public final int getMustRevalidate() {
        return this.mustRevalidate;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.kind, c$$ExternalSyntheticOutline0.m(Long.hashCode(this.id) * 31, 31, this.url), 31);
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
        String str = this.url;
        int i2 = this.kind;
        Long l2 = this.expires;
        Long l3 = this.modified;
        String str2 = this.etag;
        String string = Arrays.toString(this.data);
        int i3 = this.compressed;
        long j3 = this.accessed;
        int i4 = this.mustRevalidate;
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "Resources(id=", ", url=", str);
        sbM.append(", kind=");
        sbM.append(i2);
        sbM.append(", expires=");
        sbM.append(l2);
        sbM.append(", modified=");
        sbM.append(l3);
        sbM.append(", etag=");
        sbM.append(str2);
        sbM.append(", data=");
        sbM.append(string);
        sbM.append(", compressed=");
        sbM.append(i3);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", accessed=", ", mustRevalidate=", sbM);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i4, sbM);
    }
}
