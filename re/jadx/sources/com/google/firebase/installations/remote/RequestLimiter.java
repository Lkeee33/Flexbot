package com.google.firebase.installations.remote;

import androidx.annotation.GuardedBy;
import com.google.firebase.installations.Utils;
import com.google.firebase.installations.time.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes14.dex */
public class RequestLimiter {
    private static final long MAXIMUM_BACKOFF_DURATION_FOR_CONFIGURATION_ERRORS = TimeUnit.HOURS.toMillis(24);
    private static final long MAXIMUM_BACKOFF_DURATION_FOR_SERVER_ERRORS = TimeUnit.MINUTES.toMillis(30);

    @GuardedBy("this")
    public int attemptCount;

    @GuardedBy("this")
    public long nextRequestTime;
    public final Utils utils = Utils.getInstance();

    private static boolean isRetryableError(int i2) {
        if (i2 != 429) {
            return i2 >= 500 && i2 < 600;
        }
        return true;
    }

    private static boolean isSuccessfulOrRequiresNewFidCreation(int i2) {
        return (i2 >= 200 && i2 < 300) || i2 == 401 || i2 == 404;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    public final synchronized boolean isRequestAllowed() {
        boolean z2;
        if (this.attemptCount != 0) {
            ((SystemClock) this.utils.clock).getClass();
            if (System.currentTimeMillis() > this.nextRequestTime) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        return z2;
    }

    public final synchronized void setNextRequestTime(int i2) {
        long jMin;
        if (isSuccessfulOrRequiresNewFidCreation(i2)) {
            synchronized (this) {
                this.attemptCount = 0;
            }
            return;
        }
        this.attemptCount++;
        synchronized (this) {
            if (isRetryableError(i2)) {
                double dPow = Math.pow(2.0d, this.attemptCount);
                this.utils.getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), MAXIMUM_BACKOFF_DURATION_FOR_SERVER_ERRORS);
            } else {
                jMin = MAXIMUM_BACKOFF_DURATION_FOR_CONFIGURATION_ERRORS;
            }
            ((SystemClock) this.utils.clock).getClass();
            this.nextRequestTime = System.currentTimeMillis() + jMin;
        }
        return;
        throw th;
    }
}
