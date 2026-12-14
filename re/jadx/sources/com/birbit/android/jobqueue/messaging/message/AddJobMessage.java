package com.birbit.android.jobqueue.messaging.message;

import com.birbit.android.jobqueue.Job;
import com.birbit.android.jobqueue.messaging.Message;
import com.birbit.android.jobqueue.messaging.Type;

/* JADX INFO: loaded from: classes26.dex */
public class AddJobMessage extends Message {
    public Job job;

    public AddJobMessage() {
        super(Type.ADD_JOB);
    }

    @Override // com.birbit.android.jobqueue.messaging.Message
    public final void onRecycled() {
        this.job = null;
    }
}
