package com.amazon.majixplatform.offline.httpdownload.interfaces;

import com.amazon.majixplatform.util.DownloadNetworkService;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazonaws.services.s3.internal.Constants;
import java.io.File;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: IHttpDownloadManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H&J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H&J\u0016\u0010\u0015\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H&J\b\u0010\u0016\u001a\u00020\u0013H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/offline/httpdownload/interfaces/IHttpDownloadManager;", "", "downloadUrl", "", Constants.URL_ENCODING, "", "destination", "Ljava/io/File;", "networkService", "Lcom/amazon/majixplatform/util/DownloadNetworkService;", DeeplinkManagerKt.VALID_HOST, "Lcom/amazon/majixplatform/offline/httpdownload/interfaces/HttpDownloadCallbacks;", "customHeaders", "", "shouldOverrideOnDownload", "", "getOngoingDownloads", "", "pauseOngoingDownloads", "", "ids", "cancelOngoingDownloads", "onDestroy", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IHttpDownloadManager {

    /* JADX INFO: compiled from: IHttpDownloadManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ long downloadUrl$default(IHttpDownloadManager iHttpDownloadManager, String str, File file, DownloadNetworkService downloadNetworkService, HttpDownloadCallbacks httpDownloadCallbacks, Map map, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadUrl");
        }
        if ((i2 & 16) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        Map map2 = map;
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        return iHttpDownloadManager.downloadUrl(str, file, downloadNetworkService, httpDownloadCallbacks, map2, z2);
    }

    void cancelOngoingDownloads(Set<Long> ids);

    long downloadUrl(String url, File destination, DownloadNetworkService networkService, HttpDownloadCallbacks callbacks, Map<String, String> customHeaders, boolean shouldOverrideOnDownload);

    Set<Long> getOngoingDownloads();

    void onDestroy();

    void pauseOngoingDownloads(Set<Long> ids);
}
