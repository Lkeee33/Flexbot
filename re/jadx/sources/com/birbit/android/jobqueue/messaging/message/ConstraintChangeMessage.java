package com.birbit.android.jobqueue.messaging.message;

import com.birbit.android.jobqueue.messaging.Message;
import com.birbit.android.jobqueue.messaging.Type;

/* JADX INFO: loaded from: classes26.dex */
public class ConstraintChangeMessage extends Message {
    public boolean forNextJob;

    public ConstraintChangeMessage() {
        super(Type.CONSTRAINT_CHANGE);
    }

    @Override // com.birbit.android.jobqueue.messaging.Message
    public final void onRecycled() {
        this.forNextJob = false;
    }
}
