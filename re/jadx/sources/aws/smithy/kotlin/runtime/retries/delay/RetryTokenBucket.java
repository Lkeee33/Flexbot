package aws.smithy.kotlin.runtime.retries.delay;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: RetryTokenBucket.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface RetryTokenBucket {
    Object acquireToken(ContinuationImpl continuationImpl);

    StandardRetryTokenBucket.Config getConfig();
}
