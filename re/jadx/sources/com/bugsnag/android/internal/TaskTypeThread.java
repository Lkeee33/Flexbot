package com.bugsnag.android.internal;

/* JADX INFO: compiled from: BackgroundTaskService.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class TaskTypeThread extends Thread {
    public final TaskType taskType;

    public TaskTypeThread(String str, TaskType taskType, Runnable runnable) {
        super(runnable, str);
        this.taskType = taskType;
    }
}
