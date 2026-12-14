package com.amazon.jjcomms.transport;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.jjcomms.datamodels.TransportMessage;
import java.time.Clock;
import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PriorityQueue.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002R\u001c\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/jjcomms/transport/PriorityQueueImpl;", "Lcom/amazon/jjcomms/transport/PriorityQueue;", "<init>", "()V", "queue", "Ljava/util/concurrent/PriorityBlockingQueue;", "Lcom/amazon/jjcomms/datamodels/TransportMessage;", "kotlin.jvm.PlatformType", MetricsConfigurationConstants.SIZE_KEY, "", "getSize", "()I", "isEmpty", "", "()Z", "enqueue", "Lkotlin/Result;", "", "message", "enqueue-IoAF18A", "(Lcom/amazon/jjcomms/datamodels/TransportMessage;)Ljava/lang/Object;", "dequeue", "peek", "removeExpiredMessages", "FactoryImpl", "Companion", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriorityQueueImpl implements PriorityQueue {
    private static final int INITIAL_QUEUE_SIZE = 11;
    private final PriorityBlockingQueue<TransportMessage> queue;

    /* JADX INFO: compiled from: PriorityQueue.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/jjcomms/transport/PriorityQueueImpl$FactoryImpl;", "Lcom/amazon/jjcomms/transport/PriorityQueue$Factory;", "priorityQueue", "Lkotlin/Function0;", "Lcom/amazon/jjcomms/transport/PriorityQueueImpl;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "create", "Lcom/amazon/jjcomms/transport/PriorityQueue;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FactoryImpl implements PriorityQueue.Factory {
        private final Function0<PriorityQueueImpl> priorityQueue;

        public FactoryImpl(Function0<PriorityQueueImpl> priorityQueue) {
            Intrinsics.checkNotNullParameter(priorityQueue, "priorityQueue");
            this.priorityQueue = priorityQueue;
        }

        @Override // com.amazon.jjcomms.transport.PriorityQueue.Factory
        public PriorityQueue create() {
            return this.priorityQueue.invoke();
        }
    }

    public PriorityQueueImpl() {
        final Comparator comparator = new Comparator() { // from class: com.amazon.jjcomms.transport.PriorityQueueImpl$special$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(((TransportMessage) t2).getPriority(), ((TransportMessage) t3).getPriority());
            }
        };
        this.queue = new PriorityBlockingQueue<>(11, new Comparator() { // from class: com.amazon.jjcomms.transport.PriorityQueueImpl$special$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                int iCompare = comparator.compare(t2, t3);
                return iCompare != 0 ? iCompare : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((TransportMessage) t2).getExpirationTime()), Long.valueOf(((TransportMessage) t3).getExpirationTime()));
            }
        });
    }

    private final void removeExpiredMessages() {
        long jMillis = Clock.systemDefaultZone().millis();
        while (true) {
            TransportMessage transportMessagePeek = this.queue.peek();
            if (transportMessagePeek == null || transportMessagePeek.getExpirationTime() > jMillis) {
                return;
            } else {
                this.queue.poll();
            }
        }
    }

    @Override // com.amazon.jjcomms.transport.PriorityQueue
    public TransportMessage dequeue() {
        removeExpiredMessages();
        return this.queue.poll();
    }

    @Override // com.amazon.jjcomms.transport.PriorityQueue
    /* JADX INFO: renamed from: enqueue-IoAF18A */
    public Object mo13060enqueueIoAF18A(TransportMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        removeExpiredMessages();
        if (this.queue.offer(message)) {
            Result.Companion companion = Result.Companion;
            return Result.m21538constructorimpl(Unit.INSTANCE);
        }
        Result.Companion companion2 = Result.Companion;
        return Result.m21538constructorimpl(ResultKt.createFailure(new Exception("Failed to enqueue message")));
    }

    @Override // com.amazon.jjcomms.transport.PriorityQueue
    public int getSize() {
        return this.queue.size();
    }

    @Override // com.amazon.jjcomms.transport.PriorityQueue
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // com.amazon.jjcomms.transport.PriorityQueue
    public TransportMessage peek() {
        removeExpiredMessages();
        return this.queue.peek();
    }
}
