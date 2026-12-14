package aws.smithy.kotlin.runtime.http.interceptors;

import aws.smithy.kotlin.runtime.client.RequestInterceptorContext;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InterceptorExecutor.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HttpInputInterceptorContext<I> implements RequestInterceptorContext<I> {
    public final ExecutionContext executionContext;
    public I request;

    /* JADX WARN: Multi-variable type inference failed */
    public HttpInputInterceptorContext(ExecutionContext executionContext, Object obj) {
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        this.request = obj;
        this.executionContext = executionContext;
    }

    public static HttpInputInterceptorContext copy$default(HttpInputInterceptorContext httpInputInterceptorContext, Object obj, ExecutionContext executionContext, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = httpInputInterceptorContext.request;
        }
        if ((i2 & 2) != 0) {
            executionContext = httpInputInterceptorContext.executionContext;
        }
        httpInputInterceptorContext.getClass();
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        return new HttpInputInterceptorContext(executionContext, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpInputInterceptorContext)) {
            return false;
        }
        HttpInputInterceptorContext httpInputInterceptorContext = (HttpInputInterceptorContext) obj;
        return Intrinsics.areEqual(this.request, httpInputInterceptorContext.request) && Intrinsics.areEqual(this.executionContext, httpInputInterceptorContext.executionContext);
    }

    @Override // aws.smithy.kotlin.runtime.client.RequestInterceptorContext
    public final I getRequest() {
        return this.request;
    }

    public final int hashCode() {
        I i2 = this.request;
        return this.executionContext.hashCode() + ((i2 == null ? 0 : i2.hashCode()) * 31);
    }

    public final String toString() {
        return "HttpInputInterceptorContext(request=" + this.request + ", executionContext=" + this.executionContext + ')';
    }
}
