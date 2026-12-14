package com.birbit.android.jobqueue;

/* JADX INFO: loaded from: classes26.dex */
public class RetryConstraint {
    public Long newDelayInMs;
    public final boolean retry;
    public static final RetryConstraint RETRY = new ImmutableRetryConstraint(true);
    public static final RetryConstraint CANCEL = new ImmutableRetryConstraint(false);

    public static class ImmutableRetryConstraint extends RetryConstraint {
        private static final String MESSAGE = "This object is immutable. Create a new one using the constructor.";
    }

    public RetryConstraint(boolean z2) {
        this.retry = z2;
    }

    public static RetryConstraint createExponentialBackoff(int i2, long j2) {
        RetryConstraint retryConstraint = new RetryConstraint(true);
        retryConstraint.newDelayInMs = Long.valueOf(j2 * ((long) Math.pow(2.0d, Math.max(0, i2 - 1))));
        return retryConstraint;
    }
}
