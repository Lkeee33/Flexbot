package com.amazon.geospatial.offline.cellbased.cellmanager;

import com.amazon.geospatial.offline.shared.RegionDownloadErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ICellManagerCallback.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmanager/ICellManagerCallback;", "", "onDownloadStarted", "", "total", "", "onDownloadComplete", "onDownloadProgress", "totalCells", "downloadedCells", "failedCells", "onDownloadFailed", "message", "", "errorType", "Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;", "safeRecovery", "", "(Ljava/lang/String;Lcom/amazon/geospatial/offline/shared/RegionDownloadErrorType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadCanceled", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICellManagerCallback {

    /* JADX INFO: compiled from: ICellManagerCallback.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object onDownloadFailed$default(ICellManagerCallback iCellManagerCallback, String str, RegionDownloadErrorType regionDownloadErrorType, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDownloadFailed");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return iCellManagerCallback.onDownloadFailed(str, regionDownloadErrorType, z2, continuation);
    }

    void onDownloadCanceled();

    void onDownloadComplete();

    Object onDownloadFailed(String str, RegionDownloadErrorType regionDownloadErrorType, boolean z2, Continuation<? super Unit> continuation);

    void onDownloadProgress(int totalCells, int downloadedCells, int failedCells);

    void onDownloadStarted(int total);
}
