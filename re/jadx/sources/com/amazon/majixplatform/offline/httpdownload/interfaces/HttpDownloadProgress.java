package com.amazon.majixplatform.offline.httpdownload.interfaces;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: HttpDownloadProgress.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/majixplatform/offline/httpdownload/interfaces/HttpDownloadProgress;", "", "bytesReceived", "", "totalBytes", "<init>", "(JJ)V", "getBytesReceived", "()J", "getTotalBytes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HttpDownloadProgress {
    private final long bytesReceived;
    private final long totalBytes;

    public HttpDownloadProgress(long j2, long j3) {
        this.bytesReceived = j2;
        this.totalBytes = j3;
    }

    public static /* synthetic */ HttpDownloadProgress copy$default(HttpDownloadProgress httpDownloadProgress, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = httpDownloadProgress.bytesReceived;
        }
        if ((i2 & 2) != 0) {
            j3 = httpDownloadProgress.totalBytes;
        }
        return httpDownloadProgress.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBytesReceived() {
        return this.bytesReceived;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final HttpDownloadProgress copy(long bytesReceived, long totalBytes) {
        return new HttpDownloadProgress(bytesReceived, totalBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpDownloadProgress)) {
            return false;
        }
        HttpDownloadProgress httpDownloadProgress = (HttpDownloadProgress) other;
        return this.bytesReceived == httpDownloadProgress.bytesReceived && this.totalBytes == httpDownloadProgress.totalBytes;
    }

    public final long getBytesReceived() {
        return this.bytesReceived;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public int hashCode() {
        return Long.hashCode(this.totalBytes) + (Long.hashCode(this.bytesReceived) * 31);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.totalBytes, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.bytesReceived, "HttpDownloadProgress(bytesReceived=", ", totalBytes="));
    }
}
