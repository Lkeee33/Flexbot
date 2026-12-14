package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Queue;

/* JADX INFO: loaded from: classes12.dex */
public final class ConsumingQueueIterator<T> extends AbstractIterator<T> {
    public final Queue<T> queue;

    public ConsumingQueueIterator(Queue<T> queue) {
        this.queue = (Queue) Preconditions.checkNotNull(queue);
    }

    @Override // com.google.common.collect.AbstractIterator
    public final T computeNext() {
        Queue<T> queue = this.queue;
        if (!queue.isEmpty()) {
            return queue.remove();
        }
        this.state = AbstractIterator.State.DONE;
        return null;
    }
}
