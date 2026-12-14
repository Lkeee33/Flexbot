package kotlinx.coroutines.internal;

import kotlinx.coroutines.EventLoopImplBase;

/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ThreadSafeHeapNode {
    void setHeap(EventLoopImplBase.DelayedTaskQueue delayedTaskQueue);

    void setIndex(int i2);
}
