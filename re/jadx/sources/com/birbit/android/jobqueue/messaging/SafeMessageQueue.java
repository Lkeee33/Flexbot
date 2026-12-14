package com.birbit.android.jobqueue.messaging;

import com.birbit.android.jobqueue.timer.SystemTimer;
import com.birbit.android.jobqueue.timer.Timer;
import com.google.zxing.pdf417.decoder.ec.ModulusPoly;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes26.dex */
public final class SafeMessageQueue extends UnsafeMessageQueue implements MessageQueue {
    public final Object LOCK;
    public final ModulusPoly delayedBag;
    public final MessageFactory factory;
    public boolean postMessageTick;
    public final AtomicBoolean running;
    public final Timer timer;

    public SafeMessageQueue(Timer timer, MessageFactory messageFactory, String str) {
        super(messageFactory, str);
        this.LOCK = new Object();
        this.running = new AtomicBoolean(false);
        this.postMessageTick = false;
        this.factory = messageFactory;
        this.timer = timer;
        this.delayedBag = new ModulusPoly(messageFactory);
    }

    @Override // com.birbit.android.jobqueue.messaging.UnsafeMessageQueue
    public final void clear() {
        synchronized (this.LOCK) {
            super.clear();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        r11.onIdle();
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        r7 = r10.LOCK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        monitor-enter(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        if (r10.postMessageTick == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        monitor-exit(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004f, code lost:
    
        if (r6 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        if (r6.longValue() > r4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0059, code lost:
    
        com.birbit.android.jobqueue.log.JqLog.d("[%s] next message is ready, requery", r10.logTag);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0064, code lost:
    
        monitor-exit(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006c, code lost:
    
        if (r10.running.get() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006e, code lost:
    
        if (r6 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
    
        com.birbit.android.jobqueue.log.JqLog.d("[%s] will wait on the lock forever", r10.logTag);
        r3 = r10.timer;
        r4 = r10.LOCK;
        ((com.birbit.android.jobqueue.timer.SystemTimer) r3).getClass();
        r4.wait();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        com.birbit.android.jobqueue.log.JqLog.d("[%s] will wait on the lock until %d", r10.logTag, r6);
        r3 = r10.timer;
        r4 = r10.LOCK;
        r5 = r6.longValue();
        r8 = ((com.birbit.android.jobqueue.timer.SystemTimer) r3).nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a3, code lost:
    
        if (r8 <= r5) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        r4.wait(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ab, code lost:
    
        java.util.concurrent.TimeUnit.NANOSECONDS.timedWait(r4, r5 - r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b5, code lost:
    
        throw r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void consume(com.birbit.android.jobqueue.messaging.MessageQueueConsumer r11) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.birbit.android.jobqueue.messaging.SafeMessageQueue.consume(com.birbit.android.jobqueue.messaging.MessageQueueConsumer):void");
    }

    @Override // com.birbit.android.jobqueue.messaging.UnsafeMessageQueue, com.birbit.android.jobqueue.messaging.MessageQueue
    public final void post(Message message) {
        synchronized (this.LOCK) {
            this.postMessageTick = true;
            super.post(message);
            Timer timer = this.timer;
            Object obj = this.LOCK;
            ((SystemTimer) timer).getClass();
            obj.notifyAll();
        }
    }

    public final void stop() {
        this.running.set(false);
        synchronized (this.LOCK) {
            Timer timer = this.timer;
            Object obj = this.LOCK;
            ((SystemTimer) timer).getClass();
            obj.notifyAll();
        }
    }
}
