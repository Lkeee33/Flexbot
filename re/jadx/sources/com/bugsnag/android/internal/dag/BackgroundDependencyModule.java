package com.bugsnag.android.internal.dag;

import com.bugsnag.android.internal.BackgroundTaskService;
import com.bugsnag.android.internal.TaskType;

/* JADX INFO: compiled from: DependencyModule.kt */
/* JADX INFO: loaded from: classes27.dex */
public abstract class BackgroundDependencyModule {
    public final TaskType taskType;

    public /* synthetic */ BackgroundDependencyModule(BackgroundTaskService backgroundTaskService) {
        this(backgroundTaskService, TaskType.DEFAULT);
    }

    public BackgroundDependencyModule(BackgroundTaskService backgroundTaskService, TaskType taskType) {
        this.taskType = taskType;
    }
}
