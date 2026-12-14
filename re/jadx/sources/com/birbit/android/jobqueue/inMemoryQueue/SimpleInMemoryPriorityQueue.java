package com.birbit.android.jobqueue.inMemoryQueue;

import androidx.annotation.NonNull;
import com.birbit.android.jobqueue.Constraint;
import com.birbit.android.jobqueue.JobHolder;
import com.birbit.android.jobqueue.JobQueue;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes26.dex */
public final class SimpleInMemoryPriorityQueue implements JobQueue {
    public final long sessionId;
    public final TreeSet<JobHolder> jobs = new TreeSet<>(new AnonymousClass1());
    public final HashMap idCache = new HashMap();
    public final AtomicLong insertionOrderCounter = new AtomicLong(0);
    public final ArrayList reusedList = new ArrayList();

    /* JADX INFO: renamed from: com.birbit.android.jobqueue.inMemoryQueue.SimpleInMemoryPriorityQueue$1, reason: invalid class name */
    public class AnonymousClass1 implements Comparator<JobHolder> {
        @Override // java.util.Comparator
        public final int compare(JobHolder jobHolder, JobHolder jobHolder2) {
            int i2;
            int i3;
            JobHolder jobHolder3 = jobHolder;
            JobHolder jobHolder4 = jobHolder2;
            int i4 = 0;
            if (jobHolder3.job.getId().equals(jobHolder4.job.getId())) {
                return 0;
            }
            int i5 = jobHolder3.priority;
            int i6 = jobHolder4.priority;
            if (i5 > i6) {
                i2 = -1;
            } else {
                i2 = i6 > i5 ? 1 : 0;
            }
            if (i2 != 0) {
                return i2;
            }
            long j2 = jobHolder3.createdNs;
            long j3 = jobHolder4.createdNs;
            if (j2 > j3) {
                i3 = -1;
            } else {
                i3 = j3 > j2 ? 1 : 0;
            }
            int i7 = -i3;
            if (i7 != 0) {
                return i7;
            }
            long jLongValue = jobHolder3.insertionOrder.longValue();
            long jLongValue2 = jobHolder4.insertionOrder.longValue();
            if (jLongValue > jLongValue2) {
                i4 = -1;
            } else if (jLongValue2 > jLongValue) {
                i4 = 1;
            }
            return -i4;
        }
    }

    public SimpleInMemoryPriorityQueue(long j2) {
        this.sessionId = j2;
    }

    private static boolean matches(JobHolder jobHolder, Constraint constraint, boolean z2) {
        long j2 = constraint.nowInNs;
        HashSet hashSet = constraint.tags;
        long j3 = jobHolder.deadlineNs;
        Set<String> set = jobHolder.tags;
        if (j2 < j3 && ((!z2 || j3 == Long.MAX_VALUE) && constraint.maxNetworkType < jobHolder.requiredNetworkType)) {
            return false;
        }
        Long l2 = constraint.timeLimit;
        if (l2 != null && jobHolder.delayUntilNs > l2.longValue()) {
            return false;
        }
        String str = jobHolder.groupId;
        if ((str != null && constraint.excludeGroups.contains(str)) || constraint.excludeJobIds.contains(jobHolder.id)) {
            return false;
        }
        if (constraint.tagConstraint != null) {
            return (set == null || hashSet.isEmpty() || !constraint.tagConstraint.matches(hashSet, set)) ? false : true;
        }
        return true;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void clear() {
        this.jobs.clear();
        this.idCache.clear();
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final int count() {
        return this.jobs.size();
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final int countReadyJobs(@NonNull Constraint constraint) {
        ArrayList arrayList = this.reusedList;
        arrayList.clear();
        int i2 = 0;
        for (JobHolder jobHolder : this.jobs) {
            String str = jobHolder.groupId;
            if (str == null || !arrayList.contains(str)) {
                if (matches(jobHolder, constraint, false)) {
                    i2++;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            }
        }
        arrayList.clear();
        return i2;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final JobHolder findJobById() {
        return (JobHolder) this.idCache.get(null);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    @NonNull
    public final Set<JobHolder> findJobs(@NonNull Constraint constraint) {
        HashSet hashSet = new HashSet();
        for (JobHolder jobHolder : this.jobs) {
            if (matches(jobHolder, constraint, false)) {
                hashSet.add(jobHolder);
            }
        }
        return hashSet;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final Long getNextJobDelayUntilNs(@NonNull Constraint constraint) {
        Long lValueOf = null;
        for (JobHolder jobHolder : this.jobs) {
            if (matches(jobHolder, constraint, true)) {
                long j2 = jobHolder.delayUntilNs;
                long jMin = jobHolder.deadlineNs;
                boolean z2 = j2 != Long.MIN_VALUE && matches(jobHolder, constraint, false);
                boolean z3 = jMin != Long.MAX_VALUE;
                if (z3 == z2) {
                    jMin = Math.min(jMin, jobHolder.delayUntilNs);
                } else if (!z3) {
                    jMin = jobHolder.delayUntilNs;
                }
                if (lValueOf == null || jMin < lValueOf.longValue()) {
                    lValueOf = Long.valueOf(jMin);
                }
            }
        }
        return lValueOf;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final boolean insert(@NonNull JobHolder jobHolder) {
        jobHolder.insertionOrder = Long.valueOf(this.insertionOrderCounter.incrementAndGet());
        String str = jobHolder.id;
        HashMap map = this.idCache;
        if (((JobHolder) map.get(str)) != null) {
            throw new IllegalArgumentException("cannot add a job with the same id twice");
        }
        map.put(str, jobHolder);
        this.jobs.add(jobHolder);
        return true;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final boolean insertOrReplace(@NonNull JobHolder jobHolder) {
        Long l2 = jobHolder.insertionOrder;
        String str = jobHolder.id;
        if (l2 == null) {
            insert(jobHolder);
            return true;
        }
        HashMap map = this.idCache;
        JobHolder jobHolder2 = (JobHolder) map.get(str);
        if (jobHolder2 != null) {
            remove(jobHolder2);
        }
        map.put(str, jobHolder);
        this.jobs.add(jobHolder);
        return true;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final JobHolder nextJobAndIncRunCount(@NonNull Constraint constraint) {
        for (JobHolder jobHolder : this.jobs) {
            if (matches(jobHolder, constraint, false)) {
                remove(jobHolder);
                jobHolder.runCount++;
                jobHolder.runningSessionId = this.sessionId;
                return jobHolder;
            }
        }
        return null;
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void onJobCancelled(JobHolder jobHolder) {
        remove(jobHolder);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void remove(@NonNull JobHolder jobHolder) {
        this.idCache.remove(jobHolder.id);
        this.jobs.remove(jobHolder);
    }

    @Override // com.birbit.android.jobqueue.JobQueue
    public final void substitute(@NonNull JobHolder jobHolder, @NonNull JobHolder jobHolder2) {
        remove(jobHolder2);
        insert(jobHolder);
    }
}
