package com.amazon.geospatial.offline.visualtile.download;

import java.io.File;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IVisualTileDownloader.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0017\u001a\u00020\u0018H&J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/download/IVisualTileDownloader;", "", "download", "", "cellBasedRegionId", "", "requestDataList", "", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestData;", "requestType", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", "downloadCompleteCallback", "Lcom/amazon/geospatial/offline/visualtile/download/IDownloadCompleteCallback;", "(Ljava/lang/String;Ljava/util/Set;Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;Lcom/amazon/geospatial/offline/visualtile/download/IDownloadCompleteCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initCancellation", "regionId", "initPause", "initResume", "flushStagingDirectories", "flushAllStagingDirectories", "stagingDirectorySize", "", "regionStagingDirectorySize", "getTopLevelStagingDirectory", "Ljava/io/File;", "getStagingDirectory", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVisualTileDownloader {
    Object download(String str, Set<DownloadRequestData> set, DownloadRequestType downloadRequestType, IDownloadCompleteCallback iDownloadCompleteCallback, Continuation<? super Unit> continuation);

    void flushAllStagingDirectories();

    void flushAllStagingDirectories(String cellBasedRegionId);

    void flushStagingDirectories(String cellBasedRegionId, DownloadRequestType requestType);

    File getStagingDirectory(String cellBasedRegionId, DownloadRequestType requestType);

    File getTopLevelStagingDirectory();

    void initCancellation(String regionId);

    void initPause(String regionId);

    void initResume(String regionId);

    long regionStagingDirectorySize(String cellBasedRegionId);

    long stagingDirectorySize(String cellBasedRegionId, DownloadRequestType requestType);
}
