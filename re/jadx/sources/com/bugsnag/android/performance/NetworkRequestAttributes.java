package com.bugsnag.android.performance;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkRequestAttributes.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\u0012"}, d2 = {"Lcom/bugsnag/android/performance/NetworkRequestAttributes;", "", "()V", "setHttpFlavor", "", "span", "Lcom/bugsnag/android/performance/Span;", "httpFlavor", "", "setRequestContentLength", "contentLength", "", "setResponseCode", "statusCode", "", "setResponseContentLength", "setUncompressedRequestContentLength", "setUncompressedResponseContentLength", "bugsnag-android-performance_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NetworkRequestAttributes {
    public static final NetworkRequestAttributes INSTANCE = new NetworkRequestAttributes();

    private NetworkRequestAttributes() {
    }

    @JvmStatic
    public static final void setHttpFlavor(Span span, String httpFlavor) {
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(httpFlavor, "httpFlavor");
        span.setAttribute("http.flavor", httpFlavor);
    }

    @JvmStatic
    public static final void setRequestContentLength(Span span, long contentLength) {
        Intrinsics.checkNotNullParameter(span, "span");
        span.setAttribute(contentLength, "http.request_content_length");
    }

    @JvmStatic
    public static final void setResponseCode(Span span, int statusCode) {
        Intrinsics.checkNotNullParameter(span, "span");
        span.setAttribute(statusCode, "http.status_code");
    }

    @JvmStatic
    public static final void setResponseContentLength(Span span, long contentLength) {
        Intrinsics.checkNotNullParameter(span, "span");
        span.setAttribute(contentLength, "http.response_content_length");
    }

    @JvmStatic
    public static final void setUncompressedRequestContentLength(Span span, long contentLength) {
        Intrinsics.checkNotNullParameter(span, "span");
        span.setAttribute(contentLength, "http.request_content_length_uncompressed");
    }

    @JvmStatic
    public static final void setUncompressedResponseContentLength(Span span, long contentLength) {
        Intrinsics.checkNotNullParameter(span, "span");
        span.setAttribute(contentLength, "http.response_content_length_uncompressed");
    }
}
