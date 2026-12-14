package com.birbit.android.jobqueue.messaging.message;

import androidx.annotation.NonNull;
import com.birbit.android.jobqueue.messaging.Message;
import com.birbit.android.jobqueue.messaging.Type;
import com.birbit.android.jobqueue.scheduling.SchedulerConstraint;

/* JADX INFO: loaded from: classes26.dex */
public class SchedulerMessage extends Message {
    public static final int START = 1;
    public static final int STOP = 2;

    @NonNull
    public SchedulerConstraint constraint;
    public int what;

    public SchedulerMessage() {
        super(Type.SCHEDULER);
    }

    @Override // com.birbit.android.jobqueue.messaging.Message
    public final void onRecycled() {
        this.constraint = null;
    }
}
