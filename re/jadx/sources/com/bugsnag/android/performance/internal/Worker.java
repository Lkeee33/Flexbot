package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.Logger;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bugsnag/android/performance/internal/Worker;", "Ljava/lang/Runnable;", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Worker implements Runnable {
    public final ReentrantLock lock;
    public Thread runner;
    public volatile boolean running;
    public Function0<? extends List<? extends Task>> startup;
    public List<? extends Task> tasks;
    public boolean wakeIsPending;
    public final Condition wakeWorker;

    public Worker() {
        this(new Function0<List<? extends Task>>() { // from class: com.bugsnag.android.performance.internal.Worker.1
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends Task> invoke() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
    }

    public Worker(Function0<? extends List<? extends Task>> startup) {
        Intrinsics.checkNotNullParameter(startup, "startup");
        this.startup = startup;
        ReentrantLock reentrantLock = new ReentrantLock(false);
        this.lock = reentrantLock;
        this.wakeWorker = reentrantLock.newCondition();
    }

    public static void stop$default(Worker worker, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        synchronized (worker) {
            if (worker.running) {
                worker.running = false;
                Thread thread = worker.runner;
                if (thread != null) {
                    thread.interrupt();
                }
                if (z2) {
                    try {
                        Thread thread2 = worker.runner;
                        if (thread2 != null) {
                            thread2.join();
                        }
                    } catch (Throwable th) {
                        worker.runner = null;
                        throw th;
                    }
                }
                worker.runner = null;
            }
        }
    }

    public final void detachWorkers() {
        List<? extends Task> list = this.tasks;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasks");
            list = null;
        }
        for (Task task : list) {
            try {
                task.onDetach(this);
            } catch (Exception e2) {
                Logger.Global.w("unhandled exception while attempting to detach worker " + task, e2);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<? extends Task> listInvoke = this.startup.invoke();
        this.tasks = listInvoke;
        this.startup = new Function0<List<? extends Task>>() { // from class: com.bugsnag.android.performance.internal.Worker$runStartupTasks$1
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends Task> invoke() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
        if (listInvoke == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasks");
            listInvoke = null;
        }
        for (Task task : listInvoke) {
            try {
                task.onAttach(this);
            } catch (Exception e2) {
                Logger.Global.w("unhandled exception while attempting to attach worker " + task, e2);
            }
        }
        while (this.running) {
            try {
                if (runFixedTasks()) {
                    ReentrantLock reentrantLock = this.lock;
                    reentrantLock.lock();
                    try {
                        if (!this.wakeIsPending) {
                            try {
                                Condition condition = this.wakeWorker;
                                InternalDebug.INSTANCE.getClass();
                                condition.await(InternalDebug.getWorkerSleepMs(), TimeUnit.MILLISECONDS);
                            } catch (InterruptedException unused) {
                            }
                        }
                        this.wakeIsPending = false;
                        Unit unit = Unit.INSTANCE;
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                detachWorkers();
                throw th2;
            }
        }
        detachWorkers();
    }

    public final boolean runFixedTasks() {
        List<? extends Task> list = this.tasks;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasks");
            list = null;
        }
        boolean z2 = true;
        for (Task task : list) {
            try {
                if (task.execute()) {
                    z2 = false;
                }
            } catch (Exception e2) {
                Logger.Global.w("unhandled exception in a worker task: " + task, e2);
            }
        }
        return z2;
    }

    public final void wake() {
        if (this.running) {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                this.wakeIsPending = true;
                this.wakeWorker.signalAll();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
