package com.birbit.android.jobqueue;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes26.dex */
public interface JobQueue {
    void clear();

    int count();

    int countReadyJobs(@NonNull Constraint constraint);

    @Nullable
    JobHolder findJobById();

    @NonNull
    Set<JobHolder> findJobs(@NonNull Constraint constraint);

    @Nullable
    Long getNextJobDelayUntilNs(@NonNull Constraint constraint);

    boolean insert(@NonNull JobHolder jobHolder);

    boolean insertOrReplace(@NonNull JobHolder jobHolder);

    @Nullable
    JobHolder nextJobAndIncRunCount(@NonNull Constraint constraint);

    void onJobCancelled(JobHolder jobHolder);

    void remove(@NonNull JobHolder jobHolder);

    void substitute(@NonNull JobHolder jobHolder, @NonNull JobHolder jobHolder2);
}
