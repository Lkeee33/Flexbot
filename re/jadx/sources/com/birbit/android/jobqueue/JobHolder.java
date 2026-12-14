package com.birbit.android.jobqueue;

import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes26.dex */
public final class JobHolder {
    public static final int RUN_RESULT_FAIL_FOR_CANCEL = 3;
    public static final int RUN_RESULT_FAIL_RUN_LIMIT = 2;
    public static final int RUN_RESULT_FAIL_SHOULD_RE_RUN = 5;
    public static final int RUN_RESULT_FAIL_SINGLE_ID = 6;
    public static final int RUN_RESULT_HIT_DEADLINE = 7;
    public static final int RUN_RESULT_SUCCESS = 1;
    public static final int RUN_RESULT_TRY_AGAIN = 4;
    public final boolean cancelOnDeadline;
    public volatile boolean cancelled;
    public volatile boolean cancelledSingleId;
    public final long createdNs;
    public final long deadlineNs;
    public long delayUntilNs;
    public final String groupId;
    public final String id;
    public Long insertionOrder;
    public final transient Job job;
    public final boolean persistent;
    public final int priority;
    public final int requiredNetworkType;
    public RetryConstraint retryConstraint;
    public int runCount;
    public long runningSessionId;
    public final Set<String> tags;

    @Nullable
    public Throwable throwable;

    public static class Builder {
        private static final int FLAG_CREATED_NS = 32;
        private static final int FLAG_DEADLINE = 128;
        private static final int FLAG_DELAY_UNTIL = 64;
        private static final int FLAG_GROUP_ID = 8;
        private static final int FLAG_ID = 4;
        private static final int FLAG_JOB = 16;
        private static final int FLAG_PERSISTENT = 2;
        private static final int FLAG_PRIORITY = 1;
        private static final int FLAG_REQ_NETWORK = 1024;
        private static final int FLAG_RUNNING_SESSION_ID = 256;
        private static final int FLAG_TAGS = 512;
        private static final int REQUIRED_FLAGS = 2047;
        public long createdNs;
        public String groupId;
        public String id;
        public Long insertionOrder;
        public Job job;
        public boolean persistent;
        public int priority;
        public int requiredNetworkType;
        public long runningSessionId;
        public Set<String> tags;
        public int runCount = 0;
        public long delayUntilNs = Long.MIN_VALUE;
        public long deadlineNs = Long.MAX_VALUE;
        public boolean cancelOnDeadline = false;
        public int providedFlags = 0;

        public final JobHolder build() {
            Job job = this.job;
            if (job == null) {
                throw new IllegalArgumentException("must provide a job");
            }
            int i2 = this.providedFlags & REQUIRED_FLAGS;
            if (i2 != REQUIRED_FLAGS) {
                throw new IllegalArgumentException("must provide all required fields. your result:" + Long.toBinaryString(i2));
            }
            JobHolder jobHolder = new JobHolder(this.id, this.persistent, this.priority, this.groupId, this.runCount, job, this.createdNs, this.delayUntilNs, this.runningSessionId, this.tags, this.requiredNetworkType, this.deadlineNs, this.cancelOnDeadline);
            Long l2 = this.insertionOrder;
            if (l2 != null) {
                jobHolder.insertionOrder = l2;
            }
            job.updateFromJobHolder(jobHolder);
            return jobHolder;
        }
    }

    public JobHolder() {
        throw null;
    }

    public JobHolder(String str, boolean z2, int i2, String str2, int i3, Job job, long j2, long j3, long j4, Set set, int i4, long j5, boolean z3) {
        this.id = str;
        this.persistent = z2;
        this.priority = i2;
        this.groupId = str2;
        this.runCount = i3;
        this.createdNs = j2;
        this.delayUntilNs = j3;
        this.job = job;
        this.runningSessionId = j4;
        this.requiredNetworkType = i4;
        this.tags = set;
        this.deadlineNs = j5;
        this.cancelOnDeadline = z3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JobHolder) {
            return this.id.equals(((JobHolder) obj).id);
        }
        return false;
    }

    public final int hashCode() {
        return this.id.hashCode();
    }
}
