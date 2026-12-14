package com.amazon.rabbit.vision.util;

import com.amazon.rabbit.vision.model.recording.RecordingContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordingStateHolder.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/vision/util/RecordingStateHolder;", "", "<init>", "()V", "currentContext", "Lcom/amazon/rabbit/vision/model/recording/RecordingContext;", "wasInterrupted", "", "setContext", "", "context", "getContext", "clearContext", "markAsInterrupted", "clearInterruption", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecordingStateHolder {
    public static final RecordingStateHolder INSTANCE = new RecordingStateHolder();
    private static RecordingContext currentContext;
    private static boolean wasInterrupted;

    private RecordingStateHolder() {
    }

    public final void clearContext() {
        currentContext = null;
        wasInterrupted = false;
    }

    public final void clearInterruption() {
        wasInterrupted = false;
    }

    public final RecordingContext getContext() {
        return currentContext;
    }

    public final void markAsInterrupted() {
        wasInterrupted = true;
    }

    public final void setContext(RecordingContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        currentContext = context;
        wasInterrupted = false;
    }

    public final boolean wasInterrupted() {
        return wasInterrupted;
    }
}
