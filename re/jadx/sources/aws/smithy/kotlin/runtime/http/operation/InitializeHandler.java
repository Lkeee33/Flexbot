package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.io.Handler;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkOperationExecution.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class InitializeHandler<Input, Output> implements Handler<Input, Output> {
    public final Handler<Input, Output> inner;

    /* JADX WARN: Multi-variable type inference failed */
    public InitializeHandler(Handler<? super Input, ? extends Output> inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.inner = inner;
    }

    @Override // aws.smithy.kotlin.runtime.io.Handler
    public final Object call(Object obj, ContinuationImpl continuationImpl) {
        return this.inner.call(obj, continuationImpl);
    }
}
