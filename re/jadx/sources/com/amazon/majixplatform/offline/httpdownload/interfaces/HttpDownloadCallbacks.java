package com.amazon.majixplatform.offline.httpdownload.interfaces;

import com.amazon.majixplatform.util.MajixHttpDownloadErrorType;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: HttpDownloadCallbacks.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ8\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H&J<\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00180\u00172\u0006\u0010\u0014\u001a\u00020\u0013H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/offline/httpdownload/interfaces/HttpDownloadCallbacks;", "", "onDownloadStarted", "", "id", "", "onDownloadProgress", "response", "Lcom/amazon/majixplatform/offline/httpdownload/interfaces/HttpDownloadProgress;", "onDownloadPaused", EnrichmentsDaoConstants.COL_PHOTOATTRIBUTEFILEPATH, "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadCanceled", "onDownloadFailed", "message", "errorType", "Lcom/amazon/majixplatform/util/MajixHttpDownloadErrorType;", "errorCode", "", "retries", "onDownloadComplete", "responseHeaders", "", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HttpDownloadCallbacks {
    Object onDownloadCanceled(long j2, String str, Continuation<? super Unit> continuation);

    void onDownloadComplete(long id, String filepath, Map<String, ? extends List<String>> responseHeaders, int retries);

    void onDownloadFailed(long id, String message, MajixHttpDownloadErrorType errorType, int errorCode, String filepath, int retries);

    Object onDownloadPaused(long j2, String str, Continuation<? super Unit> continuation);

    void onDownloadProgress(long id, HttpDownloadProgress response);

    void onDownloadStarted(long id);
}
