package aws.smithy.kotlin.runtime.http.middleware;

import aws.smithy.kotlin.runtime.http.request.HttpRequestBuilder;

/* JADX INFO: compiled from: RetryMiddleware.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RetryMiddlewareKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isRetryable(HttpRequestBuilder httpRequestBuilder) {
        return !httpRequestBuilder.body.getIsOneShot();
    }
}
