package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.auth.AuthOption;
import aws.smithy.kotlin.runtime.http.request.HttpRequestBuilder;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: OperationAuth.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface AuthSchemeResolver {
    Object resolve(OperationRequest<HttpRequestBuilder> operationRequest, Continuation<? super List<? extends AuthOption>> continuation);
}
