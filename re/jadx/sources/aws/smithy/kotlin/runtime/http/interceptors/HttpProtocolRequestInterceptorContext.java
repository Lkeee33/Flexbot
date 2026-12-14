package aws.smithy.kotlin.runtime.http.interceptors;

import aws.smithy.kotlin.runtime.client.ProtocolRequestInterceptorContext;
import aws.smithy.kotlin.runtime.http.request.HttpRequest;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InterceptorExecutor.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HttpProtocolRequestInterceptorContext<I> implements ProtocolRequestInterceptorContext<I, HttpRequest> {
    public final ExecutionContext executionContext;
    public HttpRequest protocolRequest;
    public final I request;

    public HttpProtocolRequestInterceptorContext(I i2, HttpRequest protocolRequest, ExecutionContext executionContext) {
        Intrinsics.checkNotNullParameter(protocolRequest, "protocolRequest");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        this.request = i2;
        this.protocolRequest = protocolRequest;
        this.executionContext = executionContext;
    }

    public static HttpProtocolRequestInterceptorContext copy$default(HttpProtocolRequestInterceptorContext httpProtocolRequestInterceptorContext, Object obj, HttpRequest protocolRequest, ExecutionContext executionContext, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = httpProtocolRequestInterceptorContext.request;
        }
        if ((i2 & 2) != 0) {
            protocolRequest = httpProtocolRequestInterceptorContext.protocolRequest;
        }
        if ((i2 & 4) != 0) {
            executionContext = httpProtocolRequestInterceptorContext.executionContext;
        }
        httpProtocolRequestInterceptorContext.getClass();
        Intrinsics.checkNotNullParameter(protocolRequest, "protocolRequest");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        return new HttpProtocolRequestInterceptorContext(obj, protocolRequest, executionContext);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpProtocolRequestInterceptorContext)) {
            return false;
        }
        HttpProtocolRequestInterceptorContext httpProtocolRequestInterceptorContext = (HttpProtocolRequestInterceptorContext) obj;
        return Intrinsics.areEqual(this.request, httpProtocolRequestInterceptorContext.request) && Intrinsics.areEqual(this.protocolRequest, httpProtocolRequestInterceptorContext.protocolRequest) && Intrinsics.areEqual(this.executionContext, httpProtocolRequestInterceptorContext.executionContext);
    }

    @Override // aws.smithy.kotlin.runtime.client.ProtocolRequestInterceptorContext
    public final HttpRequest getProtocolRequest() {
        return this.protocolRequest;
    }

    @Override // aws.smithy.kotlin.runtime.client.RequestInterceptorContext
    public final I getRequest() {
        return this.request;
    }

    public final int hashCode() {
        I i2 = this.request;
        int iHashCode = i2 == null ? 0 : i2.hashCode();
        return this.executionContext.hashCode() + ((this.protocolRequest.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "HttpProtocolRequestInterceptorContext(request=" + this.request + ", protocolRequest=" + this.protocolRequest + ", executionContext=" + this.executionContext + ')';
    }
}
