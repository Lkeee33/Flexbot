package com.birbit.android.jobqueue.messaging.message;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.birbit.android.jobqueue.messaging.Message;
import com.birbit.android.jobqueue.messaging.Type;

/* JADX INFO: loaded from: classes26.dex */
public class CommandMessage extends Message {
    public static final int POKE = 2;
    public static final int QUIT = 1;
    public static final int RUNNABLE = 3;
    public int what;

    public CommandMessage() {
        super(Type.COMMAND);
    }

    @Override // com.birbit.android.jobqueue.messaging.Message
    public final void onRecycled() {
        this.what = -1;
    }

    public final String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m("]", this.what, new StringBuilder("Command["));
    }
}
