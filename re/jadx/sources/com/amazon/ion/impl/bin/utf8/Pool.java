package com.amazon.ion.impl.bin.utf8;

import com.amazon.ion.impl.bin.utf8.Poolable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes24.dex */
public abstract class Pool<T extends Poolable<?>> {
    private static final int MAX_QUEUE_SIZE = 128;
    private final Allocator<T> allocator;
    private final Queue<T> objectQueue = new ConcurrentLinkedQueue();
    private final AtomicInteger size = new AtomicInteger(0);

    public interface Allocator<T extends Poolable<?>> {
        T newInstance(Pool<T> pool);
    }

    public Pool(Allocator<T> allocator) {
        this.allocator = allocator;
    }

    public T getOrCreate() {
        T tPoll = this.objectQueue.poll();
        if (tPoll == null) {
            return (T) this.allocator.newInstance(this);
        }
        this.size.decrementAndGet();
        return tPoll;
    }

    public void returnToPool(T t2) {
        if (this.size.getAndIncrement() < 128) {
            this.objectQueue.offer(t2);
        } else {
            this.size.decrementAndGet();
        }
    }
}
