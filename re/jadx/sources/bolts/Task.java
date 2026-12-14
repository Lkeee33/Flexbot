package bolts;

import com.facebook.imagepipeline.core.ImagePipeline$$ExternalSyntheticLambda2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes22.dex */
public class Task<TResult> {
    private static volatile UnobservedExceptionHandler unobservedExceptionHandler;
    public boolean cancelled;
    public boolean complete;
    public Exception error;
    public boolean errorHasBeenObserved;
    public TResult result;
    public static final ExecutorService BACKGROUND_EXECUTOR = BoltsExecutors.background();
    private static final Executor IMMEDIATE_EXECUTOR = BoltsExecutors.immediate();
    public static final Executor UI_THREAD_EXECUTOR = AndroidExecutors.uiThread();
    private static Task<?> TASK_NULL = new Task<>((Boolean) null);
    private static Task<Boolean> TASK_TRUE = new Task<>(Boolean.TRUE);
    private static Task<Boolean> TASK_FALSE = new Task<>(Boolean.FALSE);
    private static Task<?> TASK_CANCELLED = new Task<>(0);
    public final Object lock = new Object();
    public ArrayList continuations = new ArrayList();

    /* JADX INFO: renamed from: bolts.Task$2, reason: invalid class name */
    public static class AnonymousClass2 implements Runnable {
        public final /* synthetic */ ScheduledFuture val$scheduled;
        public final /* synthetic */ bolts.TaskCompletionSource val$tcs;

        public AnonymousClass2(ScheduledFuture scheduledFuture, bolts.TaskCompletionSource taskCompletionSource) {
            this.val$scheduled = scheduledFuture;
            this.val$tcs = taskCompletionSource;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.val$scheduled.cancel(true);
            this.val$tcs.task.trySetCancelled();
        }
    }

    public class TaskCompletionSource extends bolts.TaskCompletionSource<TResult> {
    }

    public interface UnobservedExceptionHandler {
    }

    public Task() {
    }

    public Task(int i2) {
        trySetCancelled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Task(Boolean bool) {
        trySetResult(bool);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable) {
        return call(callable, IMMEDIATE_EXECUTOR, null);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable, CancellationToken cancellationToken) {
        return call(callable, IMMEDIATE_EXECUTOR, cancellationToken);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable, Executor executor) {
        return call(callable, executor, null);
    }

    public static <TResult> Task<TResult> call(final Callable<TResult> callable, Executor executor, final CancellationToken cancellationToken) {
        final bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        try {
            executor.execute(new Runnable() { // from class: bolts.Task.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    bolts.TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    CancellationToken cancellationToken2 = cancellationToken;
                    if (cancellationToken2 != null && cancellationToken2.tokenSource.isCancellationRequested()) {
                        taskCompletionSource2.setCancelled();
                        return;
                    }
                    try {
                        taskCompletionSource2.setResult(callable.call());
                    } catch (CancellationException unused) {
                        taskCompletionSource2.setCancelled();
                    } catch (Exception e2) {
                        taskCompletionSource2.setError(e2);
                    }
                }
            });
        } catch (Exception e2) {
            taskCompletionSource.setError(new ExecutorException(e2));
        }
        return taskCompletionSource.task;
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable) {
        return call(callable, BACKGROUND_EXECUTOR, null);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable, CancellationToken cancellationToken) {
        return call(callable, BACKGROUND_EXECUTOR, cancellationToken);
    }

    public static <TResult> Task<TResult> cancelled() {
        return (Task<TResult>) TASK_CANCELLED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void completeAfterTask(final bolts.TaskCompletionSource<TContinuationResult> taskCompletionSource, final Continuation<TResult, Task<TContinuationResult>> continuation, final Task<TResult> task, Executor executor, final CancellationToken cancellationToken) {
        try {
            executor.execute(new Runnable() { // from class: bolts.Task.15
                @Override // java.lang.Runnable
                public final void run() {
                    bolts.TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    CancellationToken cancellationToken2 = cancellationToken;
                    if (cancellationToken2 != null && cancellationToken2.tokenSource.isCancellationRequested()) {
                        taskCompletionSource2.setCancelled();
                        return;
                    }
                    try {
                        Task task2 = (Task) continuation.then(task);
                        if (task2 == null) {
                            taskCompletionSource2.setResult(null);
                        } else {
                            task2.continueWith(new Continuation<TContinuationResult, Void>() { // from class: bolts.Task.15.1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // bolts.Continuation
                                public final Void then(Task task3) throws Exception {
                                    AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                                    CancellationToken cancellationToken3 = cancellationToken;
                                    bolts.TaskCompletionSource taskCompletionSource3 = taskCompletionSource;
                                    if (cancellationToken3 != null && cancellationToken3.tokenSource.isCancellationRequested()) {
                                        taskCompletionSource3.setCancelled();
                                        return null;
                                    }
                                    if (task3.isCancelled()) {
                                        taskCompletionSource3.setCancelled();
                                        return null;
                                    }
                                    if (task3.isFaulted()) {
                                        taskCompletionSource3.setError(task3.getError());
                                        return null;
                                    }
                                    taskCompletionSource3.setResult(task3.getResult());
                                    return null;
                                }
                            });
                        }
                    } catch (CancellationException unused) {
                        taskCompletionSource2.setCancelled();
                    } catch (Exception e2) {
                        taskCompletionSource2.setError(e2);
                    }
                }
            });
        } catch (Exception e2) {
            taskCompletionSource.setError(new ExecutorException(e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void completeImmediately(final bolts.TaskCompletionSource<TContinuationResult> taskCompletionSource, final Continuation<TResult, TContinuationResult> continuation, final Task<TResult> task, Executor executor, final CancellationToken cancellationToken) {
        try {
            executor.execute(new Runnable() { // from class: bolts.Task.14
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    bolts.TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    CancellationToken cancellationToken2 = cancellationToken;
                    if (cancellationToken2 != null && cancellationToken2.tokenSource.isCancellationRequested()) {
                        taskCompletionSource2.setCancelled();
                        return;
                    }
                    try {
                        taskCompletionSource2.setResult(continuation.then(task));
                    } catch (CancellationException unused) {
                        taskCompletionSource2.setCancelled();
                    } catch (Exception e2) {
                        taskCompletionSource2.setError(e2);
                    }
                }
            });
        } catch (Exception e2) {
            taskCompletionSource.setError(new ExecutorException(e2));
        }
    }

    public static <TResult> Task<TResult>.TaskCompletionSource create() {
        new Task();
        return new TaskCompletionSource();
    }

    public static Task<Void> delay(long j2) {
        return delay(j2, BoltsExecutors.scheduled(), null);
    }

    public static Task<Void> delay(long j2, CancellationToken cancellationToken) {
        return delay(j2, BoltsExecutors.scheduled(), cancellationToken);
    }

    public static Task<Void> delay(long j2, ScheduledExecutorService scheduledExecutorService, CancellationToken cancellationToken) {
        if (cancellationToken != null && cancellationToken.tokenSource.isCancellationRequested()) {
            return cancelled();
        }
        if (j2 <= 0) {
            return forResult(null);
        }
        final bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: bolts.Task.1
            @Override // java.lang.Runnable
            public final void run() {
                taskCompletionSource.task.trySetResult(null);
            }
        }, j2, TimeUnit.MILLISECONDS);
        if (cancellationToken != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(scheduledFutureSchedule, taskCompletionSource);
            CancellationTokenSource cancellationTokenSource = cancellationToken.tokenSource;
            synchronized (cancellationTokenSource.lock) {
                try {
                    cancellationTokenSource.throwIfClosed();
                    CancellationTokenRegistration cancellationTokenRegistration = new CancellationTokenRegistration(cancellationTokenSource, anonymousClass2);
                    if (cancellationTokenSource.cancellationRequested) {
                        cancellationTokenRegistration.runAction();
                    } else {
                        cancellationTokenSource.registrations.add(cancellationTokenRegistration);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return taskCompletionSource.task;
    }

    public static <TResult> Task<TResult> forError(Exception exc) {
        bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        taskCompletionSource.setError(exc);
        return taskCompletionSource.task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <TResult> Task<TResult> forResult(TResult tresult) {
        if (tresult == 0) {
            return (Task<TResult>) TASK_NULL;
        }
        if (tresult instanceof Boolean) {
            return ((Boolean) tresult).booleanValue() ? (Task<TResult>) TASK_TRUE : (Task<TResult>) TASK_FALSE;
        }
        bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        taskCompletionSource.setResult(tresult);
        return taskCompletionSource.task;
    }

    public static UnobservedExceptionHandler getUnobservedExceptionHandler() {
        return null;
    }

    public static void setUnobservedExceptionHandler(UnobservedExceptionHandler unobservedExceptionHandler2) {
    }

    public static Task<Void> whenAll(Collection<? extends Task<?>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        final bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        final ArrayList arrayList = new ArrayList();
        final Object obj = new Object();
        final AtomicInteger atomicInteger = new AtomicInteger(collection.size());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new Continuation<Object, Void>() { // from class: bolts.Task.8
                @Override // bolts.Continuation
                public final Void then(Task<Object> task) throws Exception {
                    if (task.isFaulted()) {
                        synchronized (obj) {
                            arrayList.add(task.getError());
                        }
                    }
                    if (task.isCancelled()) {
                        atomicBoolean.set(true);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        if (arrayList.size() != 0) {
                            if (arrayList.size() == 1) {
                                taskCompletionSource.setError((Exception) arrayList.get(0));
                                return null;
                            }
                            String str = String.format("There were %d exceptions.", Integer.valueOf(arrayList.size()));
                            ArrayList arrayList2 = arrayList;
                            AggregateException aggregateException = new AggregateException(str, arrayList2.size() > 0 ? (Throwable) arrayList2.get(0) : null);
                            aggregateException.innerThrowables = Collections.unmodifiableList(arrayList2);
                            taskCompletionSource.setError(aggregateException);
                            return null;
                        }
                        if (atomicBoolean.get()) {
                            taskCompletionSource.setCancelled();
                            return null;
                        }
                        taskCompletionSource.setResult(null);
                    }
                    return null;
                }
            });
        }
        return taskCompletionSource.task;
    }

    public static <TResult> Task<List<TResult>> whenAllResult(final Collection<? extends Task<TResult>> collection) {
        Task<Void> taskWhenAll = whenAll(collection);
        final Continuation<Void, List<TResult>> continuation = new Continuation<Void, List<TResult>>() { // from class: bolts.Task.7
            @Override // bolts.Continuation
            public final Object then(Task<Void> task) throws Exception {
                Collection collection2 = collection;
                if (collection2.size() == 0) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Task) it.next()).getResult());
                }
                return arrayList;
            }
        };
        taskWhenAll.getClass();
        return (Task<List<TResult>>) taskWhenAll.continueWithTask(new Continuation<Object, Task<Object>>() { // from class: bolts.Task.12
            @Override // bolts.Continuation
            public final Task<Object> then(Task<Object> task) throws Exception {
                if (task.isFaulted()) {
                    return Task.forError(task.getError());
                }
                return task.isCancelled() ? Task.cancelled() : task.continueWith(continuation);
            }
        }, IMMEDIATE_EXECUTOR, null);
    }

    public static Task<Task<?>> whenAny(Collection<? extends Task<?>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        final bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new Continuation<Object, Void>() { // from class: bolts.Task.6
                @Override // bolts.Continuation
                public final Void then(Task<Object> task) throws Exception {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        taskCompletionSource.setResult(task);
                        return null;
                    }
                    task.getError();
                    return null;
                }
            });
        }
        return taskCompletionSource.task;
    }

    public static <TResult> Task<Task<TResult>> whenAnyResult(Collection<? extends Task<TResult>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        final bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<TResult>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new Continuation<TResult, Void>() { // from class: bolts.Task.5
                @Override // bolts.Continuation
                public final Void then(Task task) throws Exception {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        taskCompletionSource.setResult(task);
                        return null;
                    }
                    task.getError();
                    return null;
                }
            });
        }
        return taskCompletionSource.task;
    }

    public final <TContinuationResult> Task<TContinuationResult> continueWith(final Continuation<TResult, TContinuationResult> continuation) {
        boolean z2;
        final Executor executor = IMMEDIATE_EXECUTOR;
        final bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        synchronized (this.lock) {
            try {
                synchronized (this.lock) {
                    z2 = this.complete;
                }
                if (!z2) {
                    this.continuations.add(new Continuation<Object, Void>() { // from class: bolts.Task.10
                        @Override // bolts.Continuation
                        public final Void then(Task<Object> task) throws Exception {
                            Task.completeImmediately(taskCompletionSource, continuation, task, executor, null);
                            return null;
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            completeImmediately(taskCompletionSource, continuation, this, executor, null);
        }
        return taskCompletionSource.task;
    }

    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> continuation, CancellationToken cancellationToken) {
        return continueWithTask(continuation, IMMEDIATE_EXECUTOR, cancellationToken);
    }

    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(final Continuation<TResult, Task<TContinuationResult>> continuation, final Executor executor, final CancellationToken cancellationToken) {
        boolean z2;
        final bolts.TaskCompletionSource taskCompletionSource = new bolts.TaskCompletionSource();
        synchronized (this.lock) {
            try {
                synchronized (this.lock) {
                    z2 = this.complete;
                }
                if (!z2) {
                    this.continuations.add(new Continuation<TResult, Void>() { // from class: bolts.Task.11
                        @Override // bolts.Continuation
                        public final Void then(Task task) throws Exception {
                            Task.completeAfterTask(taskCompletionSource, continuation, task, executor, cancellationToken);
                            return null;
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            completeAfterTask(taskCompletionSource, continuation, this, executor, cancellationToken);
        }
        return taskCompletionSource.task;
    }

    public final Task continueWithTask(ImagePipeline$$ExternalSyntheticLambda2 imagePipeline$$ExternalSyntheticLambda2) {
        return continueWithTask(imagePipeline$$ExternalSyntheticLambda2, IMMEDIATE_EXECUTOR, null);
    }

    public final Exception getError() {
        Exception exc;
        synchronized (this.lock) {
            try {
                exc = this.error;
                if (exc != null) {
                    this.errorHasBeenObserved = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public final TResult getResult() {
        TResult tresult;
        synchronized (this.lock) {
            tresult = this.result;
        }
        return tresult;
    }

    public final boolean isCancelled() {
        boolean z2;
        synchronized (this.lock) {
            z2 = this.cancelled;
        }
        return z2;
    }

    public final boolean isFaulted() {
        boolean z2;
        synchronized (this.lock) {
            z2 = getError() != null;
        }
        return z2;
    }

    public final void runContinuations() {
        synchronized (this.lock) {
            Iterator it = this.continuations.iterator();
            while (it.hasNext()) {
                try {
                    ((Continuation) it.next()).then(this);
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            }
            this.continuations = null;
        }
    }

    public final boolean trySetCancelled() {
        synchronized (this.lock) {
            try {
                if (this.complete) {
                    return false;
                }
                this.complete = true;
                this.cancelled = true;
                this.lock.notifyAll();
                runContinuations();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean trySetResult(TResult tresult) {
        synchronized (this.lock) {
            try {
                if (this.complete) {
                    return false;
                }
                this.complete = true;
                this.result = tresult;
                this.lock.notifyAll();
                runContinuations();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
