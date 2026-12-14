package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import androidx.room.ColumnInfo;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tiles.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/TileKey;", "", "id", "", "urlTemplate", "", "pixelRatio", "", "z", "x", "y", "<init>", "(JLjava/lang/String;IIII)V", "getId", "()J", "getUrlTemplate", "()Ljava/lang/String;", "getPixelRatio", "()I", "getZ", "getX", "getY", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TileKey {
    private final long id;

    @ColumnInfo(name = "pixel_ratio")
    private final int pixelRatio;

    @ColumnInfo(name = "url_template")
    private final String urlTemplate;
    private final int x;
    private final int y;
    private final int z;

    public TileKey(long j2, String urlTemplate, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(urlTemplate, "urlTemplate");
        this.id = j2;
        this.urlTemplate = urlTemplate;
        this.pixelRatio = i2;
        this.z = i3;
        this.x = i4;
        this.y = i5;
    }

    public static /* synthetic */ TileKey copy$default(TileKey tileKey, long j2, String str, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j2 = tileKey.id;
        }
        long j3 = j2;
        if ((i6 & 2) != 0) {
            str = tileKey.urlTemplate;
        }
        String str2 = str;
        if ((i6 & 4) != 0) {
            i2 = tileKey.pixelRatio;
        }
        int i7 = i2;
        if ((i6 & 8) != 0) {
            i3 = tileKey.z;
        }
        int i8 = i3;
        if ((i6 & 16) != 0) {
            i4 = tileKey.x;
        }
        int i9 = i4;
        if ((i6 & 32) != 0) {
            i5 = tileKey.y;
        }
        return tileKey.copy(j3, str2, i7, i8, i9, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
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

    public final TileKey copy(long id, String urlTemplate, int pixelRatio, int z2, int x2, int y2) {
        Intrinsics.checkNotNullParameter(urlTemplate, "urlTemplate");
        return new TileKey(id, urlTemplate, pixelRatio, z2, x2, y2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TileKey)) {
            return false;
        }
        TileKey tileKey = (TileKey) other;
        return this.id == tileKey.id && Intrinsics.areEqual(this.urlTemplate, tileKey.urlTemplate) && this.pixelRatio == tileKey.pixelRatio && this.z == tileKey.z && this.x == tileKey.x && this.y == tileKey.y;
    }

    public final long getId() {
        return this.id;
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
        return Integer.hashCode(this.y) + F$$ExternalSyntheticOutline0.m(this.x, F$$ExternalSyntheticOutline0.m(this.z, F$$ExternalSyntheticOutline0.m(this.pixelRatio, c$$ExternalSyntheticOutline0.m(Long.hashCode(this.id) * 31, 31, this.urlTemplate), 31), 31), 31);
    }

    public String toString() {
        long j2 = this.id;
        String str = this.urlTemplate;
        int i2 = this.pixelRatio;
        int i3 = this.z;
        int i4 = this.x;
        int i5 = this.y;
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "TileKey(id=", ", urlTemplate=", str);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i2, i3, ", pixelRatio=", ", z=", sbM);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i4, i5, ", x=", ", y=", sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
