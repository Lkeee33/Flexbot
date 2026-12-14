package com.amazon.geospatial.offline.visualtile;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IVisualTilesRegionStorageManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u001e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u0003\u0018\u00010\u0015H&J\u0010\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&J\b\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0018H&J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/IVisualTilesRegionStorageManager;", "", "hasRegion", "", "regionId", "", "hasMapLibreRegionData", "hasCellBasedData", "getMapLibreRegionData", "", "", "getCellBasedRegionData", "setMapLibreRegionData", "", "ids", "setCellBasedRegionData", "cellBasedIds", "deleteRegionData", "deleteCellBasedRegionData", "deleteMapLibreRegionData", "getAllRegionData", "", "getAllCellBasedIds", "getMapLibreIdCount", "", "getCellBasedIdCount", "getAllMapLibreIds", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVisualTilesRegionStorageManager {
    void deleteCellBasedRegionData(String regionId);

    void deleteMapLibreRegionData(String regionId);

    void deleteRegionData(String regionId);

    List<Long> getAllCellBasedIds();

    List<Long> getAllMapLibreIds();

    Map<String, ?> getAllRegionData();

    int getCellBasedIdCount();

    List<Long> getCellBasedRegionData(String regionId);

    int getMapLibreIdCount();

    List<Long> getMapLibreRegionData(String regionId);

    boolean hasCellBasedData(String regionId);

    boolean hasMapLibreRegionData(String regionId);

    boolean hasRegion(String regionId);

    void setCellBasedRegionData(String regionId, List<Long> cellBasedIds);

    void setMapLibreRegionData(String regionId, List<Long> ids);
}
