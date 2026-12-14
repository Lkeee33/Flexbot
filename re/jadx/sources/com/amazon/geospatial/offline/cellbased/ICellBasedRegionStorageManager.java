package com.amazon.geospatial.offline.cellbased;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ICellBasedRegionStorageManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/ICellBasedRegionStorageManager;", "", "hasRegion", "", "regionId", "", "getRegionData", "Lcom/amazon/geospatial/offline/cellbased/CellBasedMapMetadata;", "setRegionData", "", "metadata", "deleteRegionData", "getAllRegionData", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICellBasedRegionStorageManager {
    void deleteRegionData(String regionId);

    List<CellBasedMapMetadata> getAllRegionData();

    CellBasedMapMetadata getRegionData(String regionId);

    boolean hasRegion(String regionId);

    void setRegionData(String regionId, CellBasedMapMetadata metadata);
}
