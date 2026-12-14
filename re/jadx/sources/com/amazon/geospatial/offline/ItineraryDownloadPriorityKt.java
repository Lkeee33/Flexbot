package com.amazon.geospatial.offline;

import com.amazon.geospatial.offline.cellbased.CellBasedMapMetadata;
import com.amazon.geospatial.offline.cellbased.ICellBasedRegionStorageManager;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryDownloadPriority.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\u001a\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DSP_TRANSPORTER_TYPE", "", "hasDownloadedRecommendedStation", "", "cellRegionStorageManager", "Lcom/amazon/geospatial/offline/cellbased/ICellBasedRegionStorageManager;", "recommendedRegionIds", "", "GeospatialAndroidSDK_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ItineraryDownloadPriorityKt {
    public static final String DSP_TRANSPORTER_TYPE = "DSP";

    public static final boolean hasDownloadedRecommendedStation(ICellBasedRegionStorageManager cellRegionStorageManager, Set<String> recommendedRegionIds) {
        Intrinsics.checkNotNullParameter(cellRegionStorageManager, "cellRegionStorageManager");
        Intrinsics.checkNotNullParameter(recommendedRegionIds, "recommendedRegionIds");
        if (recommendedRegionIds.isEmpty()) {
            return false;
        }
        List<CellBasedMapMetadata> allRegionData = cellRegionStorageManager.getAllRegionData();
        if ((allRegionData instanceof Collection) && allRegionData.isEmpty()) {
            return false;
        }
        for (CellBasedMapMetadata cellBasedMapMetadata : allRegionData) {
            if (!Intrinsics.areEqual(cellBasedMapMetadata.getRegionId(), OfflineRegionExtentionsKt.ITINERARY_REGION_ID) && cellBasedMapMetadata.getState() == OfflineRegionState.DOWNLOADED && recommendedRegionIds.contains(cellBasedMapMetadata.getRegionId())) {
                return true;
            }
        }
        return false;
    }
}
