package aws.smithy.kotlin.runtime.retries.policy;

/* JADX INFO: compiled from: RetryPolicy.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface RetryPolicy<R> {
    RetryDirective evaluate(Object obj);
}
