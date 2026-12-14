package com.amazon.geospatial.offline.cellbased.celldownloader;

import com.amazon.geospatial.offline.cellbased.cellmodels.CellDownloadRequestData;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ICellDownloader.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH&J\u000e\u0010\f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\r¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/celldownloader/ICellDownloader;", "", "downloadCells", "", "cellRequestDataList", "", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDownloadRequestData;", "cellDownloadCompleteCallback", "Lcom/amazon/geospatial/offline/cellbased/celldownloader/ICellDownloadCompleteCallback;", "(Ljava/util/List;Lcom/amazon/geospatial/offline/cellbased/celldownloader/ICellDownloadCompleteCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStagingDirectory", "Ljava/io/File;", "cancelDownload", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseOngoingDownloads", "resumeOngoingDownloads", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICellDownloader {
    Object cancelDownload(Continuation<? super Unit> continuation);

    Object downloadCells(List<CellDownloadRequestData> list, ICellDownloadCompleteCallback iCellDownloadCompleteCallback, Continuation<? super Unit> continuation);

    File getStagingDirectory();

    Object pauseOngoingDownloads(Continuation<? super Unit> continuation);

    Object resumeOngoingDownloads(Continuation<? super Unit> continuation);
}
