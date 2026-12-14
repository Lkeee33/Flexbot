package com.amazon.geospatial.offline.medas;

import androidx.annotation.Keep;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: MedasRegionSize.kt */
/* JADX INFO: loaded from: classes24.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/geospatial/offline/medas/MedasRegionSize;", "", "totalPackSize", "", "mapPackSize", "navPackSize", "tilesPackSize", "<init>", "(DDDD)V", "getTotalPackSize", "()D", "getMapPackSize", "getNavPackSize", "getTilesPackSize", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MedasRegionSize {
    private final double mapPackSize;
    private final double navPackSize;
    private final double tilesPackSize;
    private final double totalPackSize;

    public MedasRegionSize(double d2, double d3, double d4, double d5) {
        this.totalPackSize = d2;
        this.mapPackSize = d3;
        this.navPackSize = d4;
        this.tilesPackSize = d5;
    }

    public static /* synthetic */ MedasRegionSize copy$default(MedasRegionSize medasRegionSize, double d2, double d3, double d4, double d5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = medasRegionSize.totalPackSize;
        }
        double d6 = d2;
        if ((i2 & 2) != 0) {
            d3 = medasRegionSize.mapPackSize;
        }
        double d7 = d3;
        if ((i2 & 4) != 0) {
            d4 = medasRegionSize.navPackSize;
        }
        return medasRegionSize.copy(d6, d7, d4, (i2 & 8) != 0 ? medasRegionSize.tilesPackSize : d5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getTotalPackSize() {
        return this.totalPackSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getMapPackSize() {
        return this.mapPackSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getNavPackSize() {
        return this.navPackSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTilesPackSize() {
        return this.tilesPackSize;
    }

    public final MedasRegionSize copy(double totalPackSize, double mapPackSize, double navPackSize, double tilesPackSize) {
        return new MedasRegionSize(totalPackSize, mapPackSize, navPackSize, tilesPackSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedasRegionSize)) {
            return false;
        }
        MedasRegionSize medasRegionSize = (MedasRegionSize) other;
        return Double.compare(this.totalPackSize, medasRegionSize.totalPackSize) == 0 && Double.compare(this.mapPackSize, medasRegionSize.mapPackSize) == 0 && Double.compare(this.navPackSize, medasRegionSize.navPackSize) == 0 && Double.compare(this.tilesPackSize, medasRegionSize.tilesPackSize) == 0;
    }

    public final double getMapPackSize() {
        return this.mapPackSize;
    }

    public final double getNavPackSize() {
        return this.navPackSize;
    }

    public final double getTilesPackSize() {
        return this.tilesPackSize;
    }

    public final double getTotalPackSize() {
        return this.totalPackSize;
    }

    public int hashCode() {
        return Double.hashCode(this.tilesPackSize) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.navPackSize, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.mapPackSize, Double.hashCode(this.totalPackSize) * 31, 31), 31);
    }

    public String toString() {
        double d2 = this.totalPackSize;
        double d3 = this.mapPackSize;
        double d4 = this.navPackSize;
        double d5 = this.tilesPackSize;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "MedasRegionSize(totalPackSize=", ", mapPackSize=");
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", navPackSize=", ", tilesPackSize=", sbM);
        return zzbe$$ExternalSyntheticOutline0.m(sbM, d5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
