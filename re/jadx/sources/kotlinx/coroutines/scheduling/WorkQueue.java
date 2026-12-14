package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: WorkQueue.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004R\u000b\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004R\u000b\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004R\u000b\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/scheduling/WorkQueue;", "", "<init>", "()V", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/scheduling/Task;", "lastScheduledTask", "Lkotlinx/atomicfu/AtomicInt;", "producerIndex", "consumerIndex", "blockingTasksInBuffer", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkQueue {
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    public final AtomicReferenceArray<Task> buffer = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    private static final /* synthetic */ AtomicReferenceFieldUpdater lastScheduledTask$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater producerIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater consumerIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater blockingTasksInBuffer$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer$volatile");

    public static /* synthetic */ Task add$default(WorkQueue workQueue, Task task, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return workQueue.add(task, z2);
    }

    public final Task add(Task task, boolean z2) {
        if (z2) {
            return addLast(task);
        }
        Task task2 = (Task) lastScheduledTask$volatile$FU.getAndSet(this, task);
        if (task2 == null) {
            return null;
        }
        return addLast(task2);
    }

    public final Task addLast(Task task) {
        if (producerIndex$volatile$FU.get(this) - consumerIndex$volatile$FU.get(this) == 127) {
            return task;
        }
        if (task.taskContext) {
            blockingTasksInBuffer$volatile$FU.incrementAndGet(this);
        }
        int i2 = producerIndex$volatile$FU.get(this) & 127;
        while (true) {
            AtomicReferenceArray<Task> atomicReferenceArray = this.buffer;
            if (atomicReferenceArray.get(i2) == null) {
                atomicReferenceArray.lazySet(i2, task);
                producerIndex$volatile$FU.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int getSize$kotlinx_coroutines_core() {
        return lastScheduledTask$volatile$FU.get(this) != null ? (producerIndex$volatile$FU.get(this) - consumerIndex$volatile$FU.get(this)) + 1 : producerIndex$volatile$FU.get(this) - consumerIndex$volatile$FU.get(this);
    }

    public final void offloadAllWorkTo(GlobalQueue globalQueue) {
        Task task = (Task) lastScheduledTask$volatile$FU.getAndSet(this, null);
        if (task != null) {
            globalQueue.addLast(task);
        }
        while (true) {
            Task taskPollBuffer = pollBuffer();
            if (taskPollBuffer == null) {
                return;
            } else {
                globalQueue.addLast(taskPollBuffer);
            }
        }
    }

    public final Task poll() {
        Task task = (Task) lastScheduledTask$volatile$FU.getAndSet(this, null);
        return task == null ? pollBuffer() : task;
    }

    public final Task pollBuffer() {
        Task andSet;
        while (true) {
            int i2 = consumerIndex$volatile$FU.get(this);
            if (i2 - producerIndex$volatile$FU.get(this) == 0) {
                return null;
            }
            int i3 = i2 & 127;
            if (consumerIndex$volatile$FU.compareAndSet(this, i2, i2 + 1) && (andSet = this.buffer.getAndSet(i3, null)) != null) {
                if (andSet.taskContext) {
                    blockingTasksInBuffer$volatile$FU.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    public final Task pollWithExclusiveMode(boolean z2) {
        Task task;
        do {
            task = (Task) lastScheduledTask$volatile$FU.get(this);
            if (task == null || task.taskContext != z2) {
                int i2 = consumerIndex$volatile$FU.get(this);
                int i3 = producerIndex$volatile$FU.get(this);
                while (i2 != i3 && (!z2 || blockingTasksInBuffer$volatile$FU.get(this) != 0)) {
                    i3--;
                    Task taskTryExtractFromTheMiddle = tryExtractFromTheMiddle(i3, z2);
                    if (taskTryExtractFromTheMiddle != null) {
                        return taskTryExtractFromTheMiddle;
                    }
                }
                return null;
            }
        } while (!lastScheduledTask$volatile$FU.compareAndSet(this, task, null));
        return task;
    }

    public final Task tryExtractFromTheMiddle(int i2, boolean z2) {
        int i3 = i2 & 127;
        AtomicReferenceArray<Task> atomicReferenceArray = this.buffer;
        Task task = atomicReferenceArray.get(i3);
        if (task == null || task.taskContext != z2 || !atomicReferenceArray.compareAndSet(i3, task, null)) {
            return null;
        }
        if (z2) {
            blockingTasksInBuffer$volatile$FU.decrementAndGet(this);
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object, kotlinx.coroutines.scheduling.Task] */
    /* JADX WARN: Type inference failed for: r0v11, types: [kotlinx.coroutines.scheduling.Task] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlinx.coroutines.scheduling.Task] */
    public final long trySteal(Ref$ObjectRef ref$ObjectRef, int i2) {
        T tTryExtractFromTheMiddle;
        ?? r0;
        if (i2 != 3) {
            int i3 = consumerIndex$volatile$FU.get(this);
            int i4 = producerIndex$volatile$FU.get(this);
            boolean z2 = i2 == 1;
            while (true) {
                if (i3 != i4 && (!z2 || blockingTasksInBuffer$volatile$FU.get(this) != 0)) {
                    int i5 = i3 + 1;
                    tTryExtractFromTheMiddle = tryExtractFromTheMiddle(i3, z2);
                    if (tTryExtractFromTheMiddle != 0) {
                        break;
                    }
                    i3 = i5;
                } else {
                    tTryExtractFromTheMiddle = 0;
                    break;
                }
            }
        } else {
            tTryExtractFromTheMiddle = pollBuffer();
        }
        if (tTryExtractFromTheMiddle != 0) {
            ref$ObjectRef.element = tTryExtractFromTheMiddle;
            return -1L;
        }
        do {
            r0 = (Task) lastScheduledTask$volatile$FU.get(this);
            if (r0 == 0) {
                return -2L;
            }
            if (((r0.taskContext ? 1 : 2) & i2) == 0) {
                return -2L;
            }
            long jNanoTime = TasksKt.schedulerTimeSource.nanoTime() - r0.submissionTime;
            long j2 = TasksKt.WORK_STEALING_TIME_RESOLUTION_NS;
            if (jNanoTime < j2) {
                return j2 - jNanoTime;
            }
        } while (!lastScheduledTask$volatile$FU.compareAndSet(this, r0, null));
        ref$ObjectRef.element = r0;
        return -1L;
    }
}
