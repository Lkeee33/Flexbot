package com.amazon.geospatial.offline.visualtile;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualTilesRegionStorageManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/RegionIds;", "", "cellBasedIds", "", "", "mapLibreIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getCellBasedIds", "()Ljava/util/List;", "getMapLibreIds", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RegionIds {
    private final List<Long> cellBasedIds;
    private final List<Long> mapLibreIds;

    public RegionIds(List<Long> cellBasedIds, List<Long> mapLibreIds) {
        Intrinsics.checkNotNullParameter(cellBasedIds, "cellBasedIds");
        Intrinsics.checkNotNullParameter(mapLibreIds, "mapLibreIds");
        this.cellBasedIds = cellBasedIds;
        this.mapLibreIds = mapLibreIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegionIds copy$default(RegionIds regionIds, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = regionIds.cellBasedIds;
        }
        if ((i2 & 2) != 0) {
            list2 = regionIds.mapLibreIds;
        }
        return regionIds.copy(list, list2);
    }

    public final List<Long> component1() {
        return this.cellBasedIds;
    }

    public final List<Long> component2() {
        return this.mapLibreIds;
    }

    public final RegionIds copy(List<Long> cellBasedIds, List<Long> mapLibreIds) {
        Intrinsics.checkNotNullParameter(cellBasedIds, "cellBasedIds");
        Intrinsics.checkNotNullParameter(mapLibreIds, "mapLibreIds");
        return new RegionIds(cellBasedIds, mapLibreIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionIds)) {
            return false;
        }
        RegionIds regionIds = (RegionIds) other;
        return Intrinsics.areEqual(this.cellBasedIds, regionIds.cellBasedIds) && Intrinsics.areEqual(this.mapLibreIds, regionIds.mapLibreIds);
    }

    public final List<Long> getCellBasedIds() {
        return this.cellBasedIds;
    }

    public final List<Long> getMapLibreIds() {
        return this.mapLibreIds;
    }

    public int hashCode() {
        return this.mapLibreIds.hashCode() + (this.cellBasedIds.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("RegionIds(cellBasedIds=", ", mapLibreIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.cellBasedIds, this.mapLibreIds);
    }
}
