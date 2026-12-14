package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.http.request.HttpRequest;

/* JADX INFO: compiled from: Interceptor.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface ProtocolRequestInterceptorContext<I, ProtocolRequest> extends RequestInterceptorContext<I> {
    HttpRequest getProtocolRequest();
}
