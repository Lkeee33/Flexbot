package com.amazon.geospatial.offline.visualtile.download;

import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/download/DownloadResponseData;", "", "requestData", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestData;", "tempFilePath", "", "responseHeaders", "", "", "downloadStatus", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadStatus;", "<init>", "(Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestData;Ljava/lang/String;Ljava/util/Map;Lcom/amazon/geospatial/offline/visualtile/download/DownloadStatus;)V", "getRequestData", "()Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestData;", "getTempFilePath", "()Ljava/lang/String;", "getResponseHeaders", "()Ljava/util/Map;", "getDownloadStatus", "()Lcom/amazon/geospatial/offline/visualtile/download/DownloadStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DownloadResponseData {
    private final DownloadStatus downloadStatus;
    private final DownloadRequestData requestData;
    private final Map<String, List<String>> responseHeaders;
    private final String tempFilePath;

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadResponseData(DownloadRequestData requestData, String tempFilePath, Map<String, ? extends List<String>> responseHeaders, DownloadStatus downloadStatus) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(tempFilePath, "tempFilePath");
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        this.requestData = requestData;
        this.tempFilePath = tempFilePath;
        this.responseHeaders = responseHeaders;
        this.downloadStatus = downloadStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DownloadResponseData copy$default(DownloadResponseData downloadResponseData, DownloadRequestData downloadRequestData, String str, Map map, DownloadStatus downloadStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            downloadRequestData = downloadResponseData.requestData;
        }
        if ((i2 & 2) != 0) {
            str = downloadResponseData.tempFilePath;
        }
        if ((i2 & 4) != 0) {
            map = downloadResponseData.responseHeaders;
        }
        if ((i2 & 8) != 0) {
            downloadStatus = downloadResponseData.downloadStatus;
        }
        return downloadResponseData.copy(downloadRequestData, str, map, downloadStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DownloadRequestData getRequestData() {
        return this.requestData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTempFilePath() {
        return this.tempFilePath;
    }

    public final Map<String, List<String>> component3() {
        return this.responseHeaders;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DownloadStatus getDownloadStatus() {
        return this.downloadStatus;
    }

    public final DownloadResponseData copy(DownloadRequestData requestData, String tempFilePath, Map<String, ? extends List<String>> responseHeaders, DownloadStatus downloadStatus) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(tempFilePath, "tempFilePath");
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        return new DownloadResponseData(requestData, tempFilePath, responseHeaders, downloadStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadResponseData)) {
            return false;
        }
        DownloadResponseData downloadResponseData = (DownloadResponseData) other;
        return Intrinsics.areEqual(this.requestData, downloadResponseData.requestData) && Intrinsics.areEqual(this.tempFilePath, downloadResponseData.tempFilePath) && Intrinsics.areEqual(this.responseHeaders, downloadResponseData.responseHeaders) && this.downloadStatus == downloadResponseData.downloadStatus;
    }

    public final DownloadStatus getDownloadStatus() {
        return this.downloadStatus;
    }

    public final DownloadRequestData getRequestData() {
        return this.requestData;
    }

    public final Map<String, List<String>> getResponseHeaders() {
        return this.responseHeaders;
    }

    public final String getTempFilePath() {
        return this.tempFilePath;
    }

    public int hashCode() {
        return this.downloadStatus.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.responseHeaders, c$$ExternalSyntheticOutline0.m(this.requestData.hashCode() * 31, 31, this.tempFilePath), 31);
    }

    public String toString() {
        return "DownloadResponseData(requestData=" + this.requestData + ", tempFilePath=" + this.tempFilePath + ", responseHeaders=" + this.responseHeaders + ", downloadStatus=" + this.downloadStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
