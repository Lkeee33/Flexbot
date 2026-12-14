package com.birbit.android.jobqueue.messaging;

/* JADX INFO: loaded from: classes26.dex */
public abstract class MessageQueueConsumer {
    public abstract void handleMessage(Message message);

    public abstract void onIdle();
}
