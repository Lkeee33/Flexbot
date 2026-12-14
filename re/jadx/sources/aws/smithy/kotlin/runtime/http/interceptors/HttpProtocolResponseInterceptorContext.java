package aws.smithy.kotlin.runtime.http.interceptors;

import aws.smithy.kotlin.runtime.client.ProtocolResponseInterceptorContext;
import aws.smithy.kotlin.runtime.http.request.HttpRequest;
import aws.smithy.kotlin.runtime.http.response.HttpResponse;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InterceptorExecutor.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HttpProtocolResponseInterceptorContext<I> implements ProtocolResponseInterceptorContext<I, HttpRequest, HttpResponse> {
    public final ExecutionContext executionContext;
    public final HttpRequest protocolRequest;
    public HttpResponse protocolResponse;
    public final I request;

    public HttpProtocolResponseInterceptorContext(I i2, HttpRequest protocolRequest, HttpResponse protocolResponse, ExecutionContext executionContext) {
        Intrinsics.checkNotNullParameter(protocolRequest, "protocolRequest");
        Intrinsics.checkNotNullParameter(protocolResponse, "protocolResponse");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        this.request = i2;
        this.protocolRequest = protocolRequest;
        this.protocolResponse = protocolResponse;
        this.executionContext = executionContext;
    }

    public static HttpProtocolResponseInterceptorContext copy$default(HttpProtocolResponseInterceptorContext httpProtocolResponseInterceptorContext, Object obj, HttpRequest protocolRequest, HttpResponse protocolResponse, ExecutionContext executionContext, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = httpProtocolResponseInterceptorContext.request;
        }
        if ((i2 & 2) != 0) {
            protocolRequest = httpProtocolResponseInterceptorContext.protocolRequest;
        }
        if ((i2 & 4) != 0) {
            protocolResponse = httpProtocolResponseInterceptorContext.protocolResponse;
        }
        if ((i2 & 8) != 0) {
            executionContext = httpProtocolResponseInterceptorContext.executionContext;
        }
        httpProtocolResponseInterceptorContext.getClass();
        Intrinsics.checkNotNullParameter(protocolRequest, "protocolRequest");
        Intrinsics.checkNotNullParameter(protocolResponse, "protocolResponse");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        return new HttpProtocolResponseInterceptorContext(obj, protocolRequest, protocolResponse, executionContext);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpProtocolResponseInterceptorContext)) {
            return false;
        }
        HttpProtocolResponseInterceptorContext httpProtocolResponseInterceptorContext = (HttpProtocolResponseInterceptorContext) obj;
        return Intrinsics.areEqual(this.request, httpProtocolResponseInterceptorContext.request) && Intrinsics.areEqual(this.protocolRequest, httpProtocolResponseInterceptorContext.protocolRequest) && Intrinsics.areEqual(this.protocolResponse, httpProtocolResponseInterceptorContext.protocolResponse) && Intrinsics.areEqual(this.executionContext, httpProtocolResponseInterceptorContext.executionContext);
    }

    @Override // aws.smithy.kotlin.runtime.client.ProtocolRequestInterceptorContext
    public final HttpRequest getProtocolRequest() {
        return this.protocolRequest;
    }

    @Override // aws.smithy.kotlin.runtime.client.ProtocolResponseInterceptorContext
    public final HttpResponse getProtocolResponse() {
        return this.protocolResponse;
    }

    @Override // aws.smithy.kotlin.runtime.client.RequestInterceptorContext
    public final I getRequest() {
        return this.request;
    }

    public final int hashCode() {
        I i2 = this.request;
        return this.executionContext.hashCode() + ((this.protocolResponse.hashCode() + ((this.protocolRequest.hashCode() + ((i2 == null ? 0 : i2.hashCode()) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "HttpProtocolResponseInterceptorContext(request=" + this.request + ", protocolRequest=" + this.protocolRequest + ", protocolResponse=" + this.protocolResponse + ", executionContext=" + this.executionContext + ')';
    }
}
