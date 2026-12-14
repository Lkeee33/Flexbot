package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.retries.RetryStrategy;

/* JADX INFO: compiled from: RetryClientConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface RetryStrategyClientConfig {

    /* JADX INFO: compiled from: RetryClientConfig.kt */
    public interface Builder {
        void setRetryStrategy(RetryStrategy retryStrategy);
    }

    RetryStrategy getRetryStrategy();
}
