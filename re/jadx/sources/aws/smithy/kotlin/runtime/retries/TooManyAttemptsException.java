package aws.smithy.kotlin.runtime.retries;

import aws.smithy.kotlin.runtime.retries.delay.RetryCapacityExceededException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TooManyAttemptsException extends RetryException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooManyAttemptsException(String message, RetryCapacityExceededException retryCapacityExceededException, int i2, Object obj, Throwable th) {
        super(message, retryCapacityExceededException, i2, obj, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
