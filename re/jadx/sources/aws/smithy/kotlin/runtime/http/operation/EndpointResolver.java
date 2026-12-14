package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.client.endpoints.Endpoint;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: OperationEndpoint.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface EndpointResolver {
    Object resolve(ResolveEndpointRequest resolveEndpointRequest, Continuation<? super Endpoint> continuation);
}
