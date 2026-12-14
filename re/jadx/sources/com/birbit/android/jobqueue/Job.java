package com.birbit.android.jobqueue;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.birbit.android.jobqueue.log.JqLog;
import com.birbit.android.jobqueue.timer.SystemTimer;
import com.birbit.android.jobqueue.timer.Timer;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes26.dex */
public abstract class Job implements Serializable {
    public static final int DEFAULT_RETRY_LIMIT = 20;
    static final String SINGLE_ID_TAG_PREFIX = "job-single-id:";
    private static final long serialVersionUID = 3;
    private transient Context applicationContext;
    volatile transient boolean cancelled;
    private transient int currentRunCount;
    private transient String groupId;
    private volatile transient boolean isDeadlineReached;
    transient int priority;
    private transient Set<String> readonlyTags;
    transient int requiredNetworkType;
    private volatile transient boolean sealed;
    private transient String id = UUID.randomUUID().toString();
    private transient boolean persistent = false;
    private transient long delayInMs = Math.max(0L, 0L);
    private transient long deadlineInMs = Math.max(0L, 0L);
    private transient boolean cancelOnDeadline = Boolean.TRUE.equals(null);

    public Job(Params params) {
        this.requiredNetworkType = params.requiredNetworkType;
        this.groupId = null;
        this.priority = params.priority;
        String str = params.singleId;
        HashSet<String> hashSet = params.tags;
        if (hashSet != null || str != null) {
            hashSet = hashSet == null ? new HashSet<>() : hashSet;
            if (str != null) {
                String strCreateTagForSingleId = createTagForSingleId(str);
                hashSet.add(strCreateTagForSingleId);
                if (this.groupId == null) {
                    this.groupId = strCreateTagForSingleId;
                }
            }
            this.readonlyTags = Collections.unmodifiableSet(hashSet);
        }
        long j2 = this.deadlineInMs;
        if (j2 <= 0 || j2 >= this.delayInMs) {
            return;
        }
        throw new IllegalArgumentException("deadline cannot be less than the delay. It does not make sense. deadline:" + this.deadlineInMs + ",delay:" + this.delayInMs);
    }

    private String createTagForSingleId(String str) {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(SINGLE_ID_TAG_PREFIX, str);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        if (!this.sealed) {
            throw new IllegalStateException("A job cannot be serialized w/o first being added into a job manager.");
        }
    }

    public void assertNotCancelled() {
        if (this.cancelled) {
            throw new RuntimeException("job is cancelled");
        }
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public final int getCurrentRunCount() {
        return this.currentRunCount;
    }

    public long getDeadlineInMs() {
        return this.deadlineInMs;
    }

    public final long getDelayInMs() {
        return this.delayInMs;
    }

    public final String getId() {
        return this.id;
    }

    public final int getPriority() {
        return this.priority;
    }

    public int getRetryLimit() {
        return 20;
    }

    public final String getRunGroupId() {
        return this.groupId;
    }

    public final String getSingleInstanceId() {
        Set<String> set = this.readonlyTags;
        if (set == null) {
            return null;
        }
        for (String str : set) {
            if (str.startsWith(SINGLE_ID_TAG_PREFIX)) {
                return str;
            }
        }
        return null;
    }

    @Nullable
    public final Set<String> getTags() {
        return this.readonlyTags;
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public boolean isDeadlineReached() {
        return this.isDeadlineReached;
    }

    public final boolean isPersistent() {
        return this.persistent;
    }

    public abstract void onAdded();

    public abstract void onCancel(int i2, @Nullable Throwable th);

    public abstract void onRun() throws Throwable;

    public final boolean requiresNetwork() {
        return this.requiredNetworkType >= 1;
    }

    public final boolean requiresUnmeteredNetwork() {
        return this.requiredNetworkType >= 2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00be  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    public final int safeRun(JobHolder jobHolder, int i2, Timer timer) {
        boolean z2;
        boolean z3;
        Throwable th;
        this.currentRunCount = i2;
        if (JqLog.isDebugEnabled()) {
            JqLog.d("running job %s", getClass().getSimpleName());
        }
        boolean z4 = false;
        try {
            onRun();
            if (JqLog.isDebugEnabled()) {
                JqLog.d("finished job %s", this);
            }
            th = null;
            z2 = false;
            z3 = false;
        } catch (Throwable th2) {
            JqLog.e(th2, "error while executing job %s", this);
            z2 = jobHolder.cancelOnDeadline && jobHolder.deadlineNs <= ((SystemTimer) timer).nanoTime();
            z3 = i2 < getRetryLimit() && !z2;
            if (!z3 || this.cancelled) {
                th = th2;
            } else {
                try {
                    RetryConstraint retryConstraintShouldReRunOnThrowable = shouldReRunOnThrowable(th2, i2, getRetryLimit());
                    if (retryConstraintShouldReRunOnThrowable == null) {
                        retryConstraintShouldReRunOnThrowable = RetryConstraint.RETRY;
                    }
                    jobHolder.retryConstraint = retryConstraintShouldReRunOnThrowable;
                    th = th2;
                    z3 = retryConstraintShouldReRunOnThrowable.retry;
                } catch (Throwable th3) {
                    JqLog.e(th3, "shouldReRunOnThrowable did throw an exception", new Object[0]);
                    th = th2;
                    z4 = true;
                    JqLog.d("safeRunResult for %s : %s. re run:%s. cancelled: %s", this, Boolean.valueOf(!z4), Boolean.valueOf(z3), Boolean.valueOf(this.cancelled));
                    if (!z4) {
                        return 1;
                    }
                    if (jobHolder.cancelledSingleId) {
                        return 6;
                    }
                    if (jobHolder.cancelled) {
                        return 3;
                    }
                    if (z3) {
                        return 4;
                    }
                    if (z2) {
                        return 7;
                    }
                    if (i2 < getRetryLimit()) {
                        jobHolder.throwable = th;
                        return 5;
                    }
                    jobHolder.throwable = th;
                    return 2;
                }
            }
            z4 = true;
        }
        JqLog.d("safeRunResult for %s : %s. re run:%s. cancelled: %s", this, Boolean.valueOf(!z4), Boolean.valueOf(z3), Boolean.valueOf(this.cancelled));
        if (!z4) {
            return 1;
        }
        if (jobHolder.cancelledSingleId) {
            return 6;
        }
        if (jobHolder.cancelled) {
            return 3;
        }
        if (z3) {
            return 4;
        }
        if (z2) {
            return 7;
        }
        if (i2 < getRetryLimit()) {
            jobHolder.throwable = th;
            return 5;
        }
        jobHolder.throwable = th;
        return 2;
    }

    public void setApplicationContext(Context context) {
        this.applicationContext = context;
    }

    public void setDeadlineReached(boolean z2) {
        this.isDeadlineReached = z2;
    }

    public boolean shouldCancelOnDeadline() {
        return this.cancelOnDeadline;
    }

    public abstract RetryConstraint shouldReRunOnThrowable(@NonNull Throwable th, int i2, int i3);

    public final void updateFromJobHolder(JobHolder jobHolder) {
        if (this.sealed) {
            throw new IllegalStateException("Cannot set a Job from JobHolder after it is sealed.");
        }
        this.id = jobHolder.id;
        this.groupId = jobHolder.groupId;
        this.priority = jobHolder.priority;
        this.persistent = jobHolder.persistent;
        this.readonlyTags = jobHolder.tags;
        this.requiredNetworkType = jobHolder.requiredNetworkType;
        this.sealed = true;
    }
}
