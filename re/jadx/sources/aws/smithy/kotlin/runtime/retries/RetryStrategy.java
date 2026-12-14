package aws.smithy.kotlin.runtime.retries;

import aws.smithy.kotlin.runtime.http.middleware.PolicyLogger;
import aws.smithy.kotlin.runtime.http.middleware.RetryMiddleware;
import aws.smithy.kotlin.runtime.http.middleware.RetryMiddleware$handle$result$outcome$1;

/* JADX INFO: compiled from: RetryStrategy.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface RetryStrategy {

    /* JADX INFO: compiled from: RetryStrategy.kt */
    public interface Config {

        /* JADX INFO: compiled from: RetryStrategy.kt */
        public interface Builder {
        }
    }

    Config getConfig();

    Object retry(PolicyLogger policyLogger, RetryMiddleware$handle$result$outcome$1 retryMiddleware$handle$result$outcome$1, RetryMiddleware.AnonymousClass1 anonymousClass1);
}
