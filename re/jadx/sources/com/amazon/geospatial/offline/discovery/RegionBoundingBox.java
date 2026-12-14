package com.amazon.geospatial.offline.discovery;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/RegionBoundingBox;", "", "minLat", "", "minLong", "maxLat", "maxLong", "<init>", "(DDDD)V", "getMinLat", "()D", "getMinLong", "getMaxLat", "getMaxLong", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RegionBoundingBox {
    private final double maxLat;
    private final double maxLong;
    private final double minLat;
    private final double minLong;

    public RegionBoundingBox(double d2, double d3, double d4, double d5) {
        this.minLat = d2;
        this.minLong = d3;
        this.maxLat = d4;
        this.maxLong = d5;
    }

    public static /* synthetic */ RegionBoundingBox copy$default(RegionBoundingBox regionBoundingBox, double d2, double d3, double d4, double d5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = regionBoundingBox.minLat;
        }
        double d6 = d2;
        if ((i2 & 2) != 0) {
            d3 = regionBoundingBox.minLong;
        }
        double d7 = d3;
        if ((i2 & 4) != 0) {
            d4 = regionBoundingBox.maxLat;
        }
        return regionBoundingBox.copy(d6, d7, d4, (i2 & 8) != 0 ? regionBoundingBox.maxLong : d5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getMinLat() {
        return this.minLat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getMinLong() {
        return this.minLong;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getMaxLat() {
        return this.maxLat;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getMaxLong() {
        return this.maxLong;
    }

    public final RegionBoundingBox copy(double minLat, double minLong, double maxLat, double maxLong) {
        return new RegionBoundingBox(minLat, minLong, maxLat, maxLong);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionBoundingBox)) {
            return false;
        }
        RegionBoundingBox regionBoundingBox = (RegionBoundingBox) other;
        return Double.compare(this.minLat, regionBoundingBox.minLat) == 0 && Double.compare(this.minLong, regionBoundingBox.minLong) == 0 && Double.compare(this.maxLat, regionBoundingBox.maxLat) == 0 && Double.compare(this.maxLong, regionBoundingBox.maxLong) == 0;
    }

    public final double getMaxLat() {
        return this.maxLat;
    }

    public final double getMaxLong() {
        return this.maxLong;
    }

    public final double getMinLat() {
        return this.minLat;
    }

    public final double getMinLong() {
        return this.minLong;
    }

    public int hashCode() {
        return Double.hashCode(this.maxLong) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.maxLat, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.minLong, Double.hashCode(this.minLat) * 31, 31), 31);
    }

    public String toString() {
        double d2 = this.minLat;
        double d3 = this.minLong;
        double d4 = this.maxLat;
        double d5 = this.maxLong;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "RegionBoundingBox(minLat=", ", minLong=");
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", maxLat=", ", maxLong=", sbM);
        return zzbe$$ExternalSyntheticOutline0.m(sbM, d5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
