package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.http.response.HttpResponse;

/* JADX INFO: compiled from: Interceptor.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface ProtocolResponseInterceptorContext<I, ProtocolRequest, ProtocolResponse> extends ProtocolRequestInterceptorContext<I, ProtocolRequest> {
    HttpResponse getProtocolResponse();
}
