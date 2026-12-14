package com.amazon.rabbit.android.compliance.uploadimage;

import a.c$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadImageTaskHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/compliance/uploadimage/UploadImageRequest;", "", Constants.URL_ENCODING, "", "base64EncodedJpeg", "timeoutMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getUrl", "()Ljava/lang/String;", "getBase64EncodedJpeg", "getTimeoutMs", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadImageRequest {
    private final String base64EncodedJpeg;
    private final int timeoutMs;
    private final String url;

    public UploadImageRequest() {
        this(null, null, 0, 7, null);
    }

    public UploadImageRequest(String url, String base64EncodedJpeg, int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(base64EncodedJpeg, "base64EncodedJpeg");
        this.url = url;
        this.base64EncodedJpeg = base64EncodedJpeg;
        this.timeoutMs = i2;
    }

    public /* synthetic */ UploadImageRequest(String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 20000 : i2);
    }

    public static /* synthetic */ UploadImageRequest copy$default(UploadImageRequest uploadImageRequest, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = uploadImageRequest.url;
        }
        if ((i3 & 2) != 0) {
            str2 = uploadImageRequest.base64EncodedJpeg;
        }
        if ((i3 & 4) != 0) {
            i2 = uploadImageRequest.timeoutMs;
        }
        return uploadImageRequest.copy(str, str2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBase64EncodedJpeg() {
        return this.base64EncodedJpeg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTimeoutMs() {
        return this.timeoutMs;
    }

    public final UploadImageRequest copy(String url, String base64EncodedJpeg, int timeoutMs) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(base64EncodedJpeg, "base64EncodedJpeg");
        return new UploadImageRequest(url, base64EncodedJpeg, timeoutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadImageRequest)) {
            return false;
        }
        UploadImageRequest uploadImageRequest = (UploadImageRequest) other;
        return Intrinsics.areEqual(this.url, uploadImageRequest.url) && Intrinsics.areEqual(this.base64EncodedJpeg, uploadImageRequest.base64EncodedJpeg) && this.timeoutMs == uploadImageRequest.timeoutMs;
    }

    public final String getBase64EncodedJpeg() {
        return this.base64EncodedJpeg;
    }

    public final int getTimeoutMs() {
        return this.timeoutMs;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.timeoutMs) + c$$ExternalSyntheticOutline0.m(this.url.hashCode() * 31, 31, this.base64EncodedJpeg);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.timeoutMs, MetricSchema$$ExternalSyntheticOutline2.m("UploadImageRequest(url=", this.url, ", base64EncodedJpeg=", this.base64EncodedJpeg, ", timeoutMs="));
    }
}
