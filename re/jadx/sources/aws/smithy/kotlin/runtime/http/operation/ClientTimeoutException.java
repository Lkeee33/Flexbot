package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.ClientException;
import aws.smithy.kotlin.runtime.ErrorMetadata;
import aws.smithy.kotlin.runtime.collections.MutableAttributes;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Timeouts.kt */
/* JADX INFO: loaded from: classes22.dex */
public abstract class ClientTimeoutException extends ClientException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientTimeoutException(String message, Throwable cause, boolean z2) {
        super(message, cause);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
        MutableAttributes mutableAttributes = getSdkErrorMetadata().attributes;
        ErrorMetadata.INSTANCE.getClass();
        mutableAttributes.set(ErrorMetadata.Retryable, Boolean.valueOf(z2));
    }
}
