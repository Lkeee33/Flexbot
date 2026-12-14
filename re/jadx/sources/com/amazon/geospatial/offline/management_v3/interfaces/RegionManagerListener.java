package com.amazon.geospatial.offline.management_v3.interfaces;

import com.amazon.geospatial.offline.OfflineRegion;
import com.amazon.geospatial.offline.shared.RegionDownloadErrorType;
import com.amazon.geospatial.offline.shared.cellbased.RegionDownloadType;
import kotlin.Metadata;

/* JADX INFO: compiled from: RegionManagerListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J7\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&¢\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/interfaces/RegionManagerListener;", "", "onRegionDownloadProgress", "", "region", "Lcom/amazon/geospatial/offline/OfflineRegion;", "completedBytes", "", "totalBytes", "onCellRegionDownloadProgress", "totalCells", "downloadedCells", "onRegionDownloadComplete", "regionDownloadType", "Lcom/amazon/geospatial/offline/shared/cellbased/RegionDownloadType;", "onRegionStateUpdated", "onRegionDownloadCanceled", "onRegionDownloadFailed", "errorType", "Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;", "errorCode", "", "reason", "", "(Lcom/amazon/geospatial/offline/OfflineRegion;Lcom/amazon/geospatial/offline/shared/cellbased/RegionDownloadType;Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;Ljava/lang/Integer;Ljava/lang/String;)V", "onRegionDownloadSuspended", "onRegionDownloadResume", "onRegionDeleteSuccessful", "onRegionDeleteFailed", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RegionManagerListener {
    void onCellRegionDownloadProgress(OfflineRegion region, long totalCells, long downloadedCells);

    void onRegionDeleteFailed(OfflineRegion region, String reason);

    void onRegionDeleteSuccessful(OfflineRegion region);

    void onRegionDownloadCanceled(OfflineRegion region, RegionDownloadType regionDownloadType);

    void onRegionDownloadComplete(OfflineRegion region, RegionDownloadType regionDownloadType);

    void onRegionDownloadFailed(OfflineRegion region, RegionDownloadType regionDownloadType, RegionDownloadErrorType errorType, Integer errorCode, String reason);

    void onRegionDownloadProgress(OfflineRegion region, long completedBytes, long totalBytes);

    void onRegionDownloadResume(OfflineRegion region, RegionDownloadType regionDownloadType);

    void onRegionDownloadSuspended(OfflineRegion region, RegionDownloadType regionDownloadType, RegionDownloadErrorType errorType);

    void onRegionStateUpdated(OfflineRegion region, RegionDownloadType regionDownloadType);
}
