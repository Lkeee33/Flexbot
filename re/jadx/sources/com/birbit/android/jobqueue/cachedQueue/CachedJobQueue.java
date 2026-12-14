package com.birbit.android.jobqueue.cachedQueue;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.birbit.android.jobqueue.Constraint;
import com.birbit.android.jobqueue.JobHolder;
import com.birbit.android.jobqueue.JobQueue;
import java.util.Set;

/* JADX INFO: loaded from: classes26.dex */
public final class CachedJobQueue implements JobQueue {
    public Integer cachedCount;
    public final JobQueue delegate;

    public CachedJobQueue(JobQueue jobQueue) {
        this.delegate = jobQueue;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void clear() {
        this.cachedCount = null;
        this.delegate.clear();
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final int count() {
        if (this.cachedCount == null) {
            this.cachedCount = Integer.valueOf(this.delegate.count());
        }
        return this.cachedCount.intValue();
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final int countReadyJobs(@NonNull Constraint constraint) {
        Integer num = this.cachedCount;
        if (num == null || num.intValue() != 0) {
            return this.delegate.countReadyJobs(constraint);
        }
        return 0;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    @Nullable
    public final JobHolder findJobById() {
        return this.delegate.findJobById();
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    @NonNull
    public final Set<JobHolder> findJobs(@NonNull Constraint constraint) {
        return this.delegate.findJobs(constraint);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final Long getNextJobDelayUntilNs(@NonNull Constraint constraint) {
        return this.delegate.getNextJobDelayUntilNs(constraint);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final boolean insert(@NonNull JobHolder jobHolder) {
        this.cachedCount = null;
        return this.delegate.insert(jobHolder);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final boolean insertOrReplace(@NonNull JobHolder jobHolder) {
        this.cachedCount = null;
        return this.delegate.insertOrReplace(jobHolder);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final JobHolder nextJobAndIncRunCount(@NonNull Constraint constraint) {
        Integer num;
        Integer num2 = this.cachedCount;
        if (num2 != null && num2.intValue() == 0) {
            return null;
        }
        JobHolder jobHolderNextJobAndIncRunCount = this.delegate.nextJobAndIncRunCount(constraint);
        if (jobHolderNextJobAndIncRunCount != null && (num = this.cachedCount) != null) {
            this.cachedCount = Integer.valueOf(num.intValue() - 1);
        }
        return jobHolderNextJobAndIncRunCount;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void onJobCancelled(@NonNull JobHolder jobHolder) {
        this.cachedCount = null;
        this.delegate.onJobCancelled(jobHolder);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void remove(@NonNull JobHolder jobHolder) {
        this.cachedCount = null;
        this.delegate.remove(jobHolder);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void substitute(@NonNull JobHolder jobHolder, @NonNull JobHolder jobHolder2) {
        this.cachedCount = null;
        this.delegate.substitute(jobHolder, jobHolder2);
    }
}
