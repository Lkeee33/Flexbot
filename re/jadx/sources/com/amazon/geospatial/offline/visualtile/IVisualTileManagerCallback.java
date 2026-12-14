package com.amazon.geospatial.offline.visualtile;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IVisualTileManagerCallback.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&J\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0003H&J\u000e\u0010\u000f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/IVisualTileManagerCallback;", "", "onDownloadStarted", "", "total", "", "onDownloadComplete", "onDownloadProgress", "totalTiles", "downloadedTiles", "onDownloadFailed", "message", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadCanceled", "onDownloadPaused", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadResumed", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVisualTileManagerCallback {
    void onDownloadCanceled();

    void onDownloadComplete();

    Object onDownloadFailed(String str, Continuation<? super Unit> continuation);

    Object onDownloadPaused(Continuation<? super Unit> continuation);

    void onDownloadProgress(int totalTiles, int downloadedTiles);

    void onDownloadResumed();

    void onDownloadStarted(int total);
}
