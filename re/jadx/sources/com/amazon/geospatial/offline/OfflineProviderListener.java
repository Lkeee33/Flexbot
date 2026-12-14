package com.amazon.geospatial.offline;

import com.amazon.geospatial.offline.shared.GuidanceTasks;
import com.amazon.geospatial.offline.shared.RegionDownloadErrorType;
import com.amazon.geospatial.offline.shared.RegionListType;
import com.amazon.geospatial.offline.shared.cellbased.RegionDownloadType;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: OfflineProviderListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H&J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H&J \u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0019H&J\u0018\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH&J7\u0010 \u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\t\u001a\u00020\u0003H&¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000eH&J\u0018\u0010'\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0003H&J\u0018\u0010(\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0018\u0010)\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/OfflineProviderListener;", "", "typeName", "", "getTypeName", "()Ljava/lang/String;", "onInitializationCompleted", "", "onRegionsListFailed", "reason", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRegionsListSuccess", "offlineRegions", "", "Lcom/amazon/geospatial/offline/OfflineRegion;", "regionListType", "Lcom/amazon/geospatial/offline/shared/RegionListType;", "onRegionGuidanceFailed", "onRegionGuidanceSuccess", "guidanceTasks", "Lcom/amazon/geospatial/offline/shared/GuidanceTasks;", "(Lcom/amazon/geospatial/offline/shared/GuidanceTasks;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRegionDownloadProgress", "region", "percentageComplete", "", "onCellBasedRegionDownloadProgress", "totalNumberOfCells", "numberOfCellsDownloaded", "onRegionDownloadComplete", MadsConstants.DOWNLOAD_TYPE, "Lcom/amazon/geospatial/offline/shared/cellbased/RegionDownloadType;", "onRegionDownloadFailed", "errorType", "Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;", "errorCode", "", "(Lcom/amazon/geospatial/offline/OfflineRegion;Lcom/amazon/geospatial/offline/shared/cellbased/RegionDownloadType;Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;Ljava/lang/Integer;Ljava/lang/String;)V", "onDeleteRegionSuccess", "onDeleteRegionFailed", "onCancelRegionDownload", "onRegionUpdated", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OfflineProviderListener {
    String getTypeName();

    void onCancelRegionDownload(OfflineRegion region, RegionDownloadType downloadType);

    void onCellBasedRegionDownloadProgress(OfflineRegion region, long totalNumberOfCells, long numberOfCellsDownloaded);

    void onDeleteRegionFailed(OfflineRegion region, String reason);

    void onDeleteRegionSuccess(OfflineRegion region);

    void onInitializationCompleted();

    void onRegionDownloadComplete(OfflineRegion region, RegionDownloadType downloadType);

    void onRegionDownloadFailed(OfflineRegion region, RegionDownloadType downloadType, RegionDownloadErrorType errorType, Integer errorCode, String reason);

    void onRegionDownloadProgress(OfflineRegion region, long percentageComplete);

    void onRegionGuidanceFailed(String reason);

    Object onRegionGuidanceSuccess(GuidanceTasks guidanceTasks, Continuation<? super Unit> continuation);

    void onRegionUpdated(OfflineRegion region, RegionDownloadType downloadType);

    Object onRegionsListFailed(String str, Continuation<? super Unit> continuation);

    void onRegionsListSuccess(List<OfflineRegion> offlineRegions, RegionListType regionListType);
}
