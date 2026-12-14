package com.amazon.rabbit.android.thirdpartylockers.presentation;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.google.crypto.tink.aead.AesGcmProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleUseCompletion.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/SingleUseCompletion;", "", "listener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "tag", "", "<init>", "(Lcom/amazon/rabbit/platform/tasks/TaskListener;Ljava/lang/String;)V", "complete", "", "result", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SingleUseCompletion {
    private TaskListener listener;
    private final String tag;

    public SingleUseCompletion(TaskListener taskListener, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.listener = taskListener;
        this.tag = tag;
    }

    public final void complete(Object result) {
        Intrinsics.checkNotNullParameter(result, "result");
        TaskListener taskListener = this.listener;
        if (taskListener == null) {
            G$$ExternalSyntheticOutline0.m("Attempted to complete ", this.tag, " but listener was already invoked", null, "SingleUseCompletion");
            return;
        }
        this.listener = null;
        AesGcmProtoSerialization$$ExternalSyntheticLambda1.m(this.tag, ": completing", "SingleUseCompletion", (Throwable) null);
        taskListener.onCompletion(result);
    }
}
