package com.amazon.geospatial.offline.visualtile.download;

import com.amazon.geospatial.offline.visualtile.Source;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IDownloadCompleteCallback.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J6\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H&J \u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/download/IDownloadCompleteCallback;", "", "onDownloadComplete", "", "cellBasedRegionId", "", "regionIds", "", "", "downloadRequestType", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", "downloadResponseData", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadResponseData;", "allDownloadsComplete", "source", "Lcom/amazon/geospatial/offline/visualtile/Source;", "count", "", "downloadProgress", "downloadedTiles", "totalTiles", "downloadFailed", "message", "downloadCanceled", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDownloadCompleteCallback {
    void allDownloadsComplete(String cellBasedRegionId, Source source, List<Long> regionIds, DownloadRequestType downloadRequestType, int count);

    void downloadCanceled(String cellBasedRegionId);

    void downloadFailed(String cellBasedRegionId, String message);

    void downloadProgress(String cellBasedRegionId, int downloadedTiles, int totalTiles);

    void onDownloadComplete(String cellBasedRegionId, List<Long> regionIds, DownloadRequestType downloadRequestType, DownloadResponseData downloadResponseData);
}
