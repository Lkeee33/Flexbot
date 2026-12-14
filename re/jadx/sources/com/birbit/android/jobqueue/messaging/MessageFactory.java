package com.birbit.android.jobqueue.messaging;

import com.birbit.android.jobqueue.log.JqLog;
import java.util.Arrays;

/* JADX INFO: loaded from: classes26.dex */
public class MessageFactory {
    private static final int CACHE_LIMIT = 20;
    public final int[] counts;
    public final Message[] pools;

    public MessageFactory() {
        Message[] messageArr = new Message[Type.values().length];
        this.pools = messageArr;
        int[] iArr = new int[messageArr.length];
        this.counts = iArr;
        Arrays.fill(iArr, 0);
    }

    public final <T extends Message> T obtain(Class<T> cls) {
        Type type = Type.mapping.get(cls);
        synchronized (type) {
            T t2 = (T) this.pools[type.ordinal()];
            if (t2 != null) {
                this.pools[type.ordinal()] = t2.next;
                int[] iArr = this.counts;
                int iOrdinal = type.ordinal();
                iArr[iOrdinal] = iArr[iOrdinal] - 1;
                t2.next = null;
                return t2;
            }
            try {
                try {
                    return cls.newInstance();
                } catch (InstantiationException e2) {
                    JqLog.e(e2, "Cannot create an instance of " + cls + ". Make sure it has a empty constructor.", new Object[0]);
                    return null;
                }
            } catch (IllegalAccessException e3) {
                JqLog.e(e3, "Cannot create an instance of " + cls + ". Make sure it has a public empty constructor.", new Object[0]);
                return null;
            }
        }
    }

    public final void release(Message message) {
        Type type = message.type;
        message.next = null;
        message.readyNs = Long.MIN_VALUE;
        message.onRecycled();
        synchronized (type) {
            try {
                if (this.counts[type.ordinal()] < 20) {
                    message.next = this.pools[type.ordinal()];
                    this.pools[type.ordinal()] = message;
                    int[] iArr = this.counts;
                    int iOrdinal = type.ordinal();
                    iArr[iOrdinal] = iArr[iOrdinal] + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
