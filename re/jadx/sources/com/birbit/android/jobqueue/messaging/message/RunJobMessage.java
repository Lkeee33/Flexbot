package com.birbit.android.jobqueue.messaging.message;

import com.birbit.android.jobqueue.JobHolder;
import com.birbit.android.jobqueue.messaging.Message;
import com.birbit.android.jobqueue.messaging.Type;

/* JADX INFO: loaded from: classes26.dex */
public class RunJobMessage extends Message {
    public JobHolder jobHolder;

    public RunJobMessage() {
        super(Type.RUN_JOB);
    }

    @Override // com.birbit.android.jobqueue.messaging.Message
    public final void onRecycled() {
        this.jobHolder = null;
    }
}
