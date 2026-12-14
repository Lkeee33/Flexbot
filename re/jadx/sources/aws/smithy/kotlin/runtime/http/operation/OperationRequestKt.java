package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.util.CanDeepCopy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class OperationRequestKt {
    public static final <T extends CanDeepCopy<? extends T>> OperationRequest<T> deepCopy(OperationRequest<T> operationRequest) {
        Intrinsics.checkNotNullParameter(operationRequest, "<this>");
        return new OperationRequest<>(operationRequest.context, operationRequest.subject.deepCopy());
    }
}
