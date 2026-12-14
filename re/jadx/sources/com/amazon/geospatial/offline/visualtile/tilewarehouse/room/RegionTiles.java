package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RegionTiles.kt */
/* JADX INFO: loaded from: classes24.dex */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"region_id"}, entity = Region.class, onDelete = 5, parentColumns = {"id"}), @ForeignKey(childColumns = {"tile_id"}, entity = Tiles.class, parentColumns = {"id"})}, indices = {@Index(unique = true, value = {"region_id", "tile_id"}), @Index(name = "region_tiles_tile_id", value = {"tile_id"})}, primaryKeys = {"region_id", "tile_id"}, tableName = "region_tiles")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/RegionTiles;", "", "regionId", "", "tileId", "<init>", "(JJ)V", "getRegionId", "()J", "getTileId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RegionTiles {

    @ColumnInfo(name = "region_id")
    private final long regionId;

    @ColumnInfo(name = "tile_id")
    private final long tileId;

    public RegionTiles(long j2, long j3) {
        this.regionId = j2;
        this.tileId = j3;
    }

    public static /* synthetic */ RegionTiles copy$default(RegionTiles regionTiles, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = regionTiles.regionId;
        }
        if ((i2 & 2) != 0) {
            j3 = regionTiles.tileId;
        }
        return regionTiles.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTileId() {
        return this.tileId;
    }

    public final RegionTiles copy(long regionId, long tileId) {
        return new RegionTiles(regionId, tileId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionTiles)) {
            return false;
        }
        RegionTiles regionTiles = (RegionTiles) other;
        return this.regionId == regionTiles.regionId && this.tileId == regionTiles.tileId;
    }

    public final long getRegionId() {
        return this.regionId;
    }

    public final long getTileId() {
        return this.tileId;
    }

    public int hashCode() {
        return Long.hashCode(this.tileId) + (Long.hashCode(this.regionId) * 31);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.tileId, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.regionId, "RegionTiles(regionId=", ", tileId="));
    }
}
