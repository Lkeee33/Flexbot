package com.amazon.geospatial.offline.cellbased;

import com.amazon.geospatial.offline.shared.RegionDownloadErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ICellBasedRegionDownloadCallback.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J8\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/ICellBasedRegionDownloadCallback;", "", "onDownloadStarted", "", "regionId", "", "onDownloadProgress", "totalCells", "", "downloadedCells", "onDownloadPaused", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadCanceled", "onDownloadFailed", "message", "errorType", "Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;", "errorCode", "safeRecovery", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadComplete", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICellBasedRegionDownloadCallback {

    /* JADX INFO: compiled from: ICellBasedRegionDownloadCallback.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object onDownloadFailed$default(ICellBasedRegionDownloadCallback iCellBasedRegionDownloadCallback, String str, String str2, RegionDownloadErrorType regionDownloadErrorType, int i2, boolean z2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDownloadFailed");
        }
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return iCellBasedRegionDownloadCallback.onDownloadFailed(str, str2, regionDownloadErrorType, i2, z2, continuation);
    }

    void onDownloadCanceled(String regionId);

    void onDownloadComplete(String regionId);

    Object onDownloadFailed(String str, String str2, RegionDownloadErrorType regionDownloadErrorType, int i2, boolean z2, Continuation<? super Unit> continuation);

    Object onDownloadPaused(String str, Continuation<? super Unit> continuation);

    void onDownloadProgress(String regionId, int totalCells, int downloadedCells);

    void onDownloadStarted(String regionId);
}
