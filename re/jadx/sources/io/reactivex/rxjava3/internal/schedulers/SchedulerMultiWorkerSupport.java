package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Scheduler;

/* JADX INFO: loaded from: classes20.dex */
public interface SchedulerMultiWorkerSupport {

    public interface WorkerCallback {
        void onWorker(int i2, @NonNull Scheduler.Worker worker);
    }

    void createWorkers(int i2, @NonNull WorkerCallback workerCallback);
}
