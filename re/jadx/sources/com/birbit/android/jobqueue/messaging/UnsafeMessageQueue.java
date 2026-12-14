package com.birbit.android.jobqueue.messaging;

import a.C0742g$$ExternalSyntheticOutline0;
import com.birbit.android.jobqueue.log.JqLog;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes26.dex */
public class UnsafeMessageQueue {
    private static final AtomicInteger idCounter = new AtomicInteger(0);
    public final MessageFactory factory;
    public final String logTag;
    public Message queue = null;
    public Message tail = null;

    public UnsafeMessageQueue(MessageFactory messageFactory, String str) {
        this.factory = messageFactory;
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, "_");
        sbM.append(idCounter.incrementAndGet());
        this.logTag = sbM.toString();
    }

    public void clear() {
        while (true) {
            Message message = this.queue;
            if (message == null) {
                this.tail = null;
                return;
            } else {
                this.queue = message.next;
                this.factory.release(message);
            }
        }
    }

    public final Message next$1() {
        Message message = this.queue;
        JqLog.d("[%s] remove message %s", this.logTag, message);
        if (message != null) {
            this.queue = message.next;
            if (this.tail == message) {
                this.tail = null;
            }
        }
        return message;
    }

    public void post(Message message) {
        JqLog.d("[%s] post message %s", this.logTag, message);
        Message message2 = this.tail;
        if (message2 == null) {
            this.queue = message;
            this.tail = message;
        } else {
            message2.next = message;
            this.tail = message;
        }
    }
}
