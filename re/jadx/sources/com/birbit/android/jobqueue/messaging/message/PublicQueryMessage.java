package com.birbit.android.jobqueue.messaging.message;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.birbit.android.jobqueue.messaging.Message;
import com.birbit.android.jobqueue.messaging.Type;

/* JADX INFO: loaded from: classes26.dex */
public class PublicQueryMessage extends Message {
    public static final int ACTIVE_CONSUMER_COUNT = 6;
    public static final int CLEAR = 5;
    public static final int COUNT = 0;
    public static final int COUNT_READY = 1;
    public static final int INTERNAL_RUNNABLE = 101;
    public static final int JOB_STATUS = 4;
    public static final int SCHEDULER_START = 7;
    public static final int START = 2;
    public static final int STOP = 3;
    public int what;

    public PublicQueryMessage() {
        super(Type.PUBLIC_QUERY);
        this.what = -1;
    }

    @Override // com.birbit.android.jobqueue.messaging.Message
    public final void onRecycled() {
        this.what = -1;
    }

    public final String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m("]", this.what, new StringBuilder("PublicQuery["));
    }
}
