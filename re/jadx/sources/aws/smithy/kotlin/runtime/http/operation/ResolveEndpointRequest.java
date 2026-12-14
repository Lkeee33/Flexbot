package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.http.request.HttpRequest;
import aws.smithy.kotlin.runtime.identity.Identity;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationEndpoint.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ResolveEndpointRequest {
    public final ExecutionContext context;
    public final HttpRequest httpRequest;
    public final Identity identity;

    public ResolveEndpointRequest(ExecutionContext context, HttpRequest httpRequest, Identity identity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.context = context;
        this.httpRequest = httpRequest;
        this.identity = identity;
    }

    public static ResolveEndpointRequest copy$default(ResolveEndpointRequest resolveEndpointRequest, ExecutionContext context, HttpRequest httpRequest, Identity identity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = resolveEndpointRequest.context;
        }
        if ((i2 & 2) != 0) {
            httpRequest = resolveEndpointRequest.httpRequest;
        }
        if ((i2 & 4) != 0) {
            identity = resolveEndpointRequest.identity;
        }
        resolveEndpointRequest.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(identity, "identity");
        return new ResolveEndpointRequest(context, httpRequest, identity);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveEndpointRequest)) {
            return false;
        }
        ResolveEndpointRequest resolveEndpointRequest = (ResolveEndpointRequest) obj;
        return Intrinsics.areEqual(this.context, resolveEndpointRequest.context) && Intrinsics.areEqual(this.httpRequest, resolveEndpointRequest.httpRequest) && Intrinsics.areEqual(this.identity, resolveEndpointRequest.identity);
    }

    public final int hashCode() {
        return this.identity.hashCode() + ((this.httpRequest.hashCode() + (this.context.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ResolveEndpointRequest(context=" + this.context + ", httpRequest=" + this.httpRequest + ", identity=" + this.identity + ')';
    }
}
