package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RegionResources.kt */
/* JADX INFO: loaded from: classes24.dex */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"region_id"}, entity = Region.class, onDelete = 5, parentColumns = {"id"}), @ForeignKey(childColumns = {"resource_id"}, entity = Resources.class, parentColumns = {"id"})}, indices = {@Index(unique = true, value = {"region_id", "resource_id"}), @Index(name = "region_resources_resource_id", value = {"resource_id"})}, primaryKeys = {"region_id", "resource_id"}, tableName = "region_resources")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/RegionResources;", "", "regionId", "", "resourceId", "<init>", "(JJ)V", "getRegionId", "()J", "getResourceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RegionResources {

    @ColumnInfo(name = "region_id")
    private final long regionId;

    @ColumnInfo(name = "resource_id")
    private final long resourceId;

    public RegionResources(long j2, long j3) {
        this.regionId = j2;
        this.resourceId = j3;
    }

    public static /* synthetic */ RegionResources copy$default(RegionResources regionResources, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = regionResources.regionId;
        }
        if ((i2 & 2) != 0) {
            j3 = regionResources.resourceId;
        }
        return regionResources.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getResourceId() {
        return this.resourceId;
    }

    public final RegionResources copy(long regionId, long resourceId) {
        return new RegionResources(regionId, resourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionResources)) {
            return false;
        }
        RegionResources regionResources = (RegionResources) other;
        return this.regionId == regionResources.regionId && this.resourceId == regionResources.resourceId;
    }

    public final long getRegionId() {
        return this.regionId;
    }

    public final long getResourceId() {
        return this.resourceId;
    }

    public int hashCode() {
        return Long.hashCode(this.resourceId) + (Long.hashCode(this.regionId) * 31);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.resourceId, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.regionId, "RegionResources(regionId=", ", resourceId="));
    }
}
