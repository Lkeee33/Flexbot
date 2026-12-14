package com.birbit.android.jobqueue.messaging;

/* JADX INFO: loaded from: classes26.dex */
public abstract class Message {
    public Message next;
    public long readyNs = Long.MIN_VALUE;
    public final Type type;

    public Message(Type type) {
        this.type = type;
    }

    public abstract void onRecycled();
}
