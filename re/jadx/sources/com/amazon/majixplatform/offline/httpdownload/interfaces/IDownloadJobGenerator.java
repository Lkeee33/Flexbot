package com.amazon.majixplatform.offline.httpdownload.interfaces;

import com.amazon.majixplatform.util.DownloadNetworkService;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazonaws.services.s3.internal.Constants;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IDownloadJobGenerator.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/offline/httpdownload/interfaces/IDownloadJobGenerator;", "", "createHttpDownloadJob", "Lcom/amazon/majixplatform/offline/httpdownload/interfaces/IHttpDownloadJob;", Constants.URL_ENCODING, "", "destination", "Ljava/io/File;", "networkService", "Lcom/amazon/majixplatform/util/DownloadNetworkService;", "customHeaders", "", DeeplinkManagerKt.VALID_HOST, "Lcom/amazon/majixplatform/offline/httpdownload/interfaces/HttpDownloadCallbacks;", "shouldOverrideOnDownload", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDownloadJobGenerator {

    /* JADX INFO: compiled from: IDownloadJobGenerator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ IHttpDownloadJob createHttpDownloadJob$default(IDownloadJobGenerator iDownloadJobGenerator, String str, File file, DownloadNetworkService downloadNetworkService, Map map, HttpDownloadCallbacks httpDownloadCallbacks, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createHttpDownloadJob");
        }
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        return iDownloadJobGenerator.createHttpDownloadJob(str, file, downloadNetworkService, map, httpDownloadCallbacks, z2);
    }

    IHttpDownloadJob createHttpDownloadJob(String url, File destination, DownloadNetworkService networkService, Map<String, String> customHeaders, HttpDownloadCallbacks callbacks, boolean shouldOverrideOnDownload);
}
